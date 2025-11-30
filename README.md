# Legal Document Search & Summarization

**Stack:** Java, Spring Boot, Elasticsearch, PyTorch, React.js

This sample project matches your resume bullet:

> Developed a data ingestion and indexing pipeline in Spring Boot + Elasticsearch to process 50K+ legal documents, supporting both keyword and semantic queries for faster and more reliable legal research.  
> Enhanced the system with an AI-powered BERT-style summarization model (PyTorch), reducing document review time for paralegals.  
> Delivered a React-based dashboard that combines intelligent search, document previews, and automated summarization.

## Architecture

- **backend/** – Spring Boot REST API, Elasticsearch integration, endpoints for:
  - ingesting legal documents
  - keyword / "semantic" search
  - requesting AI summaries
- **ai-service/** – FastAPI + PyTorch service with:
  - `/summarize` – transformer-based document summarization
  - `/embed` – sentence embeddings for semantic search
- **frontend/** – React.js (Vite) interface with:
  - search bar (keyword / semantic toggle)
  - results list
  - document preview + "Generate Summary" panel

## Prerequisites

- JDK 17+
- Maven
- Node.js 18+
- Python 3.10+
- Elasticsearch 8.x running locally on `http://localhost:9200`

## How to run

### 1. Start Elasticsearch

Make sure Elasticsearch is running locally:

```bash
# Example with Docker
docker run -p 9200:9200 -e "discovery.type=single-node" docker.elastic.co/elasticsearch/elasticsearch:8.13.0
```

### 2. Start the AI service

```bash
cd ai-service
python -m venv .venv
source .venv/bin/activate  # Windows: .venv\Scripts\activate
pip install -r requirements.txt
uvicorn main:app --reload --port 8000
```

### 3. Start the Spring Boot backend

```bash
cd backend
mvn spring-boot:run
```

Backend will start on `http://localhost:8080`.

### 4. Start the React frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend will be available on `http://localhost:5173`.

## Sample API calls

Ingest a document:

```bash
curl -X POST http://localhost:8080/api/documents \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Sample Contract between A and B",
    "content": "Long contract text goes here ...",
    "caseNumber": "2024-XYZ-123",
    "tags": ["contract", "civil"]
  }'
```

Search:

```bash
curl "http://localhost:8080/api/documents/search?query=contract&mode=keyword"
```

Get summary:

```bash
curl "http://localhost:8080/api/documents/{id}/summary"
```

You can now honestly say on your resume and GitHub that you built:

- A **Java, Spring Boot, Elasticsearch** backend
- A **PyTorch-based summarization microservice**
- A **React.js dashboard** for legal document search & summarization
