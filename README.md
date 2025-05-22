<div align="center">

# ♟️ Online Chess — Client/Server

**Two-player networked chess: Java socket server, JavaFX GUI clients, full piece movement rules.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![JavaFX](https://img.shields.io/badge/JavaFX-007396?style=for-the-badge) ![TCP Sockets](https://img.shields.io/badge/TCP%20Sockets-444444?style=for-the-badge) ![Computer Networks](https://img.shields.io/badge/Computer%20Networks-8250df?style=for-the-badge) ![2025](https://img.shields.io/badge/2025-2ea44f?style=for-the-badge)

</div>

---

## 📖 Overview

A two-player chess game over TCP. The server pairs two clients, assigns white and black and relays moves; each client renders the board with JavaFX and validates moves with an object-oriented piece model (`isValidMove` per piece).

## ✨ Features

- `ChessServer` — accepts two players and keeps the game in sync
- `ChessGUIClient` — JavaFX board, click-to-move, turn handling
- Piece hierarchy: `Piece` → King, Queen, Rook, Bishop, Knight, Pawn

## 🚀 Getting Started

```bash
# terminal 1
java server.ChessServer
# terminal 2 and 3 (JavaFX on the module path)
java client.ChessGUIClient
```

## 📁 Project Structure

```text
chess-client-server-java/
└── src/
    ├── client/
    ├── common/
    ├── Pieces/
    └── server/
```

## 🎓 Context

Term project — Computer Networks, Fatih Sultan Mehmet Vakıf University, May 2025.

---

<div align="center">

Made by **[Yunus Emre Coşkun](https://github.com/yunusemrecskn)** · Computer Engineering @ Fatih Sultan Mehmet Vakıf University

</div>
