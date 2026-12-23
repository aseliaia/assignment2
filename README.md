# Assignment 2. Playlist

## 1. Description and UML Diagram
This program models the core logic of a music streaming application using Object-Oriented Programming principles in Java. It consists of three main classes: `Artist`, `Song`, and `Playlist`. Each class encapsulates its own data with private fields and strict input validation to prevent invalid states. A song belongs to a single artist, while a playlist manages an ordered array of songs without duplicating references.

![UML Class Diagram](docs/classes.png)

## 2. How to Compile and Run
Open the terminal in the root directory of the project (`assignment2`) and run:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main Output
![Main Output](docs/screenshots/main.jpg)

### LabTests Output
![LabTests Output](docs/screenshots/test.jpg)

## 3. Design Questions & Debugging
* **Why `getArtist()` returns the object itself, while `getSongs()` returns a new array:** The `Artist` class is completely immutable (all fields are `final` and there are no setters), so returning the reference directly is safe and cannot alter the artist's state. In contrast, returning the internal `songs` array directly would allow external code to modify the array elements and break the playlist's encapsulation and `count` integrity.
* **Why the link between `Playlist` and `Song` is an aggregation:** A song exists independently of any playlist. If a playlist is deleted or a song is removed from it, the `Song` object remains intact and can continue to exist in other playlists.
* **Bug encountered and fixed:** Initially, removing a song from the middle of the playlist left a duplicate reference at the end of the active array elements. I fixed this by shifting subsequent elements left and explicitly setting `songs[count - 1] = null` before decrementing `count`.

## 4. AI Use
AI was used to clarify assignment requirements and structure the initial boilerplate code. IDE AI code completion was turned off during development.

