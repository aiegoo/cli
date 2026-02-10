# cli
aibe5 project2 team2

## Java Basic Scaffolds

This project contains basic Java scaffolds for a simple article management CLI application.

### Project Structure
- `src/Main.java` - Entry point with main method
- `App.java` - Main application class handling commands
- `Article.java` - Article data model
- `Rq.java` - Request utility for user input handling

### How to Build
```bash
javac src/Main.java App.java Article.java Rq.java
```

### How to Run
```bash
java -cp .:src Main
```

### Available Commands
- `add` - Add a new article
- `list` - List all articles
- `exit` - Exit the application
