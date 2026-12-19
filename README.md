# LEGO Games: Cheat Codes

Aplicativo Android nativo feito com Kotlin e Jetpack Compose. Reúne duas bibliotecas independentes: 20 fichas para PlayStation 3 (incluindo uma edição PS2 Classics identificada como tal) e 21 jogos para Xbox 360.

## Recursos

- Banco de códigos offline, armazenado em `app/src/main/assets/games_data.json`.
- Pesquisa, filtros por jogo e categoria, contagens e visualização das capas.
- Categorias de personagens, veículos terrestres, veículos voadores, barcos, Blocos Dourados, vantagens e extras.
- Marcação de códigos usados, progresso salvo localmente, botão para copiar e Save Code para guardar códigos favoritos separados por jogo, com categoria e descrição.
- **Códigos Aleatórios** é um único recurso, disponível no menu Recursos e em um cartão na tela inicial. O sorteio percorre sempre os 20 jogos da biblioteca PS3 ou os 21 jogos Xbox 360, sem ficar preso ao jogo/filtro selecionado. Inclui senhas reais de personagens, veículos terrestres, veículos voadores, barcos, vantagens, extras e combinações de botões; itens liberados apenas por fases, Power Bricks ou Studs não entram. Cada ciclo evita repetir a mesma entrada, com progresso salvo separadamente por plataforma. A janela mostra o código para copiar, uma dica e a opção de conferir/revelar o nome do item.
- Guia nativo com instruções para inserir códigos e consultar coletáveis especiais.
- Menu de datas de lançamento disponível nas duas interfaces: no PS3, datas por países/regiões; no Xbox 360, uma data documentada para cada um dos 21 jogos, com indicação da plataforma e link da fonte.
- Novo ícone combinado PS3 + Xbox 360 + LEGO fornecido pelo usuário, nos formatos quadrado, redondo e adaptativo para todas as densidades Android. A interface PS3 continua selecionada por padrão.
- Interface Android nativa: não usa WebView nem carrega a interface como site.

## LEGO Harry Potter

- **Years 1–4:** 11 códigos de PS3 confirmados que adicionam Blocos Dourados individuais. O código do detector fica em Vantagens, pois apenas ajuda a localizar blocos.
- **Years 5–7:** cinco códigos oficiais de recuperação de Blocos Dourados ausentes. Eles só funcionam com o save em pelo menos 90% de conclusão; as instruções completas aparecem no próprio aplicativo.

## LEGO Star Wars II: The Original Trilogy

- **PS2 Classic (interface PS3):** 40 senhas/cheats inseríveis na Cantina: 32 personagens, 2 veículos, 5 extras/códigos gerais e 1 bônus de Studs. Os 18 efeitos obtidos por Power Bricks e os veículos/extras liberados por progresso continuam identificados à parte, sem serem apresentados como códigos.
- **Xbox 360:** 34 personagens, 5 veículos, 20 códigos de vantagens (incluindo alternativas) e 9 extras visuais/funcionais. As senhas de personagens comuns coincidem com a lista PS2; três senhas adicionais de veículos Xbox estão em Veículos Voadores.
- O PS2 Classic continua identificado como edição emulada de PS2, não como jogo nativo de PS3.

## Identidade e versão atual

**LEGO Games: Cheat Codes — 1.5.8**. O nome aparece no inicializador Android e na interface do aplicativo. A interface PlayStation 3 continua sendo a opção inicial; Xbox 360 é a segunda opção. Cada plataforma mantém sua própria base de códigos e seu próprio menu de datas de lançamento. LEGO Dimensions agora apresenta os mesmos 33 códigos únicos nas duas interfaces, com a divergência de POWH42 documentada.

## Fontes usadas na revisão de LEGO Star Wars II

- GameFAQs — lista PS2 (senhas de personagens/veículos e extras), além das categorias separadas de PSP e Xbox: https://gamefaqs.gamespot.com/ps2/931976-lego-star-wars-ii-the-original-trilogy/cheats
- Cheat Happens — lista de senhas para PlayStation 2: https://www.cheathappens.com/12238-PlayStation_2-LEGO_Star_Wars_2_The_Original_Trilogy_cheats
- GamesRadar — senha de 10 Studs, códigos gerais da Cantina e diferenças de plataforma: https://www.gamesradar.com/lego-star-wars-ii-the-original-trilogy/cheats/
- Cheatbook — lista de personagens e extras por senha e separação de desbloqueios por progresso/Power Bricks: https://www.cheatbook.de/files/legostars2.htm
- Critical Hits — referência enviada pelo usuário, com personagens, extras e veículos; a lista mistura códigos sem identificação precisa da plataforma: https://criticalhits.com.br/dicas/lego-star-wars-2-the-original-trilogy-todos-os-codigos-e-cheats/
- LiveAbout — guia identificado como PS2, inclui Anakin fantasma, Yoda fantasma e Big Red Nose: https://www.liveabout.com/lego-star-wars-ii-trilogy-cheats-3406209
- LEGO Games Fandom — página de códigos do LSW2 enviada pelo usuário: https://legogames.fandom.com/wiki/Enter_Code/LSW2

**Critério de plataforma:** códigos identificados nas fontes como exclusivos de PSP, Xbox ou Xbox 360 (por exemplo, as senhas adicionais de 4-LOM, Admiral Ackbar e alguns veículos) não são misturados à ficha PS2 Classic. O Tusken Raider usa PEJ821; NAH118 é Greedo. DRX728 foi excluído da ficha PS2 porque aparece na seção marcada GameCube do GameFAQs.

## Compilação

O workflow **Native Android APK** compila o aplicativo com Gradle e publica o APK na seção Releases do GitHub. A versão 1.5.8 unifica o sorteio e a identificação de códigos em um só recurso, com cobertura global das duas bibliotecas e ciclos sem repetição.
