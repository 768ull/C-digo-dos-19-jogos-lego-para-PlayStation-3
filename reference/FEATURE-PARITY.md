# Mapa de recursos: Web original → Android nativo

Este documento registra a preservação das fontes e os recursos transferidos para a implementação nativa.

## Fontes preservadas

- Projeto Web/PWA original completo: `codigos-lego-ps3-projeto-fonte.zip`.
- Cópia extraída do Web/PWA: `reference/original-web-source/`.
- Outro pacote PWA original: `codigos-lego-ps3-pwa.zip`.
- Pacotes Android originais: `codigos-lego-ps3-android-nativo (1).zip` e `codigos-lego-ps3-android-nativo.zip`.
- Tela Kotlin/Compose anterior: `reference/android-native-compose/MainActivity.kt`.
- Dados originais: `app/src/main/assets/games_data.json` (19 jogos, 900 registros de códigos e 6 categorias).

## Recursos nativos implementados

| Recurso existente na aplicação original | Implementação Android |
| --- | --- |
| Menu lateral e fechamento por gesto | `ModalNavigationDrawer` do Compose |
| Busca no menu por nome/ano | Campo Compose e lista lazy |
| Busca de personagem, veículo, descrição e código | Campo Compose e filtro Kotlin |
| Escopo de um jogo ou todos os jogos | Chips nativos |
| Filtros de categoria e contagens | Chips nativos com contagem por categoria |
| Navegação cronológica pelos 19 jogos | Lista lazy em ordem de lançamento |
| Seções agrupadas por categoria | Cabeçalhos de categoria nativos |
| Instruções e notas de cada jogo | Cartões Compose |
| Capas, alternativa e visualização ampliada | Coil e diálogo Compose |
| Copiar código | Área de transferência Android |
| Marcar códigos usados e progresso | Preferências locais Android |
| Restaurar busca, jogo, filtros e rolagem | SharedPreferences e LazyListState |
| Renderização em lotes | LazyColumn (carregamento sob demanda nativo) |
| Avisos de busca sem resultados | Mensagens Compose |

## Recursos exclusivos de PWA

O prompt `beforeinstallprompt` e o Service Worker são mecanismos próprios de instalação/cache do navegador. Eles permanecem no projeto Web/PWA de referência, mas não são usados pelo APK. O APK é instalado pelo Android e a interface do APK não é carregada por WebView.
