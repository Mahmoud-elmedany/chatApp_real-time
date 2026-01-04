# 💬 Real-Time Chat App

A modern, real-time one-to-one chat application built with WebSockets, featuring live messaging, typing indicators, and user presence updates. Simple, fast, and clean — perfect for learning or lightweight communication platforms.

---

## 🚀 Features

- 👤 **User Authentication** — Register and log in with username and password.
- 📜 **Chat List** — View all your conversations with last messages and live status.
- 💡 **Start New Chat** — Instantly open a chat by typing a username.
- ⚡ **Real-Time Messaging** — Messages delivered instantly via WebSockets (SockJS + STOMP).
- ✍️ **Typing Indicator** — See when your friend is typing in real time.
- 🟢 **Online Status** — Live updates for online/offline and last seen.
- 🆕 **Auto Chat Creation** — New chats appear automatically when someone messages you.
- 🕓 **Message History** — Load previous messages when opening a chat.
- ⌨️ **Enter to Send** — Send messages quickly with the Enter key.

---

## 🛠️ Tech Stack

| Layer       | Technology            |
|-------------|------------------------|
| Frontend    | HTML, CSS, JavaScript |
| Real-Time   | SockJS + STOMP        |
| Backend     | Java (Spring Boot)  |
| Database    | SQL (SQL Server) |

---

## 📁 Project Structure

- `login.html` — Login page (English), stores username in `localStorage`.
- `register.html` — Registration page with optional email.
- `chats.html` — Chat list with:
  - Start new chat input
  - Live status (Online / Last seen)
  - Typing indicator
  - Auto-add new chats
- `chat.html` — One-to-one chat interface with:
  - Message history
  - Real-time messaging
  - Typing bubble
  - Presence updates

> ℹ️ Uses `localStorage` keys:
> - `me` → current user
> - `peer` → selected chat partner

---

## 🔌 API & WebSocket Endpoints

### REST APIs

- `POST /login` — Authenticate user
- `POST /register` — Register new user
- `GET /api/chat/list` — Get chat list with last messages
- `GET /api/chat/status?username={peer}` — Get online/last seen status
- `GET /api/chat/history?withUser={peer}` — Get message history

### WebSocket (SockJS + STOMP)

- **Endpoint:** `/ws`
- **Subscriptions:**
  - `/topic/status` — Broadcasts user presence
  - `/user/queue/messages` — Receives new messages
  - `/user/queue/typing` — Receives typing events
- **Sends:**
  - `/app/status.update` — Update presence
  - `/app/chat.send` — Send message
  - `/app/typing` — Send typing event

---

## 🧪 How to Run

1. 🖥️ Start your backend server (Spring Boot or compatible).
2. 🗃️ Ensure your database has a `users` table with unique `username` (and optionally `email`).
3. 🌐 Serve the HTML files (e.g., via Spring static resources or any web server).
4. 🔐 Log in via `login.html` → redirects to `chat.html`.
5. 💬 Start chatting in real time!

---

## ⚠️ Common Issues

- **Duplicate Username Error:**  
  If you see something like:  
  `Cannot insert duplicate key row...`  
  → That means the username or email already exists.  
  ✅ Solution: Check for existing users before inserting, and show a friendly error message.

---

## 📌 Roadmap

- 🔔 Unread message counters
- 🔍 Live search and user suggestions
- 📎 File attachments
- 🌙 Dark mode toggle
- 🌍 Language switch (Arabic ↔ English)
- 📱 Mobile responsiveness

---

## 🤝 Contributing

Pull requests are welcome! For major changes, please open an issue first to discuss what you’d like to change.

---



Made with ❤️ by Mahmoud
