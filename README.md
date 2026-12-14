# Códigos LEGO PS3 — Android nativo

Aplicativo Android nativo feito com Kotlin e Jetpack Compose para consultar códigos dos 19 jogos LEGO de PlayStation 3.

## Recursos

- Banco de códigos offline, armazenado em `app/src/main/assets/games_data.json`.
- Pesquisa, filtros por jogo e categoria, contagens e visualização das capas.
- Categorias de personagens, veículos terrestres, veículos voadores, barcos, Blocos Dourados, vantagens e extras.
- Marcação de códigos usados, progresso salvo localmente e botão para copiar códigos.
- Guia nativo com instruções para inserir códigos e consultar coletáveis especiais.
- Interface Android nativa: não usa WebView nem carrega a interface como site.

## LEGO Harry Potter

- **Years 1–4:** 11 códigos de PS3 confirmados que adicionam Blocos Dourados individuais. O código do detector fica em Vantagens, pois apenas ajuda a localizar blocos.
- **Years 5–7:** cinco códigos oficiais de recuperação de Blocos Dourados ausentes. Eles só funcionam com o save em pelo menos 90% de conclusão; as instruções completas aparecem no próprio aplicativo.

## Versão atual

**1.3.1** — recorte automático do espaço vazio do PlayStation 3 Fat, remoção do fundo embutido para usar exatamente o azul do painel e aumento do tamanho do console na tela inicial.

## Compilação

O workflow **Native Android APK** compila o aplicativo com Gradle e publica o APK na seção Releases do GitHub.
