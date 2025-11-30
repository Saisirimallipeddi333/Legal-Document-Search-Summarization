import React from 'react'

export default function DocumentList({ results, onSelect }) {
  return (
    <div className="panel list-panel">
      <h2>Results</h2>
      {results.length === 0 && <p className="empty-state">No results yet. Try searching above.</p>}
      <ul className="result-list">
        {results.map((doc) => (
          <li
            key={doc.id}
            className="result-item"
            onClick={() => onSelect(doc)}
          >
            <h3>{doc.title}</h3>
            <p className="snippet">{doc.snippet}</p>
            {doc.caseNumber && <span className="meta">Case: {doc.caseNumber}</span>}
          </li>
        ))}
      </ul>
    </div>
  )
}
