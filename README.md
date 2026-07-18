# Java Chat App with Socket Programming

A real-time multi-client chat application built using **Java Socket Programming and Java Swing GUI**. This project demonstrates client-server communication, TCP networking, multithreading, concurrent programming, message broadcasting, and file-based chat logging.

The application allows multiple users to connect to a central server, exchange real-time messages, receive join/leave notifications, and maintain chat history.

---

# Project Overview

Modern communication systems rely heavily on real-time networking. This project implements the fundamental architecture behind messaging platforms using Java TCP sockets.

The system follows a **client-server architecture** where:

- The server manages all client connections.
- Each client runs independently.
- Multiple users can communicate simultaneously.
- Dedicated threads handle each connected user.
- Messages are broadcasted in real time.

---

# Objectives

- Build a real-time chat system using Java sockets.
- Understand client-server communication.
- Implement TCP networking.
- Handle multiple users using multithreading.
- Create a desktop chat interface using Java Swing.
- Practice object-oriented programming concepts.
- Implement file-based message logging.

---

# Features

## Core Features

✅ TCP Socket based communication  
✅ Client-server architecture  
✅ Multiple client support  
✅ Real-time message exchange  
✅ Username-based identification  
✅ Message broadcasting  
✅ Join notifications  
✅ Leave notifications  
✅ Graceful client disconnect  
✅ Exception handling  
✅ Chat history logging  

---

## GUI Features

✅ Java Swing desktop interface  
✅ Clean professional layout  
✅ Message display area  
✅ Text input field  
✅ Send button  
✅ Connection status display  
✅ User-friendly navigation  

---

# System Architecture

```
                 Client 1
                    |
                    |
                 Socket
                    |
                    |
Client 2 ------ Chat Server ------ Client 3
                    |
                    |
          Client Handler Threads
                    |
                    |
          Message Broadcasting
                    |
                    |
             Chat Log Storage
```

---

# Application Workflow

```
User Opens Application

        |
        v

Enter Username

        |
        v

Client Creates Socket Connection

        |
        v

Server Accepts Connection

        |
        v

Client Handler Thread Created

        |
        v

User Sends Message

        |
        v

Server Receives Message

        |
        v

Message Broadcasted To Clients

        |
        v

Chat Saved In Log File
```

---

# Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
| Java Swing | Desktop GUI |
| Socket Programming | Network Communication |
| TCP Protocol | Reliable Data Transfer |
| Multithreading | Handling Multiple Users |
| File Handling | Chat Logging |
| VS Code | Development Environment |

---

# Java Concepts Implemented

## Object-Oriented Programming

Used concepts:

- Classes and Objects
- Encapsulation
- Interfaces
- Modular package structure


## Networking

Implemented:

- Socket
- ServerSocket
- InputStream
- OutputStream
- BufferedReader
- PrintWriter


## Multithreading

Each connected client receives an independent thread.

Example:

```
Client 1 → Thread 1

Client 2 → Thread 2

Client 3 → Thread 3
```

This allows simultaneous communication between multiple users.

---

# Project Structure

```
Java-Chat-App-Socket-Programming

│
├── src
│   │
│   ├── model
│   │   └── Message.java
│   │
│   ├── service
│   │   ├── ChatServerService.java
│   │   ├── ClientHandler.java
│   │   └── ChatClientService.java
│   │
│   ├── repository
│   │   └── ChatLogRepository.java
│   │
│   ├── utility
│   │   └── Validator.java
│   │
│   ├── ui
│   │   └── ChatClientGUI.java
│   │
│   └── main
│       ├── ServerMain.java
│       └── ClientMain.java
│
├── logs
│   └── chat-log.txt
│
├── screenshots
│
├── README.md
│
└── .gitignore
```

---

# How To Run The Project

## Prerequisites

Install:

- Java JDK 17+
- VS Code
- Java Extension Pack


Verify Java:

```
java -version
```

---

# Compile Project

Open terminal in project folder:

```
javac -d bin src/model/*.java src/service/*.java src/repository/*.java src/utility/*.java src/ui/*.java src/main/*.java
```

---

# Start Server

Open Terminal 1:

```
java -cp bin main.ServerMain
```

Output:

```
================================
Chat Server Started
Running on port : 5000
Waiting for clients...
================================
```

---

# Start Client

Open another terminal:

```
java -cp bin main.ClientMain
```

Enter username:

```
Alice
```

The GUI window will open.

Run multiple clients:

```
Client 1 → Alice

Client 2 → Ben

Client 3 → Chloe
```

---

# Demo Output

## Server

```
Chat Server Started
Running on port : 5000

Alice joined chat

Ben joined chat

Chloe joined chat
```

---

## Client

```
Alice: Hello everyone

Ben: Hi Alice

Chloe: Welcome!
```

---

# Chat Logging

All messages are stored automatically:

Location:

```
logs/chat-log.txt
```

Example:

```
[2026-07-17 15:30:10] Alice: Hello everyone

[2026-07-17 15:31:20] Ben: Hi Alice
```

---



# Testing

The application was tested for:

| Test Case | Result |
|-|-|
| Server startup | Passed |
| Single client connection | Passed |
| Multiple clients | Passed |
| Message broadcasting | Passed |
| Client disconnect | Passed |
| Chat logging | Passed |
| Invalid input handling | Passed |
| Exception handling | Passed |

---



# Future Improvements

Possible enhancements:

- User authentication system
- Database integration using MySQL/PostgreSQL
- End-to-end encryption
- Private messaging
- Multiple chat rooms
- File sharing
- Online/offline status
- Cloud server deployment
- Mobile application support

---

# Learning Outcomes

Through this project, I learned:

- How TCP socket communication works.
- How client-server systems are designed.
- How multithreading improves application performance.
- How to manage multiple users concurrently.
- How to structure Java projects professionally.
- How GUI applications communicate with backend services.

---

# Industry Relevance

The concepts used in this project are similar to technologies behind:

- Messaging applications
- Customer support platforms
- Multiplayer games
- Collaboration tools
- Real-time notification systems
- Distributed applications

Socket programming and multithreading remain important concepts for backend engineering and scalable software systems.

---
