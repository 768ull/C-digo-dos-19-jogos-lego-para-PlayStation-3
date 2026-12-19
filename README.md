# LEGO Games: Cheat Codes

Aplicativo Android nativo feito com Kotlin e Jetpack Compose. Reúne duas bibliotecas independentes: 20 fichas para PlayStation 3 (incluindo uma edição PS2 Classics identificada como tal) e 21 jogos para Xbox 360.

## Recursos

- Banco de códigos offline, armazenado em `app/src/main/assets/games_data.json`.
- Pesquisa, filtros por jogo e categoria, contagens e visualização das capas.
- Categorias de personagens, veículos terrestres, veículos voadores, barcos, Blocos Dourados, vantagens e extras.
- Marcação de códigos usados, progresso salvo localmente, botão para copiar e Save Code para guardar códigos favoritos separados por jogo, com categoria e descrição.
- **Códigos Aleatórios** no menu Recursos: sorteia senhas reais do jogo selecionado ou da biblioteca da plataforma; itens desbloqueados por Power Brick, Studs ou progresso não entram no sorteio.
- **Desafio de códigos** no menu Recursos: sorteia uma senha real ainda não usada no ciclo da plataforma, mostra uma dica que oculta parte do nome, permite copiar a senha e pede que você identifique o personagem/item. A validação ignora diferenças de maiúsculas e pontuação; o progresso é salvo separadamente para PS3 e Xbox 360, sem repetir códigos até concluir o ciclo. É possível reiniciar o ciclo manualmente.
- Guia nativo com instruções para inserir códigos e consultar coletáveis especiais.
- Menu de datas de lançamento disponível nas duas interfaces: no PS3, datas por países/regiões; no Xbox 360, uma data documentada para cada um dos 21 jogos, com indicação da plataforma e link da fonte.
- Novo ícone combinado PS3 + Xbox 360 + LEGO fornecido pelo usuário, nos formatos quadrado, redondo e adaptativo para todas as densidades Android. A interface PS3 continua selecionada por padrão.
- Interface Android nativa: não usa WebView nem carrega a interface como site.

## LEGO Harry Potter

- **Years 1–4:** 11 códigos de PS3 confirmados que adicionam Blocos Dourados individuais. O código do detector fica em Vantagens, pois apenas ajuda a localizar blocos.
- **Years 5–7:** cinco códigos oficiais de recuperação de Blocos Dourados ausentes. Eles só funcionam com o save em pelo menos 90% de conclusão; as instruções completas aparecem no próprio aplicativo.

## LEGO Star Wars II: The Original Trilogy

- **PS2 Classic (interface PS3):** 32 personagens, 2 veículos com senha, 3 códigos de extras estéticos, 18 vantagens obtidas por Power Bricks e desbloqueios de veículos/extras por progresso/Studs. Itens sem senha são marcados como desbloqueios e não são copiáveis nem sorteados.
- **Xbox 360:** 34 personagens, 5 veículos, 20 códigos de vantagens (incluindo alternativas) e 9 extras visuais/funcionais. As senhas de personagens comuns coincidem com a lista PS2; três senhas adicionais de veículos Xbox estão em Veículos Voadores.
- O PS2 Classic continua identificado como edição emulada de PS2, não como jogo nativo de PS3.

## Identidade e versão atual

**LEGO Games: Cheat Codes — 1.5.4**. O nome aparece no inicializador Android e na interface do aplicativo. A interface PlayStation 3 continua sendo a opção inicial; Xbox 360 é a segunda opção. Cada plataforma mantém sua própria base de códigos e seu próprio menu de datas de lançamento. LEGO Dimensions agora apresenta os mesmos 33 códigos únicos nas duas interfaces, com a divergência de POWH42 documentada.

## Fontes usadas na revisão de LEGO Star Wars II

- GameFAQs — senhas PS2 e Xbox 360, extras, Power Bricks, veículos e desbloqueios: https://gamefaqs.gamespot.com/xbox360/932914-lego-star-wars-ii-the-original-trilogy/cheats e https://gamefaqs.gamespot.com/ps2/931976-lego-star-wars-ii-the-original-trilogy/faqs/45626
- Cheat Code Central — senhas e extras PS2: https://www.cheatcc.com/articles/lego-star-wars-2-the-original-trilogy-cheats-codes-cheat-codes-walkthrough-guide-faq-unlockables-for-playstation-2-ps2-psx2/

## Compilação

O workflow **Native Android APK** compila o aplicativo com Gradle e publica o APK na seção Releases do GitHub. A versão nativa 1.5.6 incorpora o modo Desafio de Códigos identificado no APK 1.5.5, preservando os bancos de códigos revisados que já estavam no código-fonte.
