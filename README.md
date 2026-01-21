# 📘 BahiKhata RAG Chatbot  
**Text → Vector → Qdrant → Gemini → Answer**

This project implements a **Retrieval-Augmented Generation (RAG)** chatbot for *BahiKhata* using:

- **Spring Boot (Java)**
- **Google Gemini REST API**
- **Qdrant Vector Database**
- *(No SDKs, no Spring-AI)*

It converts text files into vector embeddings, stores them in Qdrant, and later uses them to answer user questions.

---

## 🏗️ Architecture

Text File

↓

Gemini Embedding API

↓

Vector (3072-d)

↓

Qdrant (Vector Store)

↓

Search

↓

Context

↓

Gemini Chat API

↓

Answer


---

## 📁 Project Structure

com.bot.bot

├── BotApplication.java

├── controller

│ ├── VectorController.java # ingest text → vector

│ └── ChatController.java # ask questions

├── service

│ ├── VectorService.java # chunk + embed + store

│ └── ChatService.java # search + prompt + answer

└── client

├── GeminiClient.java # REST Gemini API

└── QdrantClient.java # REST Qdrant API



---

## ⚙️ Configuration (`application.properties`)

```properties
server.port=8080

# Gemini
gemini.api.key=YOUR_GEMINI_API_KEY
gemini.base.url=https://generativelanguage.googleapis.com/v1beta
```
# Qdrant
```
qdrant.url=http://localhost:6333
qdrant.collection=file_vectors
```
🐳 Run Qdrant
bash
```
docker run -p 6333:6333 qdrant/qdrant
Create collection (Gemini = 3072 dims):
```
```
PUT http://localhost:6333/collections/file_vectors
{
  "vectors": {
    "size": 3072,
    "distance": "Cosine"
  }
}
```
📥 Ingest Text File
Place file at:

data/sample.txt
Call:

```
GET /vector/ingest?file=sample.txt
```
This will:

- Read the file

- Chunk the text

- Create embeddings

- Store them in Qdrant

💬 Ask the Chatbot
```
POST /chat/ask
Content-Type: application/json

{
  "question": "What is BahiKhata?"
}
```
The chatbot:

- Embeds the question

- Searches Qdrant

- Builds context

- Asks Gemini

Returns answer

🚀 Features
- Chunking for large files

- 3072-d Gemini embeddings

- Cosine similarity search

- REST-only integration

- Production-style 3-layer architecture



If you want, I can also:
- Add **system design diagram**
- Add **API response examples**
- Or write a **project report version** for college submission 📄