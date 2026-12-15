# Fontes das imagens incluídas no APK nativo

Os arquivos abaixo são recursos locais do aplicativo; eles ficam dentro do APK e não dependem de uma conexão de internet para aparecer.

- `lego_logo.png` — [LEGO logo.svg, Wikimedia Commons](https://commons.wikimedia.org/wiki/File:LEGO_logo.svg). A marca LEGO é registrada.
- `playstation_3_logo.png` — [PlayStation 3 Logo.svg, Wikimedia Commons](https://commons.wikimedia.org/wiki/File:PlayStation_3_Logo.svg). A marca PlayStation é registrada.
- `playstation_3_wordmark.png` — [PlayStation 3 wordmark.png, Wikimedia Commons](https://commons.wikimedia.org/wiki/File:PlayStation_3_wordmark.png). Versão tipográfica que escreve “PlayStation 3”.
- `ps3_superslim_console.jpg` — [Sony-PlayStation-PS3-SuperSlim-Console-FL.jpg, Wikimedia Commons](https://commons.wikimedia.org/wiki/File:Sony-PlayStation-PS3-SuperSlim-Console-FL.jpg), foto de Evan-Amos, dedicada ao domínio público pelo autor.
- `code_input_guide.webp` — imagem de orientação enviada pelo usuário em 14 de dezembro de 2026. A imagem mostra seis espaços, setas esquerda/direita para navegar entre posições e setas cima/baixo para alterar o caractere. Foi usada sem redesenhar a interface, substituindo a versão anterior que repetia as setas laterais.
- `red_power_brick.webp` — imagem de referência do coletável Red Power Brick publicada pela [LEGO Games Wiki / Fandom](https://legogames.fandom.com/wiki/Power_Brick). A imagem é usada com atribuição à página comunitária. Esta atribuição não afirma que a imagem foi criada pela TT Games nem substitui a titularidade dos direitos da arte e das marcas LEGO.

A interface nativa substitui o fundo branco conectado às bordas da foto do console pela cor azul `#020617` do aplicativo.

## Capas completas das edições Xbox 360

- `BIONICLE Heroes` — capa frontal completa da edição Xbox 360 norte-americana (661 × 940), com faixa superior e logotipo do console preservados. Fonte: [LaunchBox Games Database • BIONICLE Heroes](https://gamesdb.launchbox-app.com/games/images/23556-bionicle-heroes). Alternativa de recuperação: [Power Up Gaming • capa frontal Xbox 360](https://www.powerupgaming.ca/products/x360-gm-binclhro).
- `LEGO Star Wars II: The Original Trilogy` — capa frontal completa da edição Xbox 360 norte-americana (1530 × 2148), com faixa superior e logotipo do console preservados. Fonte: [LaunchBox Games Database • LEGO Star Wars II Xbox 360](https://gamesdb.launchbox-app.com/games/images/7218-lego-star-wars-ii-the-original-trilogy). Alternativa de recuperação: [Retrospillkongen • edição Xbox 360](https://retrospillkongen.no/products/lego-star-wars-ii-the-original-trilogy-xbox-360-spill).

As capas usam imagens de frente completas, sem o corte central aplicado pela fonte anterior. O carregamento mantém o formato original com ajuste `Fit`, e as duas imagens possuem endereços alternativos para recuperação.

## Capa da edição PlayStation 2

- `LEGO Star Wars II: The Original Trilogy (PS2 Classic)` — capa frontal da embalagem original PlayStation 2 (edição Black Label norte-americana), com a faixa e a identificação do console PS2 visíveis. Fonte: [PSGames • LEGO Star Wars II PS2](https://psgames.ca/ps2-lego-star-wars-2-the-original-trilogy.html). A capa é carregada pelo endereço direto da imagem e precisa de conexão à internet para aparecer.


## Identificação visual das plataformas nas capas

Todas as 20 capas do catálogo PS3 exibem o wordmark PlayStation 3, e todas as 21 capas do catálogo Xbox exibem o identificador Xbox 360. Os identificadores são selos de interface separados da arte original; o logotipo impresso na embalagem continua preservado. A exibição usa ajuste `Fit` para não cortar as bordas da capa.


## Logotipos oficiais apresentados somente na visualização ampliada

- PlayStation 3 — wordmark de PlayStation 3 mantido no recurso local `playstation_3_wordmark.png`, originalmente publicado no Wikimedia Commons.
- Xbox 360 — wordmark oficial de Xbox 360 (2005), de autoria da Microsoft Corporation, disponibilizado pelo [Wikimedia Commons • Xbox 360 wordmark.svg](https://commons.wikimedia.org/wiki/File:Xbox_360_wordmark.svg). A visualização do APK usa a prévia PNG do mesmo arquivo vetorial original.

Os selos improvisados foram removidos das miniaturas e das imagens de capa. Os logotipos oficiais são mostrados separadamente, em uma faixa azul com base clara, somente quando a capa é aberta em tamanho ampliado.


## Logotipo Xbox 360 incorporado ao APK

- `xbox_360_wordmark.xml` — vetorial Android local baseado no wordmark oficial Xbox 360 de 2005, atribuído à Microsoft Corporation. Fonte original e metadados: [Wikimedia Commons • Xbox 360 wordmark.svg](https://commons.wikimedia.org/wiki/File:Xbox_360_wordmark.svg). O wordmark usa verde e cinza oficiais do arquivo, fica sobre o fundo azul da tela ampliada e é incorporado ao APK; não depende de baixar uma imagem na hora de abrir a capa.
- O antigo carregamento remoto do logo foi removido. A faixa branca que aparecia vazia quando a rede não retornava a imagem também foi eliminada. O logotipo PlayStation 3 continua como recurso local e agora fica diretamente sobre o fundo azul, em branco.


## Capas dos jogos empacotadas no APK

As 20 capas do catálogo PlayStation e as 21 capas da biblioteca Xbox 360 são baixadas durante a preparação do projeto, convertidas para WebP e incluídas em `app/src/main/assets/covers/`. As duas bibliotecas compartilham os arquivos idênticos, portanto os 41 registros usam 22 imagens locais únicas. O aplicativo lê somente esses recursos locais em tempo de execução; abrir o catálogo, navegar entre jogos e ampliar capas não exige internet, Wi‑Fi nem acesso a um servidor de imagens. Os campos `cover` e `coverFallback` permanecem nos JSONs apenas como referência de origem para reconstruir os arquivos locais.
