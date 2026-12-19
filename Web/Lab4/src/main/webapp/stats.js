document.addEventListener('DOMContentLoaded', () => {
    const modal = document.getElementById('modal');
    const close = () => modal.classList.remove('open');

    document.getElementById('clear-open').addEventListener('click', () => modal.classList.add('open'));
    document.getElementById('clear-cancel').addEventListener('click', close);
    modal.addEventListener('click', e => { if (e.target === modal) close(); });
    document.addEventListener('keydown', e => { if (e.key === 'Escape') close(); });
});