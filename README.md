# Códigos LEGO PS3 — Android nativo

Aplicativo Android nativo feito com Kotlin e Jetpack Compose para consultar códigos dos 19 jogos LEGO de PlayStation 3.

## Recursos

- Banco de códigos offline, armazenado em `app/src/main/assets/games_data.json`.
- Pesquisa, filtros por jogo e categoria, contagens e visualização das capas.
- Categorias de personagens, veículos terrestres, veículos voadores, barcos, Blocos Dourados, vantagens e extras.
- Marcação de códigos usados, progresso salvo localmente, botão para copiar e Save Code para guardar códigos favoritos separados por jogo, com categoria e descrição.
- Guia nativo com instruções para inserir códigos e consultar coletáveis especiais.
- Menu de datas de lançamento: primeira data registrada para PS3 em cada jogo, 81 datas regionais documentadas em 8 países/regiões, incluindo o Brasil em 7 jogos, filtro por país/região, fontes individuais para registros novos e distinção entre lançamentos digitais e físicos.
- Novo ícone combinado PS3 + Xbox 360 + LEGO fornecido pelo usuário, nos formatos quadrado, redondo e adaptativo para todas as densidades Android. A interface PS3 continua selecionada por padrão.
- Interface Android nativa: não usa WebView nem carrega a interface como site.

## LEGO Harry Potter

- **Years 1–4:** 11 códigos de PS3 confirmados que adicionam Blocos Dourados individuais. O código do detector fica em Vantagens, pois apenas ajuda a localizar blocos.
- **Years 5–7:** cinco códigos oficiais de recuperação de Blocos Dourados ausentes. Eles só funcionam com o save em pelo menos 90% de conclusão; as instruções completas aparecem no próprio aplicativo.

## Versão atual

**1.4.5** — primeira interface Xbox 360 com paleta verde e imagem do console enviada, seletor deslizável Xbox 360/PS3 no cabeçalho e dois pontos indicadores temporários durante o arrasto. Xbox 360 é a interface inicial; a interface PS3 original permanece selecionável. Nesta etapa somente a identidade visual muda: a base de códigos continua sendo a já cadastrada para PS3. Todos os 19 jogos e recursos permanecem.

## Compilação

O workflow **Native Android APK** compila o aplicativo com Gradle e publica o APK na seção Releases do GitHub.
