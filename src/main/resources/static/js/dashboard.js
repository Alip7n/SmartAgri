async function loadHistory() {
    try {
      const res = await fetch('/history');
      const history = await res.json();
      const tbody = document.querySelector('#history-table tbody');
      history.forEach(item => {
        const row = document.createElement('tr');
        row.innerHTML = `
          <td>${new Date(item.timestamp).toLocaleString()}</td>
          <td>${item.moisture}%</td>
          <td>${item.temperature}°C</td>
          <td>${item.ph}</td>
          <td>${item.sunlight}h</td>
          <td>${item.crop}</td>
          <td>${item.recommendation}</td>
        `;
        tbody.appendChild(row);
      });
    } catch (err) {
      console.error('Failed to load history:', err);
    }
  }
  window.onload = loadHistory;