# Java HTTP Server (Pure Java)
This is a minimal HTTP server written in pure Java, without any external frameworks.  
It uses `ServerSocket` to listen for incoming connections and responds with a simple HTML page.  

---

## 📂 Project Structure

src/
├── HttpServer.java
└── Main.java


- **HttpServer.java** → contains the server logic (socket handling, request parsing, and response writing).  
- **Main.java** → entry point of the application, responsible for starting the server.  

---

## ▶️ How to Run

1. Run the script ``run.sh``

Open your browser and go to:

    http://localhost:8080

You should see:

<html><body><h1>Hello from the Java HTTP Server!</h1></body></html>

📌 Example Request

Using curl:

curl http://localhost:8080

Response:

HTTP/1.1 200 OK
Content-Type: text/html; charset=UTF-8
Content-Length: 61

<html><body><h1>Hello from the Java HTTP Server!</h1></body></html>