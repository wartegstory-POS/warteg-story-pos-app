/* Warteg Story POS - Service Worker
   Tampil instan dari cache (tetap jalan offline). Versi baru diambil lewat cek versi di launcher. */
const CACHE = 'ws-pos-v1';
const KEY = new URL('index.html', self.registration.scope).href;

self.addEventListener('install', (e) => {
  e.waitUntil((async () => {
    try {
      const res = await fetch(KEY + '?t=' + Date.now(), { cache: 'reload' });
      if (res.ok) { const c = await caches.open(CACHE); await c.put(new Request(KEY), res); }
    } catch (_) {}
    self.skipWaiting();
  })());
});

self.addEventListener('activate', (e) => {
  e.waitUntil((async () => {
    const ks = await caches.keys();
    await Promise.all(ks.filter((k) => k !== CACHE).map((k) => caches.delete(k)));
    await self.clients.claim();
  })());
});

self.addEventListener('fetch', (e) => {
  const req = e.request;
  if (req.method !== 'GET' || req.mode !== 'navigate') return;
  const url = new URL(req.url);
  if (url.origin !== location.origin || url.pathname.endsWith('offline.html')) return;
  e.respondWith((async () => {
    const cache = await caches.open(CACHE);
    if (url.searchParams.has('ws_update')) {
      try {
        const res = await fetch(KEY + '?t=' + Date.now(), { cache: 'reload' });
        if (res.ok) { await cache.put(new Request(KEY), res.clone()); return res; }
      } catch (_) {}
    }
    const hit = await cache.match(new Request(KEY));
    if (hit) return hit;
    try {
      const res = await fetch(req);
      if (res.ok && (url.pathname.endsWith('/') || url.pathname.endsWith('index.html'))) cache.put(new Request(KEY), res.clone());
      return res;
    } catch (_) {
      return new Response('<meta charset="utf-8"><meta name="viewport" content="width=device-width"><body style="font-family:sans-serif;padding:32px;text-align:center"><h2>Tidak ada internet</h2><p>Sambungkan internet lalu buka kembali aplikasi.</p>', { status: 503, headers: { 'Content-Type': 'text/html; charset=utf-8' } });
    }
  })());
});
