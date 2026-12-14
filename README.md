# Códigos LEGO PS3 — APK baseado no projeto-fonte original

O aplicativo Android empacota localmente o projeto Web/PWA fornecido no
arquivo codigos-lego-ps3-projeto-fonte.zip, sem recriar a interface em telas
simplificadas. Os arquivos HTML, CSS, JavaScript, manifesto, Service Worker
e ícones são copiados para app/src/main/assets/www/.

## Recursos do projeto-fonte preservados no APK
- Menu lateral com os 19 jogos, filtro e navegação por gesto.
- Pesquisa de códigos por nome, descrição e código, neste jogo ou em todos.
- Filtros por categoria com contagens.
- Capas dos jogos, fallback de imagem e modal para ampliar a capa.
- Marcação de códigos usados, progresso global e salvamento local.
- Restauração de pesquisa, filtros, jogo selecionado e posição de rolagem.
- Renderização em lotes, cache de imagens por IndexedDB e Service Worker.
- Layout, estilos e interações da versão Web/PWA original.

## Android
O APK usa um WebView local com WebViewAssetLoader em origem HTTPS
appassets.androidplatform.net, para manter armazenamento do navegador,
IndexedDB e Service Worker. O conteúdo principal é carregado dos arquivos
dentro do APK; não depende de hospedar o site.

As capas e logos remotos ainda precisam de conexão na primeira carga.
O cache de imagens do projeto-fonte pode manter offline as imagens que
o servidor permita armazenar.

## Compilação
GitHub Actions → Android Debug APK. O artefato é
LEGO-PS3-web-source-debug-apk; a versão publicada fica em Releases.
