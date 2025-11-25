// server.js
const express = require('express');
const bodyParser = require('body-parser');
const cors = require('cors');
const path = require('path');

const app = express();
const PORT = process.env.PORT || 8080;

app.use(cors());
app.use(bodyParser.json());
app.use(express.static(path.join(__dirname, 'public')));

// Simple in-memory storage for configuration, logs, feedback
let chatbotConfig = {};
let interactionLogs = [];
let feedbacks = [];

// Admin API routes
app.post('/api/config', (req, res) => {
  chatbotConfig = { ...chatbotConfig, ...req.body };
  res.json({ success: true, message: 'Configuration updated.' });
});

app.get('/api/config', (req, res) => {
  res.json(chatbotConfig);
});

app.get('/api/logs', (req, res) => {
  res.json(interactionLogs);
});

app.post('/api/feedback', (req, res) => {
  feedbacks.push(req.body);
  res.json({ success: true, message: 'Feedback received.' });
});

// User interaction endpoint (mock response)
app.post('/api/query', (req, res) => {
  const { query, userId } = req.body;
  const response = {
    reply: `You asked: "${query}". This is a placeholder response.`,
    timestamp: new Date().toISOString()
  };
  // Log interaction
  interactionLogs.push({ userId, query, response, timestamp: new Date().toISOString() });
  res.json(response);
});

// Fallback to index.html for SPA routes
app.get('*', (req, res) => {
  res.sendFile(path.join(__dirname, 'public', 'index.html'));
});

app.listen(PORT, () => {
  console.log(`AI Chatbot server running on http://localhost:${PORT}`);
});
