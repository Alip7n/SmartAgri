const form = document.getElementById('data-form');
const resultDiv = document.getElementById('result');
const dropZone = document.getElementById('drop-zone');
const imageInput = document.getElementById('image');
let file;

['dragenter','dragover'].forEach(evt => { dropZone.addEventListener(evt, e => { e.preventDefault(); dropZone.classList.add('dragover'); }); });
['dragleave','drop'].forEach(evt => { dropZone.addEventListener(evt, e => { e.preventDefault(); dropZone.classList.remove('dragover'); }); });

dropZone.addEventListener('drop', e => { file = e.dataTransfer.files[0]; dropZone.querySelector('p').textContent = file.name; });
dropZone.addEventListener('click', () => imageInput.click());
imageInput.addEventListener('change', () => { file = imageInput.files[0]; dropZone.querySelector('p').textContent = file.name; });

form.addEventListener('submit', async e => {
  e.preventDefault();
  const moisture = document.getElementById('moisture').value;
  const temperature = document.getElementById('temperature').value;
  const ph = document.getElementById('ph').value;
  const sunlight = document.getElementById('sunlight').value;
  const crop = document.getElementById('crop').value;
  const formData = new FormData();
  formData.append('moisture', moisture);
  formData.append('temperature', temperature);
  formData.append('ph', ph);
  formData.append('sunlight', sunlight);
  formData.append('crop', crop);
  if (file) formData.append('image', file);
  resultDiv.textContent = 'Analyzing...';

  const res = await fetch('/analyze', { method:'POST', body: formData });
  const data = await res.json();
  resultDiv.innerHTML = `<h3>Recommendation:</h3><p>${data.recommendation}</p>`;
});