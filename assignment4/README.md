# Bombastic – Assignment 4: animations and generics

A two-player, Bomberman-inspired game in JavaFX, built without FXML or Scene Builder, with a built-in chat room over the network. Collision detection runs concurrently on a thread pool, the chat uses a multi-client server with one thread per client, and the game is animated: bombs burn down, explosions burst, players walk in the direction they move, and crates crumble when they break.

The report for assignments 1–4 is in `report.pdf` in the root of the repository.

---

## How to run

1. Open the `assignment4` folder itself in VS Code (File → Open Folder). The `.vscode` settings only apply when this folder is the one opened.
2. JavaFX is configured in `.vscode/settings.json` and `.vscode/launch.json`. If your JavaFX SDK is somewhere else, change the path `/Users/hansmar/javafx/javafx-sdk-25.0.5/lib` in both files.
3. Run **Run and Debug → Launch Bombastic** (F5). The main class is `Main`.
4. For the chat, first run **Run and Debug → Launch Server**. The main class is `server.ServerApp`, and it listens on port 8888.

## How to play

| | Red player | Blue player |
|---|---|---|
| Move | W A S D | I J K L |
| Place bomb | Space | Enter |

Each player starts with 3 lives. Bombs explode after 2 seconds in a cross shape. Explosions destroy crates and set off other bombs; walls stop them. A player hit by an explosion loses one life. Destroyed crates can reveal power-ups:

| Power-up | Effect |
|---|---|
| Capacity | One more bomb at a time |
| Range | Explosions reach one tile further |
| Speed | Faster movement |
| Life | One extra life |

The last player standing wins. If both players lose their last life at the same time, it's a draw. **New round** starts a fresh game without restarting the app.

---

## Assignment 4: animations and a generic container

### Animating entities

```
graphics/
├── ImageStride.java          A row of images; picks one from the elapsed time
├── ImageLoader.java          Loads a numbered series of frames (bomb_0.png … bomb_4.png)
├── Animatable.java           Interface: renderAnimation(gc), isActive()
├── AnimationContainer.java   AnimationContainer<T extends Animatable>
└── CrateBreakAnimation.java  The animation shown when a crate is destroyed
```

**`ImageStride`** holds an array of images and keeps its own clock (`System.nanoTime()`). Its `render(gc, x, y, width, height)` draws image number `(elapsed / timePerImage) % images.length`, so the animation loops. It also has `reset()`, which restarts the clock, and `isFinished()`, which is true once every image has been shown.

**`Entity` holds an `ImageStride` instead of an `Image`.** Entity has two constructors: one takes an `ImageStride`, and one takes an `Image` and wraps it in a stride with a single image. A stride with one image is a still picture, so `Floor`, `Wall`, `Crate` and the power-ups did not have to change. `Entity.render()` simply calls `imageStride.render(...)`.

| Entity | Frames | Time per frame | Total |
|---|---|---|---|
| Bomb | 5 | 400 ms | 2000 ms = the fuse |
| Explosion | 7 | 70 ms | 490 ms ≈ its 500 ms life |
| Player (per direction) | 4 | 120 ms | loops while walking |
| Crate break | 8 | 60 ms | 480 ms, then removed |

**The player faces the way it walks.** Each player has four strides, one per direction, loaded from `red_down_0…3`, `red_up_0…3` and so on. At the end of `update()` the player points its `imageStride` at the stride for the key being held. When no key is held, it calls `reset()`, so it shows the first frame, a standing pose. `Arena` passes the colour (`"red"` or `"blue"`) instead of an image.

### The generic container

`AnimationContainer<T extends Animatable>` holds short-lived animations. The bound means it only accepts types that implement `Animatable`, so it can call `isActive()` and `renderAnimation()` on every element. `renderAnimations(gc)` first removes the finished animations with `removeIf`, then draws the rest.

`GameModel` owns an `AnimationContainer<Animatable>`. When `applyChanges()` finds a destroyed crate, it adds a `CrateBreakAnimation` at the crate's position. `GameView` draws the container after all entities, so the animation appears on top. The animation is not an entity: it doesn't block, collide or interact, so it stays out of collision detection.
