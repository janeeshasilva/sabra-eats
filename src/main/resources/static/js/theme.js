(function () {
  var root = document.documentElement, saved = null;
  try { saved = localStorage.getItem('sabra-theme'); } catch (e) {}
  root.setAttribute('data-bs-theme', saved || (matchMedia('(prefers-color-scheme: dark)').matches ? 'dark' : 'light'));
  document.addEventListener('DOMContentLoaded', function () {
    var b = document.getElementById('themeToggle');
    if (!b) return;
    function sync() {
      var dark = root.getAttribute('data-bs-theme') === 'dark';
      b.textContent = dark ? '☀️' : '🌙';
      b.setAttribute('aria-label', dark ? 'Switch to light mode' : 'Switch to dark mode');
    }
    sync();
    b.addEventListener('click', function () {
      var next = root.getAttribute('data-bs-theme') === 'dark' ? 'light' : 'dark';
      root.setAttribute('data-bs-theme', next);
      try { localStorage.setItem('sabra-theme', next); } catch (e) {}
      sync();
    });
  });
})();
