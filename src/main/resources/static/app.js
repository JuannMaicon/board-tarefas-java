async function fetchTasks(status) {
  const res = await fetch(`/api/tasks?status=${status}&size=200`);
  const json = await res.json();
  return json.content || [];
}

function renderTask(t) {
  const tpl = document.getElementById('task-tpl').content.cloneNode(true);
  tpl.querySelector('.title').textContent = t.title;
  const meta = [];
  if (t.priority) meta.push(`Prioridade: ${t.priority}`);
  if (t.dueDate) meta.push(`Prazo: ${t.dueDate}`);
  tpl.querySelector('.meta').textContent = meta.join(' • ');
  tpl.querySelector('.desc').textContent = t.description || '';
  const el = tpl.querySelector('.task');

  el.querySelector('[data-action="left"]').onclick = () => moveLeft(t);
  el.querySelector('[data-action="right"]').onclick = () => moveRight(t);
  el.querySelector('[data-action="delete"]').onclick = () => del(t);

  return el;
}

async function refresh() {
  for (const status of ['TODO','DOING','DONE']) {
    const list = document.getElementById(`col-${status}`);
    list.innerHTML = '';
    const tasks = await fetchTasks(status);
    tasks.forEach(t => list.appendChild(renderTask(t)));
  }
}

async function moveLeft(t) {
  const order = ['TODO','DOING','DONE'];
  const idx = order.indexOf(t.status);
  if (idx > 0) { await fetch(`/api/tasks/${t.id}/move?to=${order[idx-1]}`, { method: 'PATCH' }); refresh(); }
}

async function moveRight(t) {
  const order = ['TODO','DOING','DONE'];
  const idx = order.indexOf(t.status);
  if (idx < order.length-1) { await fetch(`/api/tasks/${t.id}/move?to=${order[idx+1]}`, { method: 'PATCH' }); refresh(); }
}

async function del(t) {
  if (!confirm('Excluir tarefa?')) return;
  await fetch(`/api/tasks/${t.id}`, { method: 'DELETE' });
  refresh();
}

document.getElementById('new-task-form').addEventListener('submit', async (e) => {
  e.preventDefault();
  const payload = {
    title: document.getElementById('title').value.trim(),
    description: document.getElementById('desc').value.trim(),
    priority: document.getElementById('priority').value,
    dueDate: document.getElementById('due').value || null
  };
  if (!payload.title) return;
  await fetch('/api/tasks', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload)
  });
  e.target.reset();
  refresh();
});

refresh();
