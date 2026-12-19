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
- **Tema unificado:** a interface PS3 e a interface Xbox 360 usam exatamente a mesma paleta azul-marinho, ardósia, dourado e links azuis. Indicadores verdes de progresso, códigos usados e respostas foram substituídos por dourado/azul; o wordmark Xbox 360 também usa dourado/cinza. A seleção continua trocando os bancos de dados, nomes, guias e informações próprios de cada plataforma.
- Interface Android nativa: não usa WebView nem carrega a interface como site.

## LEGO Harry Potter

- **Years 1–4:** 11 códigos de PS3 confirmados que adicionam Blocos Dourados individuais. O código do detector fica em Vantagens, pois apenas ajuda a localizar blocos.
- **Years 5–7:** cinco códigos oficiais de recuperação de Blocos Dourados ausentes. Eles só funcionam com o save em pelo menos 90% de conclusão; as instruções completas aparecem no próprio aplicativo.

## LEGO Star Wars II: The Original Trilogy

- **PS2 Classic (interface PS3):** 64 senhas digitáveis na Cantina: 32 personagens, 2 veículos (TIE Fighter e TIE Interceptor), 9 extras e 21 entradas de vantagens (18 efeitos + NKG023 e senhas alternativas). A ficha também inclui o conjunto de 27 senhas de Extras/Vantagens que o usuário relata ter utilizado na edição PS2. A lista pública localizada para esse conjunto está categorizada como Xbox 360, enquanto guias específicos de PS2 documentam os 18 efeitos como Power Bricks; essa ressalva de origem está registrada na ficha. Nenhum código hexadecimal de GameShark, CodeBreaker ou Action Replay foi inserido. Códigos de veículos atribuídos especificamente a PSP/Xbox continuam separados.
- **Xbox 360:** 36 personagens, 5 veículos (incluindo TIE Bomber, TIE Fighter de Vader e Imperial Shuttle), 20 entradas de vantagens (incluindo senhas alternativas) e 9 extras visuais/funcionais. Inclui Admiral Ackbar (VFR800) e Princess Leia (Prisoner, BVX872). O conjunto de 27 efeitos de Extras/Vantagens é o publicado em listas Xbox 360.
- O PS2 Classic continua identificado como edição emulada de PS2, não como jogo nativo de PS3.

## Identidade e versão atual

**LEGO Games: Cheat Codes — 1.6.1**. O nome aparece no inicializador Android e na interface do aplicativo. A interface PlayStation 3 continua sendo a opção inicial; Xbox 360 é a segunda opção. Cada plataforma mantém sua própria base de códigos e seu próprio menu de datas de lançamento. LEGO Dimensions agora apresenta os mesmos 33 códigos únicos nas duas interfaces, com a divergência de POWH42 documentada.

## Fontes usadas na revisão de LEGO Star Wars II

- PSX Data Center — dados da edição PS2 PAL, códigos de Cantina e identificação do disco: https://psxdatacenter.com/psx2/games2/SLES-54221.html
- SuperCheats PS2 — códigos da edição PlayStation 2, separando extras/códigos de desbloqueios por progresso: https://www.supercheats.com/playstation2/legostarwarsiitheoriginaltrilogy.htm
- AbsolutCheats PS2 — códigos PS2, incluindo o multiplicador de Studs x8 NKG023: https://www.absolutcheats.com/ps2/lego-star-wars-ii-the-original-trilogy-cheats
- Cheat Code Central e Dicas e Detonados — listas independentes de senhas PS2 para personagens e dois veículos: https://www.cheatcc.com/articles/lego-star-wars-2-the-original-trilogy-cheats-codes-cheat-codes-walkthrough-guide-faq-unlockables-for-playstation-2-ps2-psx2/ e https://www.dicasedetonados.com/ps2/lego-star-wars-ii-the-original-trilogy/dicas-codigos-manhas/
- GameFAQs Xbox — confirma YTD318, BAJ199 e PPL442 na lista Xbox; GameFAQs PSP identifica os três como bônus PSP em seção própria: https://gamefaqs.gamespot.com/xbox/931975-lego-star-wars-ii-the-original-trilogy/cheats e https://gamefaqs.gamespot.com/ps2/931976-lego-star-wars-ii-the-original-trilogy/cheats
- SuperCheats Xbox 360 — lista dos 27 efeitos de Extras/Vantagens e senhas alternativas, incluindo os códigos de pontuação, invencibilidade e detector de minikits: https://www.supercheats.com/xbox360/lego-star-wars-ii-the-original-trilogy/10117/unlock-extras/
- Critical Hits — referência geral enviada pelo usuário, sem separar por plataforma e com uma atribuição incorreta de NAH118 ao Tusken Raider; a edição PS2 usa PEJ821 para Tusken Raider e NAH118 para Greedo: https://criticalhits.com.br/games/lego-star-wars-2-the-original-trilogy-todos-os-codigos-e-cheats

**Critério de plataforma:** códigos identificados nas fontes como exclusivos de PSP, Xbox ou Xbox 360 (por exemplo, as senhas adicionais de 4-LOM, Admiral Ackbar e alguns veículos) não são misturados à ficha PS2 Classic. O Tusken Raider usa PEJ821; NAH118 é Greedo. DRX728 aparece marcado como GameCube no índice do GameFAQs, mas foi incluído na ficha PS2 nesta revisão como senha de Self Destruct por constar na lista de 27 códigos incorporada com base no relato de uso do usuário; a origem pública localizada para esse código ainda é a lista Xbox 360, não uma confirmação independente PS2.

## Compilação

O workflow **Native Android APK** compila o aplicativo com Gradle e publica o APK na seção Releases do GitHub. A versão 1.6.1 unifica o sorteio e a identificação de códigos em um só recurso, com cobertura global das duas bibliotecas e ciclos sem repetição.
