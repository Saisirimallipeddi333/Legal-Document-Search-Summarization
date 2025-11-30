import React from 'react'

export default function DocumentDetails({ document, summary, onSummarize, loadingSummary }) {
  if (!document) {
    return (
      <div className="panel details-panel">
        <h2>Document Preview</h2>
        <p className="empty-state">Select a document from the left to view details and summaries.</p>
      </div>
    )
  }

  return (
    <div className="panel details-panel">
      <div className="details-header">
        <h2>{document.title}</h2>
        {document.caseNumber && <span className="meta">Case: {document.caseNumber}</span>}
      </div>
      <div className="details-body">
        <h3>Full Text</h3>
        <div className="document-content">
          {document.content}
        </div>
      </div>
      <div className="summary-section">
        <div className="summary-header">
          <h3>AI Summary</h3>
          <button className="secondary-btn" onClick={onSummarize} disabled={loadingSummary}>
            {loadingSummary ? 'Summarizing...' : 'Generate Summary'}
          </button>
        </div>
        <div className="summary-content">
          {summary ? summary : <p className="empty-state">Click "Generate Summary" to see a concise overview.</p>}
        </div>
      </div>
    </div>
  )
}
