# Códigos LEGO PS3 — Projeto de Código-Fonte (Web / PWA)

Estrutura do projeto:
- `index.html` — Estrutura principal da página e modais
- `css/styles.css` — Folha de estilos completa
- `js/app.js` — Dados dos 19 jogos, filtros, busca, salvamento local e lógica PWA
- `manifest.json` — Manifesto Web App (PWA)
- `sw.js` — Service Worker para cache offline
- `icons/` — Ícones PNG (`icon-192.png` e `icon-512.png`)

Como rodar localmente:
1. Extraia o arquivo ZIP.
2. Para testar o PWA e o Service Worker localmente, sirva a pasta com um servidor HTTP simples (ex.: `python3 -m http.server 8080`) e acesse `http://localhost:8080`.
3. Para publicar online com HTTPS e instalar no Android, envie a pasta para Netlify Drop, GitHub Pages ou Vercel.
