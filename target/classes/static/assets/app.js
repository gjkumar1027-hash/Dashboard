let columns = [];
async function loadColumns() {
  const res = await fetch('/api/columns');
  columns = await res.json();
}
async function loadData() {
  const q = document.getElementById('search').value;
  const res = await fetch(`/api/data?q=${q}`);
  const rows = await res.json();
  renderTable(rows);
}
function renderTable(rows) {
  const table = document.getElementById('dataTable');
  table.innerHTML = '';
  const thead = document.createElement('tr');
  columns.forEach(c => {
    const th = document.createElement('th');
    th.innerText = c.name;
    thead.appendChild(th);
  });
  table.appendChild(thead);
  rows.forEach(r => {
    const tr = document.createElement('tr');
    columns.forEach(c => {
      const td = document.createElement('td');
      td.innerText = r[c.name] || '';
      tr.appendChild(td);
    });
    table.appendChild(tr);
  });
}
(async function init() {
  await loadColumns();
  await loadData();
})();