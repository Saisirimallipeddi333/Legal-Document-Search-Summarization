# AI Service (PyTorch)

Simple FastAPI service that provides:

- `/summarize` – BERT-like transformer summarization for long legal documents.
- `/embed` – sentence embeddings for semantic search.

## Run locally

```bash
cd ai-service
python -m venv .venv
source .venv/bin/activate  # Windows: .venv\Scripts\activate
pip install -r requirements.txt
uvicorn main:app --reload --port 8000
```
