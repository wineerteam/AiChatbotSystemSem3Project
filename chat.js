// public/js/chat.js
document.addEventListener('DOMContentLoaded', () => {
  const chatForm = document.getElementById('chat-form');
  const userInput = document.getElementById('user-input');
  const chatWindow = document.getElementById('chat-window');
  const configForm = document.getElementById('config-form');
  const downloadBtn = document.getElementById('download-logs');

  // simple user identifier persisted in localStorage
  let userId = localStorage.getItem('chatbotUserId');
  if (!userId) {
    userId = 'user_' + Math.random().toString(36).substr(2, 9);
    localStorage.setItem('chatbotUserId', userId);
  }

  const addMessage = (text, type) => {
    const msgDiv = document.createElement('div');
    msgDiv.className = `message ${type}`;
    msgDiv.textContent = text;
    chatWindow.appendChild(msgDiv);
    chatWindow.scrollTop = chatWindow.scrollHeight;
  };

  // Load welcome message if any (admin config)
  fetch('/api/config')
    .then(res => res.json())
    .then(cfg => {
      if (cfg.welcomeMessage) {
        addMessage(cfg.welcomeMessage, 'bot');
      }
    })
    .catch(() => {});

  // Chat form submit
  chatForm.addEventListener('submit', async e => {
    e.preventDefault();
    const query = userInput.value.trim();
    if (!query) return;
    addMessage(query, 'user');
    userInput.value = '';
    try {
      const resp = await fetch('/api/query', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ query, userId })
      });
      const data = await resp.json();
      addMessage(data.reply, 'bot');
    } catch (err) {
      addMessage('Error contacting server.', 'bot');
    }
  });

  // Admin config submit
  configForm.addEventListener('submit', async e => {
    e.preventDefault();
    const welcomeMessage = document.getElementById('welcome-msg').value.trim();
    try {
      await fetch('/api/config', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ welcomeMessage })
      });
      alert('Configuration updated.');
    } catch (err) {
      alert('Failed to update config.');
    }
  });

  // Download logs
  downloadBtn.addEventListener('click', async () => {
    try {
      const resp = await fetch('/api/logs');
      const logs = await resp.json();
      const blob = new Blob([JSON.stringify(logs, null, 2)], { type: 'application/json' });
      const url = URL.createObjectURL(blob);
      const a = document.createElement('a');
      a.href = url;
      a.download = 'interaction_logs.json';
      a.click();
      URL.revokeObjectURL(url);
    } catch (err) {
      alert('Failed to download logs.');
    }
  });
});
