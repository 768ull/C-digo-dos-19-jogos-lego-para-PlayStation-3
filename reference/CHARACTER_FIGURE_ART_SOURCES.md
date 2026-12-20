# Figuras originais dos personagens

O botão **Ver Figuras** abre um visualizador em tela cheia. Os retratos não aparecem nos cartões da lista: são carregados diretamente de arquivos locais do APK.

## Regra de associação

Cada retrato precisa vir de um pacote de ícones identificado para o mesmo jogo. A associação usa o nome do arquivo do ícone e o nome do personagem, com aliases explícitos apenas quando o próprio jogo usa um identificador interno diferente. O empacotador não pesquisa em outro jogo, não usa capas e não escolhe um personagem parecido para preencher lacunas.

Os arquivos são convertidos para WebP preservando transparência e ficam em `app/src/main/assets/characters/`. O caminho é gravado no quinto campo do registro do personagem nos dois bancos offline.

## Pacotes confirmados e usados

| Jogo | Fonte de ícones | Observação |
|---|---|---|
| LEGO Batman: The Videogame | [The Spriters Resource — Character Icons](https://www.spriters-resource.com/pc_computer/legobatman/asset/502729/) | Pacote de PNGs separados e nomeados por personagem. |
| LEGO Batman 2: DC Super Heroes | [The Spriters Resource — Icons](https://www.spriters-resource.com/pc_computer/legobatman2dcsuperheroes/asset/488728/) | Pacote de PNGs individuais; veículos e outros ícones são ignorados se não corresponderem a um personagem do banco. |
| LEGO Marvel's Avengers | [The Spriters Resource — Character Icons](https://www.spriters-resource.com/pc_computer/legomarvelsavengers/asset/502972/) | Pacote de PNGs separados e nomeados por personagem. |

Esses pacotes são identificados pelo título do jogo. Eles não são misturados entre si. Os retratos disponibilizados são os ícones do jogo para PC do mesmo título; a interface PS3/Xbox 360 os usa apenas quando o nome e o jogo coincidem.

## Cobertura incompleta intencional

Nem todos os jogos da biblioteca possuem, nas fontes confirmadas até agora, arquivos individuais com nomes suficientes para associar cada retrato sem adivinhação. Em alguns títulos há apenas uma folha grande de ícones sem rótulos individuais, ou imagens de conquistas/capas que não são retratos de personagens.

Nesses casos, o botão continua abrindo a tela do personagem, mas a tela informa que a figura original ainda não foi incorporada. Isso é intencional: não usar imagem genérica, retrato de outro jogo ou associação por semelhança é um requisito de qualidade.

## Créditos e uso

Os arquivos de ícones são preservados pelo The Spriters Resource e foram enviados pela comunidade. Consulte as páginas acima para os detalhes e créditos de cada pacote. Os personagens e a arte original pertencem aos respectivos titulares de LEGO, TT Games e Warner Bros. Interactive Entertainment. O aplicativo não reivindica propriedade dessas imagens.
