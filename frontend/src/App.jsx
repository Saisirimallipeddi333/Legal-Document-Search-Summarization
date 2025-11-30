import React, { useState } from 'react'
import axios from 'axios'
import SearchBar from './components/SearchBar'
import DocumentList from './components/DocumentList'
import DocumentDetails from './components/DocumentDetails'

const API_BASE = 'http://localhost:8080/api'

export default function App() {
  const [mode, setMode] = useState('keyword')
  const [query, setQuery] = useState('')
  const [results, setResults] = useState([])
  const [selected, setSelected] = useState(null)
  const [summary, setSummary] = useState('')
  const [loadingSummary, setLoadingSummary] = useState(false)

  const onSearch = async () => {
    if (!query) return
    const res = await axios.get(`${API_BASE}/documents/search`, {
      params: { query, mode }
    })
    setResults(res.data)
    setSelected(null)
    setSummary('')
  }

  const loadDetails = async (doc) => {
    const res = await axios.get(`${API_BASE}/documents/${doc.id}`)
    setSelected(res.data)
    setSummary('')
  }

  const generateSummary = async () => {
    if (!selected) return
    setLoadingSummary(true)
    try {
      const res = await axios.get(`${API_BASE}/documents/${selected.id}/summary`)
      setSummary(res.data.summary)
    } finally {
      setLoadingSummary(false)
    }
  }

  return (
    <div className="app-container">
      <header className="header">
        <h1>Legal Document Search &amp; Summarization</h1>
        <p>Keyword &amp; semantic search on 50K+ legal documents, with AI-powered summaries.</p>
      </header>

      <SearchBar
        mode={mode}
        setMode={setMode}
        query={query}
        setQuery={setQuery}
        onSearch={onSearch}
      />

      <main className="main-layout">
        <DocumentList results={results} onSelect={loadDetails} />
        <DocumentDetails
          document={selected}
          summary={summary}
          onSummarize={generateSummary}
          loadingSummary={loadingSummary}
        />
      </main>
    </div>
  )
}
