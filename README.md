# cli
aibe5 project2 team2

## Java CLI Board Application

A simple command-line board application written in Java for managing articles.

### 📁 Project Structure

```
src/
├─ Main.java      # Entry point
├─ App.java       # Core CRUD logic
├─ Article.java   # Data class
└─ Rq.java        # Command parsing utility
```

### 🚀 How to Run

1. Compile the Java files:
```bash
cd src
javac *.java
```

2. Run the application:
```bash
java Main
```

### 📝 Available Commands

- `write` - Create a new article
- `list` - Display all articles
- `detail <id>` - Show details of a specific article
- `update <id>` - Update an existing article
- `delete <id>` - Delete an article
- `exit` - Exit the program

### Example Usage

```
== Java CLI Board ==
명령어: write
제목: My First Post
내용: This is my first article
=> 게시글이 등록되었습니다.

명령어: list
번호 | 제목 | 등록일
--------------------
1 | My First Post | 2026-02-10

명령어: detail 1
번호: 1
제목: My First Post
내용: This is my first article
등록일: 2026-02-10

명령어: exit
프로그램을 종료합니다.
```
