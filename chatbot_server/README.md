# Simple Java Chat Server
A lightweight chat server written in Java that serves a simple HTML front-end and allows multiple clients to send and receive messages in real-time.

---

## Features

- Java backend using `ServerSocket`
- Supports multiple clients concurrently
- Front-end in plain HTML/JavaScript
- Messages are updated automatically every 2 seconds
- Handles:
  - `GET /` → serves `index.html`
  - `GET /messages` → returns all chat messages
  - `POST /send` → adds a new message

---

## Project Structure

```
chat-server/
├── ChatServer.java # Main Java server
├── index.html # Front-end UI
└── README.md # This file
```


---

## Requirements

- Java 8 or higher
- Web browser (Chrome, Firefox, Edge, etc.)

---

## ▶️ How to Run

1. Run the script ``run.sh``

Open your browser and go to:

    http://localhost:8080

## How It Works
The server accepts multiple clients concurrently using threads.
Messages sent via POST /send are stored in a synchronized list.
The front-end periodically fetches /messages to display the latest chat.
Accessing / serves the index.html page.

### Notes

- This is a simple educational project.
- No persistent storage: messages are lost when the server stops.
- Minimal error handling is implemented.