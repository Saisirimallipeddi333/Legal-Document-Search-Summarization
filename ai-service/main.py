from fastapi import FastAPI
from pydantic import BaseModel
from typing import List

from transformers import pipeline
from sentence_transformers import SentenceTransformer

app = FastAPI(title="Legal AI Service")

class TextRequest(BaseModel):
    text: str

class EmbedResponse(BaseModel):
    embedding: List[float]

class SummaryResponse(BaseModel):
    summary: str

# Load models once at startup
summarizer = pipeline("summarization", model="sshleifer/distilbart-cnn-12-6")
embedder = SentenceTransformer("sentence-transformers/all-MiniLM-L6-v2")

@app.post("/summarize", response_model=SummaryResponse)
def summarize(req: TextRequest):
    result = summarizer(req.text, max_length=130, min_length=30, do_sample=False)
    summary_text = result[0]["summary_text"]
    return SummaryResponse(summary=summary_text)

@app.post("/embed", response_model=EmbedResponse)
def embed(req: TextRequest):
    vec = embedder.encode(req.text)
    return EmbedResponse(embedding=vec.tolist())

@app.get("/health")
def health():
    return {"status": "UP"}
