import React from 'react'

export default function SearchBar({ mode, setMode, query, setQuery, onSearch }) {
  return (
    <div className="search-bar">
      <input
        className="search-input"
        placeholder="Search legal documents (case number, title, clause...)"
        value={query}
        onChange={(e) => setQuery(e.target.value)}
      />
      <select
        className="mode-select"
        value={mode}
        onChange={(e) => setMode(e.target.value)}
      >
        <option value="keyword">Keyword</option>
        <option value="semantic">Semantic</option>
      </select>
      <button className="primary-btn" onClick={onSearch}>
        Search
      </button>
    </div>
  )
}
