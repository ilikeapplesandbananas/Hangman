## Java Hangman

A simple console Hangman built in Java. The game picks a random word from `src/words.txt`, renders ASCII gallows art as you miss guesses, and ends when you either reveal every letter or max out at six mistakes.

### Features
- Random word selection from an editable word list
- ASCII hangman stages for each wrong guess
- Case-insensitive single-letter input with win/lose messaging

### Setup
1. JDK 17+ installed and on your `PATH`.
2. Populate `src/words.txt` with one word per line.

### Run
```bash
javac -d bin src/App.java
java -cp bin App
```

### Project Layout
- `src/` — Java sources (`App.java`, `words.txt`)
- `bin/` — compiled classes
- `lib/` — external jars if needed later
