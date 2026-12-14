# Códigos LEGO PS3 — Android nativo

Aplicativo Android nativo feito com Kotlin e Jetpack Compose para consultar códigos dos 19 jogos LEGO de PlayStation 3.

## Recursos

- Banco de códigos offline, armazenado em `app/src/main/assets/games_data.json`.
- Pesquisa, filtros por jogo e categoria, contagens e visualização das capas.
- Categorias de personagens, veículos terrestres, veículos voadores, barcos, Blocos Dourados, vantagens e extras.
- Marcação de códigos usados, progresso salvo localmente, botão para copiar e Save Code para guardar códigos favoritos separados por jogo, com categoria e descrição.
- Guia nativo com instruções para inserir códigos e consultar coletáveis especiais.
- Menu de datas de lançamento: primeira data registrada para PS3 em cada jogo, 81 datas regionais documentadas em 8 países/regiões, incluindo o Brasil em 7 jogos, filtro por país/região, fontes individuais para registros novos e distinção entre lançamentos digitais e físicos.
- Ícone PS3 Fat/LEGO baseado na imagem fornecida, com recursos quadrados, redondos e adaptativos para todas as densidades Android.
- Interface Android nativa: não usa WebView nem carrega a interface como site.

## LEGO Harry Potter

- **Years 1–4:** 11 códigos de PS3 confirmados que adicionam Blocos Dourados individuais. O código do detector fica em Vantagens, pois apenas ajuda a localizar blocos.
- **Years 5–7:** cinco códigos oficiais de recuperação de Blocos Dourados ausentes. Eles só funcionam com o save em pelo menos 90% de conclusão; as instruções completas aparecem no próprio aplicativo.

## Versão atual

**1.4.2** — ícone PS3 Fat/LEGO com faixa branca externa removida e preenchida em azul-marinho, preservando os detalhes brancos internos (logo LEGO e inscrição PS3) e mantendo área segura contra cortes do launcher Android.

## Compilação

O workflow **Native Android APK** compila o aplicativo com Gradle e publica o APK na seção Releases do GitHub.
