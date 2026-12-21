const CATEGORIES = [
      { id: 'personagens', label: 'Personagens', emoji: '👤', badgeClass: 'bg-sky-500/15 text-sky-300 border-sky-500/30', borderClass: 'border-sky-500/30', headerBg: 'from-sky-500/15 to-transparent' },
      { id: 'veiculos', label: 'Carros & Terrestres', emoji: '🚗', badgeClass: 'bg-rose-500/15 text-rose-300 border-rose-500/30', borderClass: 'border-rose-500/30', headerBg: 'from-rose-500/15 to-transparent' },
      { id: 'voadores', label: 'Veículos Voadores', emoji: '✈️', badgeClass: 'bg-indigo-500/15 text-indigo-300 border-indigo-500/30', borderClass: 'border-indigo-500/30', headerBg: 'from-indigo-500/15 to-transparent' },
      { id: 'barcos', label: 'Barcos', emoji: '⛵', badgeClass: 'bg-cyan-500/15 text-cyan-300 border-cyan-500/30', borderClass: 'border-cyan-500/30', headerBg: 'from-cyan-500/15 to-transparent' },
      { id: 'vantagens', label: 'Vantagens no Jogo', emoji: '⭐', badgeClass: 'bg-amber-400/20 text-amber-300 border-amber-400/40', borderClass: 'border-amber-400/40', headerBg: 'from-amber-400/15 to-transparent' },
      { id: 'extras', label: 'Extras', emoji: '🎁', badgeClass: 'bg-purple-500/15 text-purple-300 border-purple-500/30', borderClass: 'border-purple-500/30', headerBg: 'from-purple-500/15 to-transparent' }
    ];

    const GAMES_DATA = [
      {
        id: 'lsw-tcs',
        title: 'LEGO Star Wars: The Complete Saga',
        year: 2007,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/32440/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/32440/header.jpg',
        howTo: 'Vá até a Cantina de Mos Eisley, entre no balcão/loja e selecione a opção "Enter Code" (Inserir Código). Personagens e naves desbloqueados por código ainda podem exigir compra com Studs em versões antigas ou ficam disponíveis na Cantina.',
        note: 'Inclui códigos alternativos oficiais para alguns personagens (ex.: Boba Fett, Darth Maul, Darth Sidious e Super Battle Droid). Desbloqueios secretos sem código: assista ao trailer de LEGO Indiana Jones na sala de Bônus para liberar Indiana Jones (50.000 Studs) e colete todos os 360 Minikits para liberar a nave Slave I.',
        items: [
          ['personagens', '4-LOM', 'DVY683', 'Desbloqueia o droide caçador de recompensas 4-LOM, capaz de usar terminais de caçadores e abrir portas de droides.'],
          ['personagens', 'Aayla Secura', 'ECU428', 'Desbloqueia a Mestra Jedi Aayla Secura com sabre de luz azul e habilidades da Força.'],
          ['personagens', 'Adi Mundi (Ki-Adi-Mundi)', 'MUN486', 'Desbloqueia o Mestre Jedi Ki-Adi-Mundi do Conselho Jedi.'],
          ['personagens', 'Admiral Ackbar', 'ACK646', 'Desbloqueia o Almirante Ackbar da Aliança Rebelde armado com blaster.'],
          ['personagens', 'Anakin Skywalker (Ghost)', 'HJI667', 'Desbloqueia a forma fantasma da Força de Anakin Skywalker, invulnerável a ataques comuns.'],
          ['personagens', 'Battle Droid', 'AUJ261', 'Desbloqueia o Droide de Batalha padrão da Federação de Comércio.'],
          ['personagens', 'Battle Droid (Commander)', 'KPF958', 'Desbloqueia o Droide de Batalha Comandante com marcações amarelas.'],
          ['personagens', 'Battle Droid (Geonosis)', 'NJK995', 'Desbloqueia o Droide de Batalha camuflado de Geonosis.'],
          ['personagens', 'Battle Droid (Security)', 'HWY633', 'Desbloqueia o Droide de Batalha de Segurança com marcações vermelhas.'],
          ['personagens', 'Beach Trooper', 'BHH538', 'Desbloqueia o Stormtrooper de praia (traje de banho) visto na Estrela da Morte.'],
          ['personagens', 'Ben Kenobi (Ghost)', 'BENGH8', 'Desbloqueia o fantasma da Força de Obi-Wan (Ben) Kenobi, invulnerável a inimigos.'],
          ['personagens', 'Bespin Guard', 'CDT859', 'Desbloqueia o guarda de segurança da Cidade das Nuvens em Bespin.'],
          ['personagens', 'Bib Fortuna', 'MMN372', 'Desbloqueia o mordomo Twi\'lek de Jabba the Hutt.'],
          ['personagens', 'Boba Fett', 'BOBA00', 'Desbloqueia o famoso caçador de recompensas Boba Fett com jetpack e detonadores termais. (Código alternativo: LA811Y)'],
          ['personagens', 'Boba Fett (Alt)', 'LA811Y', 'Código alternativo para desbloquear Boba Fett com jetpack e bombas termais.'],
          ['personagens', 'Boba Fett (Boy)', 'GGF539', 'Desbloqueia o jovem Boba Fett (Episódio II), pequeno o bastante para passar por dutos.'],
          ['personagens', 'Boss Nass', 'HHY697', 'Desbloqueia o líder dos Gungans de Naboo.'],
          ['personagens', 'Bossk', 'HYR849', 'Desbloqueia o caçador de recompensas trandoshano Bossk com detonadores termais.'],
          ['personagens', 'Captain Tarpals', 'QRN714', 'Desbloqueia o capitão Gungan armado com lança de energia.'],
          ['personagens', 'Clone', 'BDE289', 'Desbloqueia o Soldado Clone padrão da República com blaster e gancho.'],
          ['personagens', 'Clone (Episode 3)', 'VCT533', 'Desbloqueia o Soldado Clone da fase do Episódio III.'],
          ['personagens', 'Clone (Episode 3 Pilot)', 'XXD447', 'Desbloqueia o Piloto Clone do Episódio III.'],
          ['personagens', 'Clone (Episode 3 Swamp)', 'QYD793', 'Desbloqueia o Soldado Clone camuflado de pântano (Kashyyyk).'],
          ['personagens', 'Clone (Episode 3 Walker)', 'NBU753', 'Desbloqueia o operador de AT-RT/Walker Clone do Episódio III.'],
          ['personagens', 'Count Dooku', 'DDD748', 'Desbloqueia o Lorde Sith Conde Dookan com sabre curvo e Relâmpago da Força.'],
          ['personagens', 'Darth Maul', 'EUK421', 'Desbloqueia o Lorde Sith Darth Maul com sabre de luz duplo e Força Sombria. (Código alternativo: H35TUX)'],
          ['personagens', 'Darth Maul (Alt)', 'H35TUX', 'Código alternativo para desbloquear Darth Maul com sabre duplo.'],
          ['personagens', 'Darth Sidious', 'A32CAM', 'Desbloqueia o Imperador Darth Sidious com sabre e Relâmpago da Força.'],
          ['personagens', 'Death Star Trooper', 'NJK912', 'Desbloqueia o soldado da Estrela da Morte (acessa painéis imperiais).'],
          ['personagens', 'Dengar', 'GAR945', 'Desbloqueia o caçador de recompensas Dengar com detonadores termais.'],
          ['personagens', 'Dexter Jettster', 'JJU782', 'Desbloqueia o dono da lanchonete de Coruscant, Dexter Jettster.'],
          ['personagens', 'Disguised Clone', 'CCH677', 'Desbloqueia o Clone disfarçado de Jedi no Templo Jedi.'],
          ['personagens', 'Droideka', 'XCT333', 'Desbloqueia o Droide Destruidor com escudo de energia e disparo rápido.'],
          ['personagens', 'The Emperor', 'EMP666', 'Desbloqueia o Imperador Palpatine com poderes do Lado Sombrio.'],
          ['personagens', 'Ewok', 'EWK785', 'Desbloqueia o guerreiro Ewok de Endor, capaz de entrar em passagens pequenas.'],
          ['personagens', 'Gamorrean Guard', 'NNM784', 'Desbloqueia o guarda suíno do Palácio de Jabba armado com machado.'],
          ['personagens', 'General Grievous', 'PMN576', 'Desbloqueia o General Grievous com quatro sabres de luz e salto alto.'],
          ['personagens', 'Geonosian', 'HJY732', 'Desbloqueia o guerreiro alado de Geonosis capaz de planar.'],
          ['personagens', 'Grand Moff Tarkin', 'VYY985', 'Desbloqueia o comandante imperial Grand Moff Tarkin (acessa painéis imperiais).'],
          ['personagens', 'Greedo', 'ZZR636', 'Desbloqueia o caçador de recompensas Greedo com detonadores termais.'],
          ['personagens', 'Grievous\' Bodyguard', 'JHU423', 'Desbloqueia o MagnaGuard, guarda-costas de Grievous com bastão elétrico.'],
          ['personagens', 'Han Solo (Hood)', 'KLA621', 'Desbloqueia Han Solo com capuz de Hoth.'],
          ['personagens', 'IG-88', 'GIJ989', 'Desbloqueia o droide assassino IG-88 (abre painéis de droide e caçador de recompensas).'],
          ['personagens', 'Imperial Guard', 'GUA850', 'Desbloqueia a Guarda Real Imperial com manto vermelho e bastão de força.'],
          ['personagens', 'Imperial Officer', 'KLP412', 'Desbloqueia o Oficial Imperial (abre painéis do Império).'],
          ['personagens', 'Imperial Shuttle Pilot', 'BKJ857', 'Desbloqueia o piloto imperial de ônibus espacial.'],
          ['personagens', 'Imperial Spy', 'YZFR1K', 'Desbloqueia Garindan, o espião imperial de Mos Eisley.'],
          ['personagens', 'Jango Fett', 'KLJ897', 'Desbloqueia o caçador de recompensas Jango Fett com jetpack e pistolas duplas.'],
          ['personagens', 'Jawa', 'NVU859', 'Desbloqueia o Jawa de Tatooine (passa por dutos pequenos e usa arma de choque).'],
          ['personagens', 'Kit Fisto', 'TFI888', 'Desbloqueia o Mestre Jedi Kit Fisto com sabre de luz verde.'],
          ['personagens', 'Lama Su', 'KLG412', 'Desbloqueia o Primeiro-Ministro de Kamino, Lama Su.'],
          ['personagens', 'Lobot', 'BVH785', 'Desbloqueia Lobot, assistente cibernético de Lando em Bespin.'],
          ['personagens', 'Luke Skywalker (Hoth)', 'TTY463', 'Desbloqueia Luke Skywalker com roupa de frio do planeta Hoth.'],
          ['personagens', 'Luminara', 'LUM521', 'Desbloqueia a Mestra Jedi Luminara Unduli com poderes da Força.'],
          ['personagens', 'Mace Windu (Episode 3)', 'JKD867', 'Desbloqueia o Mestre Jedi Mace Windu com seu icônico sabre roxo.'],
          ['personagens', 'Padme', 'VBJ322', 'Desbloqueia Padmé Amidala armada com blaster e gancho.'],
          ['personagens', 'Palace Guard', 'PPP555', 'Desbloqueia o Guarda do Palácio Real de Naboo.'],
          ['personagens', 'Pit Droid', 'RTD428', 'Desbloqueia o pequeno Pit Droid das corridas de Pod.'],
          ['personagens', 'Plo Koon', 'PLK689', 'Desbloqueia o Mestre Jedi Plo Koon.'],
          ['personagens', 'Princess Leia (Prisoner)', 'QQY843', 'Desbloqueia Princesa Leia em traje de escrava no Palácio de Jabba.'],
          ['personagens', 'R2-Q5 Droid', 'EVILR2', 'Desbloqueia o droide astromecânico imperial R2-Q5 (voa e abre painéis astromecânicos).'],
          ['personagens', 'Rebel Pilot', 'BKL123', 'Desbloqueia o Piloto Rebelde de X-Wing.'],
          ['personagens', 'Rebel Trooper', 'DHV940', 'Desbloqueia o soldado da Aliança Rebelde.'],
          ['personagens', 'Rebel Trooper (Hoth)', 'GHR673', 'Desbloqueia o soldado rebelde equipado para o frio de Hoth.'],
          ['personagens', 'Royal Guard', 'YUF634', 'Desbloqueia o Guarda Real de Naboo.'],
          ['personagens', 'Sandtrooper', 'CBR954', 'Desbloqueia o Stormtrooper do deserto de Tatooine.'],
          ['personagens', 'Shaak Ti', 'KIT766', 'Desbloqueia a Mestra Jedi Shaak Ti.'],
          ['personagens', 'Skiff Guard', 'BYU785', 'Desbloqueia o guarda da barcaça de Jabba.'],
          ['personagens', 'Snowtrooper', 'HVT573', 'Desbloqueia o soldado imperial de neve da batalha de Hoth.'],
          ['personagens', 'Stormtrooper', 'NBN431', 'Desbloqueia o Stormtrooper clássico do Império (abre painéis imperiais).'],
          ['personagens', 'Super Battle Droid', 'HDD733', 'Desbloqueia o Super Droide de Batalha com canhão de pulso rápido. (Código alternativo: XZNR21)'],
          ['personagens', 'Super Battle Droid (Alt)', 'XZNR21', 'Código alternativo para desbloqueia o Super Droide de Batalha.'],
          ['personagens', 'Taun We', 'PRX482', 'Desbloqueia Taun We, a kaminoana das instalações de clonagem.'],
          ['personagens', 'TIE Fighter Pilot', 'BBR334', 'Desbloqueia o piloto de caça TIE imperial.'],
          ['personagens', 'Tusken Raider', 'YYR778', 'Desbloqueia o Povo da Areia de Tatooine armado com rifle/bastão Gaderffii.'],
          ['personagens', 'Ugnaught', 'CGF754', 'Desbloqueia o operário Ugnaught de Bespin (passa por dutos pequenos).'],
          ['personagens', 'Watto', 'PLL967', 'Desbloqueia o mercador voador Watto de Tatooine.'],
          ['personagens', 'Wookiee', 'BWK887', 'Desbloqueia um guerreiro Wookiee de Kashyyyk com balestra e força extra.'],
          ['personagens', 'Yoda (Ghost)', 'VVV429', 'Desbloqueia o fantasma da Força do Mestre Yoda, imune a ataques.'],
          ['personagens', 'Zam Wesell', '584HJF', 'Desbloqueia a caçadora de recompensas metamorfa Zam Wesell.'],
          ['voadores', 'Clone Arcfighter', 'NNB674', 'Desbloqueia o caça estelar ARC-170 dos Clones para fases de voo.'],
          ['voadores', 'Droid Tri-Fighter', 'AAB123', 'Desbloqueia o caça Tri-Droide Separatista.'],
          ['voadores', 'Imperial Shuttle', 'HUT845', 'Desbloqueia a nave de transporte Imperial Shuttle (classe Lambda).'],
          ['veiculos', 'Sebulba\'s Pod', 'THY432', 'Desbloqueia o Podracer laranja de Sebulba para fases de corrida.'],
          ['voadores', 'TIE Bomber', 'HJH848', 'Desbloqueia o bombardeiro TIE Imperial com torpedos.'],
          ['voadores', 'TIE Fighter', 'DBH897', 'Desbloqueia o caça TIE Fighter clássico do Império.'],
          ['voadores', 'TIE Fighter (Darth Vader)', 'BVNJ84', 'Desbloqueia o caça TIE Advanced x1 exclusivo de Darth Vader.'],
          ['voadores', 'TIE Interceptor', 'INT729', 'Desbloqueia o veloz interceptador TIE Imperial.'],
          ['voadores', 'Vulture Droid', 'BDC866', 'Desbloqueia o caça Droide Abutre dos Separatistas.'],
          ['voadores', 'Zam\'s Speeder', 'UUU875', 'Desbloqueia o Airspeeder de perseguição de Zam Wesell em Coruscant.'],
          ['vantagens', 'Invincibility', 'HS9K44', 'Torna seus personagens totalmente invencíveis contra dano e inimigos.'],
          ['vantagens', 'Score x2', 'HBF899', 'Multiplica por 2 todos os Studs coletados (acumula com outros multiplicadores).'],
          ['vantagens', 'Score x4', 'DQY857', 'Multiplica por 4 todos os Studs coletados nas fases.'],
          ['vantagens', 'Score x6', 'NMP499', 'Multiplica por 6 todos os Studs coletados nas fases.'],
          ['vantagens', 'Score x8', 'XXY99G', 'Multiplica por 8 todos os Studs coletados nas fases.'],
          ['vantagens', 'Score x10', 'VXZ123', 'Multiplica por 10 todos os Studs coletados nas fases.'],
          ['vantagens', 'Stud Magnet', 'VXZ193', 'Atrai automaticamente Studs próximos para o seu personagem.'],
          ['vantagens', 'Character Studs', 'DHY782', 'Faz inimigos e personagens derrotados soltarem Studs extras.'],
          ['vantagens', 'Regenerate Hearts', '528HBB', 'Regenera os corações de vida automaticamente ao longo do tempo.'],
          ['vantagens', 'Minikit Detector', 'FBM152', 'Mostra setas indicadoras na tela apontando para Minikits escondidos.'],
          ['vantagens', 'Power Brick Detector', 'FBM834', 'Mostra setas na tela indicando a localização dos Tijolos Vermelhos (Power Bricks).'],
          ['vantagens', 'Fast Build', 'KJU233', 'Aumenta muito a velocidade de montagem de objetos LEGO.'],
          ['vantagens', 'Fast Force', 'BYY492', 'Acelera o uso da Força para mover e construir peças.'],
          ['vantagens', 'Force Pull', 'PUL966', 'Permite puxar inimigos e objetos à distância com a Força.'],
          ['vantagens', 'Force Grapple Leap', 'CLZ738', 'Adiciona um salto impulsionado extra ao usar o gancho.'],
          ['vantagens', 'Dark Side', 'DRK328', 'Permite que qualquer usuário da Força utilize poderes do Lado Sombrio.'],
          ['vantagens', 'Deflect Bolts', 'BNL435', 'Reflete automaticamente disparos de blaster com o sabre de luz.'],
          ['vantagens', 'Perfect Deflect', 'PER894', 'Reflete disparos de volta diretamente nos inimigos com precisão.'],
          ['vantagens', 'Super Lightsabers', 'GHL978', 'Aumenta o dano dos sabres de luz, derrotando inimigos mais rápido.'],
          ['vantagens', 'Super Blasters', 'HHD647', 'Aumenta o poder de fogo e dano de todas as armas blaster.'],
          ['vantagens', 'Exploding Blaster Bolts', 'EXP912', 'Faz os tiros de blaster explodirem ao atingir o alvo, destruindo peças prateadas.'],
          ['vantagens', 'Disarm Troopers', 'HJU848', 'Desarma soldados inimigos automaticamente durante o combate.'],
          ['vantagens', 'Infinite Torpedoes', 'NUJ866', 'Concede torpedos ilimitados para naves e veículos sem precisar recarregar.'],
          ['vantagens', 'Bounty Hunter Rockets', 'BKJ462', 'Dá foguetes aos caçadores de recompensas para ataques explosivos.'],
          ['vantagens', 'Super Thermal Detonator', 'THE931', 'Aumenta o raio e o poder explosivo dos detonadores termais.'],
          ['vantagens', 'Super Astromech', 'R2D222', 'Melhora o ataque de choque dos droides astromecânicos.'],
          ['vantagens', 'Super Gonk', 'SPRGNK', 'Torna o Gonk Droid extremamente rápido e poderoso.'],
          ['vantagens', 'Super Jedi Slam', 'SLM768', 'Aumenta a área de impacto do golpe no chão dos Jedi.'],
          ['vantagens', 'Super Ewok Catapult', 'ERF893', 'Melhora o poder de ataque da catapulta dos Ewoks.'],
          ['vantagens', 'Super Zapper', 'DFY111', 'Aumenta o alcance e dano do choque dos droides/Jawas.'],
          ['vantagens', 'Tractor Beam', '53NKH3', 'Permite atrair naves inimigas e obstáculos com feixe trator.'],
          ['vantagens', 'Vehicle Smart Bomb', 'SMA293', 'Libera uma bomba inteligente que destrói todos os inimigos próximos no ar.'],
          ['extras', 'Disguise', 'BRJ437', 'Coloca óculos e bigodes engraçados de disfarce em todos os personagens.'],
          ['extras', 'Poo Money', 'PMN904', 'Faz animais e montarias soltarem Studs no lugar de fezes.'],
          ['extras', 'Self Destruct', 'DRX444', 'Adiciona um botão para autodestruir seu próprio personagem em peças LEGO.'],
          ['extras', 'Super Slap', '294NMB', 'Transforma o ataque corpo a corpo em um tapa super forte e cômico.'],
          ['extras', 'Walkie Talkie Disable', 'JKJ589', 'Substitui os blasters dos soldados por walkie-talkies inofensivos.']
        ]
      },
      {
        id: 'lego-indy-1',
        title: 'LEGO Indiana Jones: The Original Adventures',
        year: 2008,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/32330/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/32330/header.jpg',
        howTo: 'No hub do Barnett College, entre na Sala de Aula (Classroom) e interaja com o quadro-negro (Chalkboard) para digitar os códigos. Depois, vá até a Biblioteca do Barnett College para comprar os personagens com Studs.',
        note: 'Este jogo não possui códigos de veículos para digitar no quadro-negro.',
        items: [
          ['personagens', 'Bandit', '12N68W', 'Desbloqueia o Bandido padrão na loja da Biblioteca.'],
          ['personagens', 'Bandit Swordsman', '1MK4RT', 'Desbloqueia o Bandido Espadachim armado com cimitarra.'],
          ['personagens', 'Barranca', '04EM94', 'Desbloqueia Barranca, guia traidor de Os Caçadores da Arca Perdida.'],
          ['personagens', 'Bazooka Trooper (Crusade)', 'MK83R7', 'Desbloqueia o Soldado com Bazuca (A Última Cruzada), capaz de destruir peças prateadas.'],
          ['personagens', 'Bazooka Trooper (Raiders)', 'S93Y5R', 'Desbloqueia o Soldado com Bazuca (Os Caçadores da Arca Perdida).'],
          ['personagens', 'Belloq', 'CHN3YU', 'Desbloqueia René Belloq, o arqueólogo rival de Indiana Jones.'],
          ['personagens', 'Belloq (Jungle)', 'TDR197', 'Desbloqueia Belloq com roupa de expedição na selva.'],
          ['personagens', 'Belloq (Robes)', 'VEO29L', 'Desbloqueia Belloq em vestes cerimoniais da abertura da Arca.'],
          ['personagens', 'British Commander', 'B73EUA', 'Desbloqueia o Comandante Britânico de O Templo da Perdição.'],
          ['personagens', 'British Officer', 'VJ5TI9', 'Desbloqueia o Oficial Britânico armado com pistola.'],
          ['personagens', 'British Soldier', 'DJ5I2W', 'Desbloqueia o Soldado Britânico.'],
          ['personagens', 'Captain Katanga', 'VJ3TT3', 'Desbloqueia o Capitão Katanga, comandante do navio Bantu Wind.'],
          ['personagens', 'Chattar Lal', 'ENW936', 'Desbloqueia o Primeiro-Ministro de Pankot, Chattar Lal.'],
          ['personagens', 'Chattar Lal (Thuggee)', 'CNH4RY', 'Desbloqueia Chattar Lal em vestes do culto Thuggee.'],
          ['personagens', 'Chen', '3NK48T', 'Desbloqueia Chen, aliado de Lao Che em Xangai.'],
          ['personagens', 'Colonel Dietrich', '2K9RKS', 'Desbloqueia o Coronel Dietrich (acessa postos de guarda inimigos).'],
          ['personagens', 'Colonel Vogel', '8EAL4H', 'Desbloqueia o Coronel Vogel de A Última Cruzada.'],
          ['personagens', 'Dancing Girl', 'C7EJ21', 'Desbloqueia a dançarina do Clube Obi-Wan em Xangai.'],
          ['personagens', 'Donovan', '3NFTU8', 'Desbloqueia Walter Donovan, vilão de A Última Cruzada.'],
          ['personagens', 'Elsa (Desert)', 'JSNRT9', 'Desbloqueia Elsa Schneider em traje do deserto.'],
          ['personagens', 'Elsa (Officer)', 'VMJ5US', 'Desbloqueia Elsa Schneider em uniforme militar.'],
          ['personagens', 'Enemy Boxer', '8246RB', 'Desbloqueia o boxeador inimigo fortão da pista de pouso.'],
          ['personagens', 'Enemy Butler', 'VJ48W3', 'Desbloqueia o mordomo inimigo do Castelo Brunwald.'],
          ['personagens', 'Enemy Guard', 'VJ7R51', 'Desbloqueia o guarda inimigo padrão (abre portões de acesso militar).'],
          ['personagens', 'Enemy Guard (Mountains)', 'YR47WM', 'Desbloqueia o guarda inimigo das montanhas do Nepal.'],
          ['personagens', 'Enemy Officer', '572E61', 'Desbloqueia o oficial inimigo com acesso a postos de comando.'],
          ['personagens', 'Enemy Officer (Desert)', '2MK45O', 'Desbloqueia o oficial inimigo do deserto.'],
          ['personagens', 'Enemy Pilot', 'B84ELP', 'Desbloqueia o piloto inimigo de avião.'],
          ['personagens', 'Enemy Radio Operator', '1MF94R', 'Desbloqueia o operador de rádio inimigo.'],
          ['personagens', 'Enemy Soldier (Desert)', '4NSU7Q', 'Desbloqueia o soldado inimigo do deserto.'],
          ['personagens', 'Fedora', 'V75YSP', 'Desbloqueia Fedora, o caçador de tesouros que inspirou o chapéu de Indy.'],
          ['personagens', 'First Mate', '0GIN24', 'Desbloqueia o Primeiro Imediato do navio de Katanga.'],
          ['personagens', 'Grail Knight', 'NE6THI', 'Desbloqueia o Cavaleiro do Santo Graal armado com espada.'],
          ['personagens', 'Hovitos Tribesman', 'H0V1SS', 'Desbloqueia o guerreiro da tribo Hovitos do templo peruano.'],
          ['personagens', 'Indiana Jones (Desert Disguise)', '4J8S4M', 'Desbloqueia Indiana Jones disfarçado com turbante do deserto.'],
          ['personagens', 'Indiana Jones (Officer)', 'VJ85OS', 'Desbloqueia Indiana Jones em uniforme de oficial.'],
          ['personagens', 'Jungle Guide', '24PF34', 'Desbloqueia o guia da selva peruana.'],
          ['personagens', 'Kao Kan', 'WMO46L', 'Desbloqueia Kao Kan, capanga de Lao Che.'],
          ['personagens', 'Kazim', 'NRH23J', 'Desbloqueia Kazim, líder da Irmandade da Espada Cruciforme.'],
          ['personagens', 'Kazim (Desert)', '3M29TJ', 'Desbloqueia Kazim em traje do deserto.'],
          ['personagens', 'Lao Che', '2NK479', 'Desbloqueia o chefe do crime de Xangai, Lao Che.'],
          ['personagens', 'Maharajah', 'NFK5N2', 'Desbloqueia o jovem Marajá de Pankot (pequeno para passagens estreitas).'],
          ['personagens', 'Major Toht', '13NS01', 'Desbloqueia o Major Toht de Os Caçadores da Arca Perdida.'],
          ['personagens', 'Masked Bandit', 'N48SF0', 'Desbloqueia o bandido mascarado do Cairo.'],
          ['personagens', 'Mola Ram', 'FJUR31', 'Desbloqueia Mola Ram, sacerdote chefe dos Thuggee (acessa estátuas de Kali).'],
          ['personagens', 'Monkey Man', '3RF6YJ', 'Desbloqueia o Homem dos Macacos do Cairo.'],
          ['personagens', 'Pankot Assassin', '2NKT72', 'Desbloqueia o assassino do Palácio de Pankot.'],
          ['personagens', 'Pankot Guard', 'VN28RH', 'Desbloqueia o guarda do Palácio de Pankot.'],
          ['personagens', 'Sherpa Brawler', 'VJ37WJ', 'Desbloqueia o lutador Sherpa do bar da Marion no Nepal.'],
          ['personagens', 'Sherpa Gunner', 'ND762W', 'Desbloqueia o atirador Sherpa do Nepal.'],
          ['personagens', 'Slave Child', '0E3ENW', 'Desbloqueia a criança escrava das minas (passa por dutos pequenos).'],
          ['personagens', 'Thuggee', 'VM683E', 'Desbloqueia o seguidor do culto Thuggee (interage com estátuas de Kali).'],
          ['personagens', 'Thuggee Acolyte', 'T2R3F9', 'Desbloqueia o acólito Thuggee.'],
          ['personagens', 'Thuggee Slave Driver', 'VBS7GW', 'Desbloqueia o feitor Thuggee armado com chicote.'],
          ['personagens', 'Village Dignitary', 'KD48TN', 'Desbloqueia o dignitário da aldeia indiana.'],
          ['personagens', 'Village Elder', '4682E1', 'Desbloqueia o ancião da aldeia indiana.'],
          ['personagens', 'Willie (Dinner Suit)', 'VK93R7', 'Desbloqueia Willie Scott em vestido de jantar de Pankot (grito super agudo).'],
          ['personagens', 'Willie (Pajamas)', 'MEN4IP', 'Desbloqueia Willie Scott de pijama.'],
          ['personagens', 'Wu Han', '3NSLT8', 'Desbloqueia Wu Han, amigo leal de Indy em Xangai.'],
          ['vantagens', 'Invincibility', 'B83EA1', 'Torna seus personagens invencíveis contra qualquer dano ou inimigo.'],
          ['vantagens', 'Treasure x2', 'VM4TS9', 'Multiplica por 2 todos os Studs/tesouros coletados.'],
          ['vantagens', 'Treasure x4', 'VLWEN3', 'Multiplica por 4 todos os Studs/tesouros coletados.'],
          ['vantagens', 'Treasure x6', 'V84RYS', 'Multiplica por 6 todos os Studs/tesouros coletados.'],
          ['vantagens', 'Treasure x8', 'A72E1M', 'Multiplica por 8 todos os Studs/tesouros coletados.'],
          ['vantagens', 'Treasure x10', 'VI3PS8', 'Multiplica por 10 todos os Studs/tesouros coletados.'],
          ['vantagens', 'Treasure Magnet', 'H86LA2', 'Atrai automaticamente Studs próximos para o seu personagem.'],
          ['vantagens', 'Character Treasure', 'VIES2R', 'Faz inimigos derrotados deixarem cair Studs extras.'],
          ['vantagens', 'Regenerate Hearts', 'MDLP69', 'Regenera os corações de vida automaticamente com o tempo.'],
          ['vantagens', 'Artifact Detector', 'VIKED7', 'Mostra setas na tela indicando onde estão os Artefatos escondidos.'],
          ['vantagens', 'Parcel Detector', 'VUT673', 'Mostra setas indicando onde estão os Pacotes Vermelhos (Extras) nas fases.'],
          ['vantagens', 'Fast Build', 'V83SLO', 'Acelera muito a construção de objetos LEGO.'],
          ['vantagens', 'Fast Dig', '378RS6', 'Acelera a escavação de tesouros enterrados com a pá.'],
          ['vantagens', 'Fast Fix', 'FJ59WS', 'Acelera o conserto de mecanismos com a chave inglesa.'],
          ['vantagens', 'Disarm Enemies', 'VKRNS9', 'Faz inimigos perderem as armas ao entrar em combate.'],
          ['vantagens', 'Secret Characters', '3X44AA', 'Libera personagens secretos extras do universo Star Wars/escondidos para compra.'],
          ['extras', 'Beep Beep', 'VNF59Q', 'Adiciona buzinas engraçadas aos veículos do jogo.'],
          ['extras', 'Disguises', '4ID1N6', 'Coloca disfarces cômicos (óculos e bigode) nos personagens.'],
          ['extras', 'Fertilizer', 'B1GW1F', 'Faz os animais deixarem adubo pelo caminho.'],
          ['extras', 'Ice Rink', '33GM7J', 'Deixa o chão escorregadio como uma pista de gelo.'],
          ['extras', 'Poo Treasure', 'WWQ1SA', 'Faz os animais soltarem Studs ao defecar.'],
          ['extras', 'Silhouettes', '3HE85H', 'Transforma os personagens em silhuetas negras.'],
          ['extras', 'Super Scream', 'VN3R7S', 'Deixa o grito da Willie ainda mais potente para quebrar vidros à distância.'],
          ['extras', 'Super Slap', '0P1TA5', 'Substitui o soco normal por um tapa super forte e engraçado.']
        ]
      },
      {
        id: 'lego-batman-1',
        title: 'LEGO Batman: The Videogame',
        year: 2008,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/21000/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/21000/header.jpg',
        howTo: 'Na Batcaverna (Batcave), vá até a sala de troféus/computador no canto superior direito e interaja com o painel "Enter Code" (Inserir Código) para digitar os códigos.',
        note: 'Possui uma grande lista de melhorias de trajes do Batman e Robin, além de veículos de heróis e vilões.',
        items: [
          ['personagens', 'Alfred', 'ZAQ637', 'Desbloqueia Alfred Pennyworth, o mordomo fiel da Mansão Wayne.'],
          ['personagens', 'Batgirl', 'JKR331', 'Desbloqueia a Batgirl com batarangues e trajes de combate.'],
          ['personagens', 'Bruce Wayne', 'BDJ327', 'Desbloqueia Bruce Wayne em traje social.'],
          ['personagens', 'Catwoman (Classic)', 'M1AAWW', 'Desbloqueia a Mulher-Gato com visual clássico e chicote.'],
          ['personagens', 'Clown Goon', 'HJK327', 'Desbloqueia o capanga palhaço da gangue do Coringa.'],
          ['personagens', 'Commissioner Gordon', 'DDP967', 'Desbloqueia o Comissário James Gordon da polícia de Gotham.'],
          ['personagens', 'Fishmonger', 'HGY748', 'Desbloqueia o peixeiro das docas de Gotham.'],
          ['personagens', 'Freeze Girl', 'XVK541', 'Desbloqueia a capanga de gelo do Sr. Frio.'],
          ['personagens', 'Joker Goon', 'UTF782', 'Desbloqueia o capanga padrão do Coringa.'],
          ['personagens', 'Joker Henchman', 'YUN924', 'Desbloqueia o capanga armado do Coringa.'],
          ['personagens', 'Mad Hatter', 'JCA283', 'Desbloqueia o Chapeleiro Maluco, capaz de controlar mentes e dar saltos duplos.'],
          ['personagens', 'Man-Bat', 'NYU942', 'Desbloqueia o Morcego-Humano capaz de voar/planar e usar som sônico.'],
          ['personagens', 'Military Policeman', 'MKL382', 'Desbloqueia o policial militar de Gotham.'],
          ['personagens', 'Nightwing', 'MVY759', 'Desbloqueia o Asa Noturna com bastões de combate e acrobacias.'],
          ['personagens', 'Penguin Goon', 'NKA238', 'Desbloqueia o capanga do Pinguim.'],
          ['personagens', 'Penguin Henchman', 'BJH782', 'Desbloqueia o capanga armado do Pinguim.'],
          ['personagens', 'Poison Ivy Goon', 'GTB899', 'Desbloqueia o capanga da Hera Venenosa (imune a toxinas).'],
          ['personagens', 'Police Marksman', 'HKG984', 'Desbloqueia o atirador de elite da polícia de Gotham.'],
          ['personagens', 'Police Officer', 'JRY983', 'Desbloqueia o policial comum de Gotham.'],
          ['personagens', 'Riddler Goon', 'CRY928', 'Desbloqueia o capanga do Charada.'],
          ['personagens', 'Riddler Henchman', 'XEU824', 'Desbloqueia o capanga armado do Charada.'],
          ['personagens', 'S.W.A.T.', 'HTF114', 'Desbloqueia o agente da equipe tática S.W.A.T.'],
          ['personagens', 'Sailor', 'NAV592', 'Desbloqueia o marinheiro do porto de Gotham.'],
          ['personagens', 'Scientist', 'JFL786', 'Desbloqueia o cientista de Gotham.'],
          ['personagens', 'Security Guard', 'PLB946', 'Desbloqueia o guarda de segurança.'],
          ['personagens', 'The Joker (Tropical)', 'CCB199', 'Desbloqueia o Coringa com camisa tropical havaiana.'],
          ['personagens', 'Yeti', 'NJL412', 'Desbloqueia o Yeti gigante e super forte.'],
          ['personagens', 'Zoo Sweeper', 'DWR243', 'Desbloqueia o zelador do Zoológico de Gotham.'],
          ['veiculos', 'Bat-Tank', 'KNTT4B', 'Desbloqueia o poderoso Bat-Tanque blindado.'],
          ['voadores', 'Bruce Wayne\'s Private Jet', 'LEA664', 'Desbloqueia o jato particular de Bruce Wayne.'],
          ['veiculos', 'Catwoman\'s Motorcycle', 'HPL826', 'Desbloqueia a motocicleta ágil da Mulher-Gato.'],
          ['veiculos', 'Garbage Truck', 'DUS483', 'Desbloqueia o caminhão de lixo de Gotham.'],
          ['voadores', 'Goon Helicopter', 'GCH328', 'Desbloqueia o helicóptero dos capangas.'],
          ['voadores', 'Harbor Helicopter', 'CHP735', 'Desbloqueia o helicóptero do porto de Gotham.'],
          ['veiculos', 'Harley Quinn\'s Hammer Truck', 'RDT637', 'Desbloqueia o caminhão com martelo gigante da Arlequina.'],
          ['voadores', 'Mad Hatter\'s Glider', 'HS000W', 'Desbloqueia o planador do Chapeleiro Maluco.'],
          ['barcos', 'Mad Hatter\'s Steamboat', 'M4DM4N', 'Desbloqueia o barco a vapor do Chapeleiro Maluco.'],
          ['barcos', 'Mr. Freeze\'s Iceberg', 'ICYICE', 'Desbloqueia o barco iceberg do Sr. Frio.'],
          ['veiculos', 'Mr. Freeze\'s Kart', 'BCT229', 'Desbloqueia o kart de gelo do Sr. Frio.'],
          ['barcos', 'Penguin Goon Submarine', 'BTN248', 'Desbloqueia o submarino dos capangas do Pinguim.'],
          ['veiculos', 'Police Bike', 'LJP234', 'Desbloqueia a moto da polícia de Gotham.'],
          ['barcos', 'Police Boat', 'PLC999', 'Desbloqueia a lancha da polícia de Gotham.'],
          ['voadores', 'Police Helicopter', 'CWR732', 'Desbloqueia o helicóptero da polícia de Gotham.'],
          ['veiculos', 'Police Van', 'MAC788', 'Desbloqueia o camburão da polícia de Gotham.'],
          ['barcos', 'Police Watercraft', 'VJD328', 'Desbloqueia o jet-ski da polícia de Gotham.'],
          ['voadores', 'Riddler\'s Jet', 'HAHAHA', 'Desbloqueia o jato do Charada.'],
          ['barcos', 'Robin\'s Submarine', 'TTF453', 'Desbloqueia o submarino do Robin.'],
          ['veiculos', 'The Joker\'s Van', 'JUK657', 'Desbloqueia a van temática do Coringa.'],
          ['veiculos', 'Two-Face\'s Armored Truck', 'EFE933', 'Desbloqueia o caminhão blindado do Duas-Caras.'],
          ['vantagens', 'Score x2', 'N4NR3E', 'Multiplica por 2 todos os Studs coletados.'],
          ['vantagens', 'Score x4', 'CX9MAT', 'Multiplica por 4 todos os Studs coletados.'],
          ['vantagens', 'Score x6', 'MLVNF2', 'Multiplica por 6 todos os Studs coletados.'],
          ['vantagens', 'Score x8', 'WCCDB9', 'Multiplica por 8 todos os Studs coletados.'],
          ['vantagens', 'Score x10', '18HW07', 'Multiplica por 10 todos os Studs coletados.'],
          ['vantagens', 'Always Score Multiply', '9LRGNB', 'Mantém o multiplicador de pontuação sempre ativo sem perder combo.'],
          ['vantagens', 'Invincibility', 'WYD5CP', 'Torna os personagens imunes a dano de inimigos e armadilhas.'],
          ['vantagens', 'Extra Hearts', 'ML3KHP', 'Adiciona corações extras à barra de vida.'],
          ['vantagens', 'Regenerate Hearts', 'HJH7HJ', 'Regenera os corações perdidos automaticamente.'],
          ['vantagens', 'Immune to Freeze', 'JXUDY6', 'Impede que seu personagem seja congelado pelo Sr. Frio e armadilhas de gelo.'],
          ['vantagens', 'Stud Magnet', 'LK2DY4', 'Atrai automaticamente Studs próximos até o personagem.'],
          ['vantagens', 'Character Studs', 'DY13BD', 'Faz inimigos derrotados soltarem Studs extras.'],
          ['vantagens', 'Fast Build', 'GHJ2DY', 'Acelera muito a montagem de peças LEGO.'],
          ['vantagens', 'Minikit Detector', 'ZXGH9J', 'Mostra indicadores na tela apontando para Minikits escondidos.'],
          ['vantagens', 'Power Brick Detector', 'MMN786', 'Mostra indicadores apontando para os Tijolos Vermelhos nas fases.'],
          ['vantagens', 'Extra Toggle', 'EWAW7W', 'Adiciona personagens extras disponíveis para alternar no Modo Jogo Livre.'],
          ['vantagens', 'Area Effect (Sonic Suit)', 'TL3EKT', 'Melhoria de traje: amplia a área da onda sônica do Traje Sônico.'],
          ['vantagens', 'Armour Plating (Demolition Suit)', 'N8JZEK', 'Melhoria de traje: adiciona blindagem protetora ao Traje de Demolição.'],
          ['vantagens', 'Bats (Sonic Suit)', 'XFP4E2', 'Melhoria de traje: invoca morcegos para atacar inimigos com o Traje Sônico.'],
          ['vantagens', 'Decoy (Technology Suit)', 'TQ09K3', 'Melhoria de traje: cria um chamariz holográfico com o Traje Tecnológico.'],
          ['vantagens', 'Fast Batarangs (All Suits)', 'JRBDCB', 'Melhoria de traje: aumenta a velocidade de arremesso dos batarangues.'],
          ['vantagens', 'Fast Grapple (All Suits)', 'RM4PR8', 'Melhoria de traje: acelera o uso do arpéu (gancho) em todos os trajes.'],
          ['vantagens', 'Fast Walk (Magnet Suit)', 'ZOLM6N', 'Melhoria de traje: aumenta a velocidade de caminhada com o Traje Magnético.'],
          ['vantagens', 'Faster Pieces (Attract Suit)', 'EVG26J', 'Melhoria de traje: coleta peças LEGO muito mais rápido com o Traje de Atração.'],
          ['vantagens', 'Flaming Batarang (Heat Protection Suit)', 'D8NYWH', 'Melhoria de traje: transforma batarangues em projéteis flamejantes.'],
          ['vantagens', 'Freeze Batarang (Water Suit)', 'XPN4NG', 'Melhoria de traje: permite congelar inimigos com o batarangue no Traje Aquático.'],
          ['vantagens', 'More Batarang Targets (All Suits)', 'XWP645', 'Melhoria de traje: permite travar mira em mais alvos simultaneamente.'],
          ['vantagens', 'More Detonators (Demolition Suit)', 'TNTN6B', 'Melhoria de traje: aumenta o limite de bombas plantadas ao mesmo tempo.'],
          ['vantagens', 'Piece Detector (Attract Suit)', 'KHJ544', 'Melhoria de traje: ajuda a localizar peças para o Traje de Atração.'],
          ['vantagens', 'Slam (Glide Suit)', 'BBD7BY', 'Melhoria de traje: adiciona ataque de impacto ao aterrissar com o Traje Planador.'],
          ['vantagens', 'Sonic Pain (Sonic Suit)', 'THTL4X', 'Melhoria de traje: aumenta o dano causado pela pistola sônica.'],
          ['extras', 'Beep Beep', 'RAFTU8', 'Adiciona efeitos de buzina divertidos aos veículos.'],
          ['extras', 'Disguise', 'GEC3MD', 'Coloca óculos e bigodes de disfarce nos personagens.'],
          ['extras', 'Ice Rink', 'KLKL4G', 'Deixa o chão escorregadio como uma pista de gelo.'],
          ['extras', 'Silhouettes', 'YK4TPH', 'Transforma os personagens em silhuetas pretas.']
        ]
      },
      {
        id: 'lego-rock-band',
        title: 'LEGO Rock Band',
        year: 2009,
        cover: 'https://upload.wikimedia.org/wikipedia/en/0/0a/Lego_Rock_Band.jpg?utm_source=en.wikipedia.org&utm_campaign=index&utm_content=original',
        coverFallback: '',
        howTo: 'Atenção: LEGO Rock Band (Harmonix / TT Games) NÃO possui menu de "Inserir Código" (cheat codes de 6 dígitos) no PlayStation 3.',
        note: 'Diferente dos jogos de aventura da TT Games, todos os itens, veículos de turnê, músicos convidados e músicas são desbloqueados progredindo no modo World Tour (Turnê Mundial) ganhando estrelas e Studs. Abaixo listamos os principais desbloqueáveis do World Tour para você não ficar sem referência!',
        items: [
          ['personagens', 'Queen (Freddie Mercury e banda)', 'WORLD TOUR', 'Convidado especial: toque "We Are The Champions" no Space Rock Festival para liberar a banda.'],
          ['personagens', 'David Bowie', 'WORLD TOUR', 'Convidado especial: toque "Let\'s Dance" no LEGO City Speedway para liberar David Bowie.'],
          ['personagens', 'Iggy Pop', 'WORLD TOUR', 'Convidado especial: toque "The Passenger" no Rooftop para liberar Iggy Pop.'],
          ['personagens', 'Blur', 'WORLD TOUR', 'Convidado especial: toque "Song 2" no Stud Farm para liberar a banda Blur.'],
          ['veiculos', 'Speedboat / Helicopter / Hovercraft / Submarine / Private Jet / Teleporter', 'WORLD TOUR', 'Desbloqueados progressivamente comprando veículos com Studs e acumulando estrelas (15 a 30 estrelas) nos shows da Turnê Mundial.'],
          ['extras', 'Modo Turnê (Sem Códigos Digitáveis)', 'SEM CÓDIGO', 'Este título não tem códigos secretos de 6 dígitos no PS3; use os desafios de Rock Power e troféus para completar 100%.']
        ]
      },
      {
        id: 'lego-indy-2',
        title: 'LEGO Indiana Jones 2: The Adventure Continues',
        year: 2009,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/32450/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/32450/header.jpg',
        howTo: 'Durante o jogo, aperte Start, selecione "Extras" e depois "Enter Secret Code" (Inserir Código Secreto).',
        note: 'Diferente do primeiro jogo, aqui os personagens e veículos desbloqueados por código ficam liberados diretamente.',
        items: [
          ['personagens', 'Boxer', '7EQF47', 'Desbloqueia o Boxeador inimigo forte de Os Caçadores da Arca Perdida.'],
          ['personagens', 'Dovchenko', 'WL4T6N', 'Desbloqueia o Coronel Antonin Dovchenko, vilão de O Reino da Caveira de Cristal.'],
          ['personagens', 'Indiana Jones', 'DZFY9S', 'Desbloqueia a versão clássica colecionável de Indiana Jones.'],
          ['personagens', 'Indiana Jones: 1', 'PGWSEA', 'Desbloqueia Indiana Jones (versão 1).'],
          ['personagens', 'Indiana Jones: 2', 'FGLKYS', 'Desbloqueia Indiana Jones (versão 2).'],
          ['personagens', 'Indiana Jones: Crystal Skull', '8BDJG5', 'Desbloqueia Indiana Jones (O Reino da Caveira de Cristal).'],
          ['personagens', 'Indiana Jones: Desert', 'M4C34K', 'Desbloqueia Indiana Jones em traje do deserto.'],
          ['personagens', 'Indiana Jones: Dinner Jacket', 'QUNZUT', 'Desbloqueia Indiana Jones de smoking branco do Clube Obi-Wan.'],
          ['personagens', 'Indiana Jones: Disguised', '2W8QR3', 'Desbloqueia Indiana Jones disfarçado com turbante.'],
          ['personagens', 'Indiana Jones: Kali', 'J2XS97', 'Desbloqueia Indiana Jones sob o efeito do templo de Kali.'],
          ['personagens', 'Indiana Jones: Officer', '3FQFKS', 'Desbloqueia Indiana Jones em uniforme militar de oficial.'],
          ['personagens', 'Lao Che', '7AWX3J', 'Desbloqueia Lao Che, chefe mafioso de Xangai.'],
          ['personagens', 'Mac', 'P4PCDY', 'Desbloqueia George "Mac" McHale de O Reino da Caveira de Cristal.'],
          ['personagens', 'Mannequin: Adult Female', 'U7SMVK', 'Desbloqueia o Manequim Feminino Adulto da cidade de testes nucleares (Doom Town).'],
          ['personagens', 'Mannequin: Adult Male', 'QPWDMM', 'Desbloqueia o Manequim Masculino Adulto de Doom Town.'],
          ['personagens', 'Mannequin: Child Female', '3PG5EL', 'Desbloqueia o Manequim Infantil Feminino de Doom Town.'],
          ['personagens', 'Mannequin: Child Male', '2UJQWC', 'Desbloqueia o Manequim Infantil Masculino de Doom Town.'],
          ['personagens', 'Mola Ram', '82RMC2', 'Desbloqueia o vilão Mola Ram de O Templo da Perdição.'],
          ['personagens', 'Mutt', '2GK562', 'Desbloqueia Mutt Williams com sua jaqueta de couro e chave inglesa.'],
          ['personagens', 'Professor Henry Jones', '4C5AKH', 'Desbloqueia o pai de Indy, Professor Henry Jones, com seu guarda-chuva.'],
          ['personagens', 'René Belloq', 'FTL48S', 'Desbloqueia o arqueólogo rival René Belloq.'],
          ['personagens', 'Sallah', 'E88YRP', 'Desbloqueia Sallah, amigo de Indy no Cairo, equipado com pá.'],
          ['personagens', 'Willie: Singer', '94RUAJ', 'Desbloqueia Willie Scott em vestido vermelho de cantora (grito quebra-vidros).'],
          ['voadores', 'Alien', 'PXT4UP', 'Desbloqueia o veículo/OVNI Alienígena do hub de Caveira de Cristal.'],
          ['voadores', 'Biplane', '7VLKAF', 'Desbloqueia o avião Biplano clássico.'],
          ['veiculos', 'Hot Rod', 'YLG2TN', 'Desbloqueia o carro esportivo Hot Rod de Mutt/anos 50.'],
          ['veiculos', 'Rolls-Royce Phantom', 'BC5PTY', 'Desbloqueia o luxuoso Rolls-Royce Phantom de A Última Cruzada.'],
          ['voadores', 'Stunt Plane', 'RM3E84', 'Desbloqueia o avião de acrobacias (Stunt Plane).'],
          ['vantagens', 'Invincibility', '6JBB65', 'Torna seu personagem invencível contra qualquer ataque ou perigo.'],
          ['vantagens', 'x2 Score Multiplier', 'U38VJP', 'Multiplica por 2 todos os Studs coletados.'],
          ['vantagens', 'x3 Score Multiplier', 'PEHHPZ', 'Multiplica por 3 todos os Studs coletados.'],
          ['vantagens', 'x4 Score Multiplier', 'UXGTB3', 'Multiplica por 4 todos os Studs coletados.'],
          ['vantagens', 'x6 Score Multiplier', 'XWJ5EY', 'Multiplica por 6 todos os Studs coletados.'],
          ['vantagens', 'x8 Score Multiplier', 'S5UZCP', 'Multiplica por 8 todos os Studs coletados.'],
          ['vantagens', 'x10 Score Multiplier', 'V7JYBU', 'Multiplica por 10 todos os Studs coletados.'],
          ['vantagens', 'Stud Magnet', 'EGSM5B', 'Atrai automaticamente todos os Studs próximos.'],
          ['vantagens', 'Fast Build', 'SNXC2F', 'Aumenta muito a velocidade de construção de peças LEGO.'],
          ['vantagens', 'Fast Dig', 'XYAN83', 'Aumenta a velocidade para cavar tesouros com a pá.'],
          ['vantagens', 'Fast Fix', '3Z7PJX', 'Acelera o reparo de máquinas com a chave inglesa.'],
          ['vantagens', 'Fearless', 'TUXNZF', 'Impede que personagens sintam medo perto de cobras, aranhas ou insetos.'],
          ['extras', 'Beep Beep', 'UU3VSC', 'Adiciona buzinas divertidas aos veículos.'],
          ['extras', 'Disguise', 'Y9TE98', 'Coloca óculos e bigodes engraçados nos personagens.'],
          ['extras', 'Ice Rink', 'TY9P4U', 'Deixa todas as superfícies escorregadias como gelo.'],
          ['extras', 'Poo Money', 'SZFAAE', 'Faz animais soltarem Studs no chão.'],
          ['extras', 'Silhouettes', 'FQGPYH', 'Transforma os personagens em silhuetas negras.'],
          ['extras', 'Snake Whip', '2U7YCV', 'Transforma o chicote de Indiana Jones em uma cobra viva.']
        ]
      },
      {
        id: 'lego-hp-1-4',
        title: 'LEGO Harry Potter: Years 1-4',
        year: 2010,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/21130/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/21130/header.jpg',
        howTo: 'No Beco Diagonal (Diagon Alley), entre na loja "Wiseacres Wizarding Supplies" (Equipamentos Mágicos Wiseacres), suba a escada até o andar superior e interaja com o quadro-negro para inserir os códigos. Para os feitiços, é preciso já ter aprendido Wingardium Leviosa.',
        note: 'Este jogo não possui códigos de veículos ou personagens diretos; os códigos liberam 11 Tijolos Dourados, 18 Feitiços e 23 Extras/Vantagens.',
        items: [
          ['vantagens', 'Invincibility', 'QQWC6B', 'Torna os bruxos invencíveis contra qualquer dano ou inimigo.'],
          ['vantagens', 'Score x2', '74YKR7', 'Multiplica por 2 todos os Studs coletados.'],
          ['vantagens', 'Score x4', 'J3WHNK', 'Multiplica por 4 todos os Studs coletados.'],
          ['vantagens', 'Score x6', 'XK9ANE', 'Multiplica por 6 todos os Studs coletados.'],
          ['vantagens', 'Score x8', 'HUFV2H', 'Multiplica por 8 todos os Studs coletados.'],
          ['vantagens', 'Score x10', 'H8X69Y', 'Multiplica por 10 todos os Studs coletados.'],
          ['vantagens', 'Stud Magnet', '67FKWZ', 'Atrai Studs próximos automaticamente para o seu personagem.'],
          ['vantagens', 'Character Studs', 'H27KGC', 'Faz inimigos e personagens derrotados soltarem Studs extras.'],
          ['vantagens', 'Extra Hearts', 'J9U6Z9', 'Adiciona corações extras à barra de vida.'],
          ['vantagens', 'Regenerate Hearts', '89ML2W', 'Regenera os corações de vida automaticamente com o tempo.'],
          ['vantagens', 'Fall Rescue', 'ZEX7MV', 'Salva seu personagem automaticamente ao cair em abismos, sem perder corações.'],
          ['vantagens', 'Fast Dig', 'Z9BFAD', 'Acelera a escavação de itens com mascotes como o Canino ou Bichento.'],
          ['vantagens', 'Fast Magic', 'FA3GQA', 'Aumenta a velocidade das animações de conjuração de feitiços.'],
          ['vantagens', 'Character Token Detector', 'HA79V8', 'Mostra indicadores na tela apontando para fichas de personagens escondidas.'],
          ['vantagens', 'Gold Brick Detector', '84QNQN', 'Mostra indicadores apontando para Tijolos Dourados escondidos.'],
          ['vantagens', 'Hogwarts Crest Detector', 'TTMC6D', 'Mostra indicadores apontando para os Brasões de Hogwarts nas fases.'],
          ['vantagens', 'Red Brick Detector', '7AD7HE', 'Mostra indicadores apontando para os Tijolos Vermelhos escondidos.'],
          ['vantagens', 'Gold Brick 01', 'QE4VC7', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Gold Brick 02', 'FY8H97', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Gold Brick 03', '3MQT4P', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Gold Brick 04', 'PQPM7Z', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Gold Brick 05', 'ZY2CPA', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Gold Brick 06', '3GMTP6', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Gold Brick 07', 'XY6VYZ', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Gold Brick 08', 'TUNC4W', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Gold Brick 09', 'EJ42Q6', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Gold Brick 10', 'GFJCV9', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Gold Brick 11', 'DZCY6G', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Gold Brick 12', 'BP723K', 'Adiciona +1 Tijolo Dourado instantaneamente ao seu total.'],
          ['vantagens', 'Collect Ghost Studs', 'MLAA8P', 'Permite coletar os Studs fantasmas translúcidos que guiam o caminho.'],
          ['vantagens', 'Feitiço: Accio', 'VE9VV7', 'Desbloqueia o feitiço convocatório Accio para atrair objetos/peças.'],
          ['vantagens', 'Feitiço: Flipendo', 'ND2L7W', 'Desbloqueia o feitiço de empurrão Flipendo útil em combate e quebra-cabeças.'],
          ['vantagens', 'Feitiço: Glacius', 'ERA9DR', 'Desbloqueia o feitiço congelante Glacius para congelar inimigos e água.'],
          ['vantagens', 'Feitiço: Incarcerous', 'YEB9Q9', 'Desbloqueia o feitiço que amarra inimigos com cordas mágicas.'],
          ['vantagens', 'Feitiço: Locomotor Mortis', '2M2XJ6', 'Desbloqueia a azaração que prende as pernas do alvo.'],
          ['vantagens', 'Feitiço: Stupefy (Estupefaça)', 'UWDJ4Y', 'Desbloqueia o feitiço de atordoamento para combates.'],
          ['vantagens', 'Feitiço: Trip Jinx', 'YZNRF6', 'Desbloqueia a azaração que faz inimigos tropeçarem.'],
          ['extras', 'Carrot Wands', 'AUC8EH', 'Transforma todas as varinhas mágicas do jogo em cenouras.'],
          ['extras', 'Christmas', 'T7PVVN', 'Coloca gorros de Papai Noel em todos os personagens.'],
          ['extras', 'Disguise', '4DMK2R', 'Coloca óculos e bigodes de disfarce nos personagens.'],
          ['extras', 'Ice Rink', 'F88VUW', 'Deixa o chão escorregadio como uma pista de gelo.'],
          ['extras', 'Silhouettes', 'HZBVX7', 'Transforma todos os personagens em silhuetas pretas.'],
          ['extras', 'Singing Mandrake', 'BMEU6X', 'Faz as plantas Mandrágoras cantarem em vez de gritar.'],
          ['extras', 'Feitiço: Anteoculatia', 'QFB6NR', 'Faz crescer chifres de alce na cabeça do alvo (efeito cômico).'],
          ['extras', 'Feitiço: Calvorio', '6DNR6L', 'Remove o cabelo do alvo atingido (efeito cômico).'],
          ['extras', 'Feitiço: Colovaria', '9GJ442', 'Muda a cor dos objetos/roupas atingidos.'],
          ['extras', 'Feitiço: Engorgio Skullus', 'CD4JLX', 'Faz a cabeça do personagem atingido crescer enormemente.'],
          ['extras', 'Feitiço: Entomorphis', 'MYN3NB', 'Transforma o alvo em um inseto gigante temporariamente.'],
          ['extras', 'Feitiço: Herbifors', 'H8FTHL', 'Faz flores brotarem na cabeça do alvo.'],
          ['extras', 'Feitiço: Multicorfors', 'JK6QRM', 'Muda a cor do traje/cabelo dos personagens.'],
          ['extras', 'Feitiço: Redactum Skullus', 'UW8LRH', 'Encolhe a cabeça do alvo atingido.'],
          ['extras', 'Feitiço: Rictusempra', '2UCA3M', 'Feitiço de cócegas que faz o inimigo cair rindo.'],
          ['extras', 'Feitiço: Slugulus Eructo', 'U6EE8X', 'Faz o alvo vomitar lesmas sem parar.'],
          ['extras', 'Feitiço: Tarantallegra', 'KWWQ44', 'Faz o alvo dançar incontrolavelmente.']
        ]
      },
      {
        id: 'lsw-3',
        title: 'LEGO Star Wars III: The Clone Wars',
        year: 2011,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/32510/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/32510/header.jpg',
        howTo: 'Pause o jogo durante a partida, vá em "Extras" e selecione "Enter Secret Code" (Inserir Código Secreto).',
        note: 'Possui a maior lista de códigos entre os jogos LEGO de PS3: 109 personagens, 45 veículos e 19 vantagens/extras (incluindo o código especial N0CUT5 para pular cutscenes!).',
        items: [
          ['personagens', 'Aayla Secura', '2VG95B', 'Desbloqueia a Mestra Jedi Aayla Secura.'],
          ['personagens', 'Adi Gallia', 'G2BFEN', 'Desbloqueia a Mestra Jedi Adi Gallia.'],
          ['personagens', 'Admiral Ackbar (Classic)', '272Y9Q', 'Desbloqueia o Almirante Ackbar clássico.'],
          ['personagens', 'Admiral Yularen', 'NG6PYX', 'Desbloqueia o Almirante Yularen da frota da República.'],
          ['personagens', 'Ahsoka', '2VJ9TH', 'Desbloqueia a Padawan Ahsoka Tano com sabre verde.'],
          ['personagens', 'Anakin Skywalker', 'F9VUYJ', 'Desbloqueia o Cavaleiro Jedi Anakin Skywalker.'],
          ['personagens', 'Anakin Skywalker (Geonosian Arena)', '9AA4DW', 'Desbloqueia Anakin Skywalker da Arena de Geonosis.'],
          ['personagens', 'Asajj Ventress', 'YG9DD7', 'Desbloqueia a assassina Sith Asajj Ventress com dois sabres curvos vermelhos.'],
          ['personagens', 'Aurra Sing', 'M2V1JV', 'Desbloqueia a caçadora de recompensas Aurra Sing com rifle sniper.'],
          ['personagens', 'Bail Organa', 'GEHX6C', 'Desbloqueia o Senador Bail Organa de Alderaan.'],
          ['personagens', 'Barriss Offee', 'BTVTZ5', 'Desbloqueia a Padawan Jedi Barriss Offee.'],
          ['personagens', 'Battle Droid', '5Y7MA4', 'Desbloqueia o Droide de Batalha Separatista.'],
          ['personagens', 'Battle Droid Commander', 'LSU4LJ', 'Desbloqueia o Comandante Droide de Batalha.'],
          ['personagens', 'Bib Fortuna', '9U4TF3', 'Desbloqueia Bib Fortuna (clássico).'],
          ['personagens', 'Boba Fett (Classic)', 'TY2BYJ', 'Desbloqueia Boba Fett clássico com jetpack.'],
          ['personagens', 'Boil', 'Q5Q39P', 'Desbloqueia o soldado clone Boil da Companhia Ghost.'],
          ['personagens', 'Bossk', '2KLW5R', 'Desbloqueia o caçador de recompensas Bossk.'],
          ['personagens', 'C-3PO', '574226', 'Desbloqueia o droide de protocolo C-3PO (acessa painéis dourados).'],
          ['personagens', 'Cad Bane', 'NHME85', 'Desbloqueia o caçador de recompensas Cad Bane com botas a jato e pistolas duplas.'],
          ['personagens', 'Captain Antilles (Classic)', 'D8SNGJ', 'Desbloqueia o Capitão Antilles da Tantive IV.'],
          ['personagens', 'Captain Rex', 'MW3QYH', 'Desbloqueia o Capitão Clone Rex com blasters duplos e jetpack.'],
          ['personagens', 'Captain Typho', 'GD6FX3', 'Desbloqueia o Capitão Typho, chefe de segurança de Padmé.'],
          ['personagens', 'Chancellor Palpatine', '5C62YQ', 'Desbloqueia o Chanceler Supremo Palpatine.'],
          ['personagens', 'Chewbacca (Classic)', '66UU3T', 'Desbloqueia Chewbacca com balestra e super força.'],
          ['personagens', 'Clone Pilot', 'HQ7BVD', 'Desbloqueia o Piloto Clone da República.'],
          ['personagens', 'Clone Shadow Trooper (Classic)', '7GFNCQ', 'Desbloqueia o Clone Shadow Trooper preto.'],
          ['personagens', 'Clone Trooper', 'NP5GTT', 'Desbloqueia o Soldado Clone padrão.'],
          ['personagens', 'Commander Bly', '7CB6NS', 'Desbloqueia o Comandante Clone Bly.'],
          ['personagens', 'Commander Cody', 'SMN259', 'Desbloqueia o Comandante Clone Cody com jetpack.'],
          ['personagens', 'Commander Fil', 'U25HFC', 'Desbloqueia o Comandante Clone Fil.'],
          ['personagens', 'Commander Ponds', 'JRPR2A', 'Desbloqueia o Comandante Clone Ponds.'],
          ['personagens', 'Commando Droid', 'QEGU64', 'Desbloqueia o ágil Droide Comando Separatista com vibro-espada.'],
          ['personagens', 'Commando Stone', '5XZQSV', 'Desbloqueia o Comandante Clone Stone.'],
          ['personagens', 'Count Dooku', 'EWR7WM', 'Desbloqueia o Lorde Sith Conde Dookan com Relâmpago da Força.'],
          ['personagens', 'Darth Maul (Classic)', 'QH68AK', 'Desbloqueia Darth Maul clássico com sabre duplo.'],
          ['personagens', 'Darth Sidious (Classic)', 'QXY5XN', 'Desbloqueia Darth Sidious com poderes do Lado Sombrio.'],
          ['personagens', 'Darth Vader (Classic)', 'FM4JB7', 'Desbloqueia Darth Vader clássico com Força Sombria.'],
          ['personagens', 'Darth Vader Battle Damaged (Classic)', 'NMJFBL', 'Desbloqueia Darth Vader com armadura danificada em batalha.'],
          ['personagens', 'Dr. Nuvo Vindi', 'MB9EMW', 'Desbloqueia o cientista louco Dr. Nuvo Vindi.'],
          ['personagens', 'Echo', 'JB9E5S', 'Desbloqueia o soldado clone Echo da equipe Domino.'],
          ['personagens', 'Eeth Koth', 'WUFDYA', 'Desbloqueia o Mestre Jedi Eeth Koth.'],
          ['personagens', 'Gamorrean Guard', 'WSFZZQ', 'Desbloqueia o Guarda Gamorreano clássico.'],
          ['personagens', 'General Grievous', '7FNU4T', 'Desbloqueia o General Grievous com quatro sabres de luz.'],
          ['personagens', 'Geonosian Guard', 'GAFZUD', 'Desbloqueia o Guarda Geonosiano alado.'],
          ['personagens', 'Gold Super Battle Droid', '2C8NHP', 'Desbloqueia o Super Droide de Batalha Dourado.'],
          ['personagens', 'Gonk Droid', 'C686PK', 'Desbloqueia o clássico Gonk Droid.'],
          ['personagens', 'Grand Moff Tarkin', 'NH2405', 'Desbloqueia Tarkin (acessa painéis imperiais/da República).'],
          ['personagens', 'Greedo (Classic)', 'FUW4C2', 'Desbloqueia Greedo clássico.'],
          ['personagens', 'Han Solo (Classic)', 'KFDBXF', 'Desbloqueia Han Solo clássico com blaster e gancho.'],
          ['personagens', 'Heavy Super Battle Droid', 'G65KJJ', 'Desbloqueia o Super Droide de Batalha Pesado com canhão de foguetes.'],
          ['personagens', 'Heavy Weapons Clone Trooper', 'WXUTWY', 'Desbloqueia o Clone de Armas Pesadas com metralhadora rotativa.'],
          ['personagens', 'HELIOS 3D', '4AXTY4', 'Desbloqueia o droide assassino HELIOS-3D.'],
          ['personagens', 'Hevy', 'EUB8UG', 'Desbloqueia o clone Hevy com canhão pesado Z-6.'],
          ['personagens', 'Hondo Ohnaka', '5A7XYX', 'Desbloqueia o pirata espacial Hondo Ohnaka.'],
          ['personagens', 'IG-86', 'EABPCP', 'Desbloqueia o droide assassino IG-86.'],
          ['personagens', 'Imperial Guard (Classic)', '5W6FGD', 'Desbloqueia o Guarda Imperial clássico vermelho.'],
          ['personagens', 'Jango Fett', '5KZQ4D', 'Desbloqueia Jango Fett com jetpack e pistolas duplas.'],
          ['personagens', 'Jar Jar Binks', 'MESPTS', 'Desbloqueia Jar Jar Binks com salto super alto.'],
          ['personagens', 'Jek', 'AYREC9', 'Desbloqueia o soldado clone Jek.'],
          ['personagens', 'Ki-Adi-Mundi', 'HGBCTQ', 'Desbloqueia o Mestre Jedi Ki-Adi-Mundi.'],
          ['personagens', 'Kit Fisto', 'PYWJ6N', 'Desbloqueia o Mestre Jedi Kit Fisto.'],
          ['personagens', 'Lando Calrissian (Classic)', 'ERAEWE', 'Desbloqueia Lando Calrissian clássico.'],
          ['personagens', 'LEP Servant Droid', 'SM3Y9B', 'Desbloqueia o pequeno droide servo LEP.'],
          ['personagens', 'Lieutenant Thire', '3NEUXC', 'Desbloqueia o Tenente Clone Thire.'],
          ['personagens', 'Lok Durd', 'TKCYUZ', 'Desbloqueia o general neimoidiano Lok Durd.'],
          ['personagens', 'Luke Skywalker (Classic)', 'PG73HF', 'Desbloqueia Luke Skywalker clássico com sabre de luz.'],
          ['personagens', 'Luminara Unduli', 'MKUYQ8', 'Desbloqueia a Mestra Jedi Luminara Unduli.'],
          ['personagens', 'Lurman Villager', 'R35Y7N', 'Desbloqueia o aldeão Lurmen de Maridun.'],
          ['personagens', 'Luxury Droid', 'V4WMJN', 'Desbloqueia o droide de luxo Todo-360/servo.'],
          ['personagens', 'Mace Windu', '8NVRWJ', 'Desbloqueia o Mestre Jedi Mace Windu com sabre roxo.'],
          ['personagens', 'MagnaGuard', '2KEF2D', 'Desbloqueia o MagnaGuard com bastão elétrico.'],
          ['personagens', 'Nahdar Vebb', 'ZKXG43', 'Desbloqueia o Cavaleiro Jedi Mon Calamari Nahdar Vebb.'],
          ['personagens', 'Neimoidian', 'BJB94J', 'Desbloqueia o oficial Neimoidiano da Federação de Comércio.'],
          ['personagens', 'Nute Gunray', 'QFYXMC', 'Desbloqueia o Vice-Rei Nute Gunray.'],
          ['personagens', 'Obi-Wan Kenobi', 'J9HNF9', 'Desbloqueia o Mestre Jedi Obi-Wan Kenobi (Clone Wars).'],
          ['personagens', 'Obi-Wan Kenobi (Classic)', 'FFBU5M', 'Desbloqueia Obi-Wan Kenobi clássico.'],
          ['personagens', 'Obi-Wan Kenobi (Geonosian Arena)', '5U9FJK', 'Desbloqueia Obi-Wan da Arena de Geonosis.'],
          ['personagens', 'Onaconda Farr', 'DB7ZQN', 'Desbloqueia o Senador Rodiano Onaconda Farr.'],
          ['personagens', 'Padmé Amidala', '8X87U6', 'Desbloqueia a Senadora Padmé Amidala.'],
          ['personagens', 'Padmé Amidala (Geonosian Arena)', 'SZ824Q', 'Desbloqueia Padmé da Arena de Geonosis.'],
          ['personagens', 'Pirate Ruffian', 'BH2EHU', 'Desbloqueia o pirata da gangue de Hondo.'],
          ['personagens', 'Plo Koon', 'BUD4VU', 'Desbloqueia o Mestre Jedi Plo Koon.'],
          ['personagens', 'Poggle The Lesser', '4592WM', 'Desbloqueia o Arquiduque de Geonosis Poggle, o Menor.'],
          ['personagens', 'Princess Leia (Classic)', '2D3D3L', 'Desbloqueia a Princesa Leia clássica.'],
          ['personagens', 'Queen Neeyutnee', 'ZQRN85', 'Desbloqueia a Rainha Neeyutnee de Naboo.'],
          ['personagens', 'Qui-Gon Jinn (Classic)', 'LKHD3B', 'Desbloqueia o Mestre Jedi Qui-Gon Jinn clássico.'],
          ['personagens', 'R2-D2', 'RZ5HUV', 'Desbloqueia R2-D2 (voo com propulsores e painéis astromecânicos).'],
          ['personagens', 'R3-S6', 'Z87PAU', 'Desbloqueia o droide espião R3-S6 ("Goldie").'],
          ['personagens', 'R4-P17', '5MXSYA', 'Desbloqueia o droide astromecânico R4-P17.'],
          ['personagens', 'R6-H5', '7PMC3C', 'Desbloqueia o droide astromecânico R6-H5.'],
          ['personagens', 'Rebel Commando (Classic)', 'PZMQNK', 'Desbloqueia o Comando Rebelde clássico.'],
          ['personagens', 'Robonino', '2KLW5R', 'Desbloqueia o caçador de recompensas Robonino.'],
          ['personagens', 'Rys', '4PTP53', 'Desbloqueia o soldado clone Rys.'],
          ['personagens', 'Savage Opress', 'MELL07', 'Desbloqueia Savage Opress (irmão de Darth Maul) com sabre duplo e Força Sombria!'],
          ['personagens', 'Senate Commando', 'EPBPLK', 'Desbloqueia o Comando do Senado.'],
          ['personagens', 'Senate Commando (Republic)', 'S4Y7VW', 'Desbloqueia o Comando do Senado (Capitão).'],
          ['personagens', 'Senator Kharrus', 'EA4E9S', 'Desbloqueia o Senador Kharrus.'],
          ['personagens', 'Senator Philo', '9Q7YCT', 'Desbloqueia o Senador Philo.'],
          ['personagens', 'Shahan Alama', 'G4N7C2', 'Desbloqueia o caçador de recompensas Shahan Alama.'],
          ['personagens', 'Sionver Boll', '5C62YQ', 'Desbloqueia a cientista Dr. Sionver Boll.'],
          ['personagens', 'Stormtrooper (Classic)', 'HPE7PZ', 'Desbloqueia o Stormtrooper clássico.'],
          ['personagens', 'Super Battle Droid', 'MJKDV5', 'Desbloqueia o Super Droide de Batalha padrão.'],
          ['personagens', 'Tee Watt Kaa', 'FYVSHD', 'Desbloqueia o líder Lurmen Tee Watt Kaa.'],
          ['personagens', 'Turk Falso', 'HEBHW5', 'Desbloqueia o pirata Turk Falso.'],
          ['personagens', 'Tusken Raider (Classic)', 'GC2XSA', 'Desbloqueia o Povo da Areia clássico.'],
          ['personagens', 'TX-20', 'PE7FGD', 'Desbloqueia o droide tático TX-20.'],
          ['personagens', 'Undead Geonosian', 'QGENFD', 'Desbloqueia o zumbi Geonosiano.'],
          ['personagens', 'Vader\'s Apprentice (Classic)', 'EGQQ4V', 'Desbloqueia Starkiller (Aprendiz de Vader) de The Force Unleashed.'],
          ['personagens', 'Wag Too', 'VRUVSZ', 'Desbloqueia o curandeiro Lurmen Wag Too.'],
          ['personagens', 'Wat Tambor', 'ZP8XVH', 'Desbloqueia o líder da Tecno União Wat Tambor.'],
          ['personagens', 'Waxer', 'BNJE79', 'Desbloqueia o soldado clone Waxer.'],
          ['personagens', 'Wedge Antilles (Classic)', 'DRGLWS', 'Desbloqueia o piloto rebelde Wedge Antilles.'],
          ['personagens', 'Whorm Loathsom', '4VVYQV', 'Desbloqueia o general Separatista Whorm Loathsom.'],
          ['personagens', 'Workout Clone Trooper', 'MP9DRE', 'Desbloqueia o Soldado Clone em roupa de treino.'],
          ['personagens', 'Yoda', 'CSQTMB', 'Desbloqueia o Grande Mestre Jedi Yoda.'],
          ['veiculos', 'AAT', 'C9PRKP', 'Desbloqueia o tanque blindado AAT dos Separatistas.'],
          ['voadores', 'Anakin\'s Jedi Starfighter', 'RCTFLV', 'Desbloqueia o caça Jedi amarelo de Anakin.'],
          ['voadores', 'Arc-170 Starfighter (rapid fire)', 'ZY3AE2', 'Desbloqueia o caça ARC-170 com tiro rápido.'],
          ['veiculos', 'AT-AP Walker', 'AA279H', 'Desbloqueia o andador de artilharia AT-AP da República.'],
          ['veiculos', 'AT-RT', 'Z7H46T', 'Desbloqueia o rápido andador de reconhecimento AT-RT.'],
          ['veiculos', 'AT-TE', 'VBEZEZ', 'Desbloqueia o gigantesco tanque andador AT-TE da República.'],
          ['veiculos', 'BARC Speeder', 'YMWV33', 'Desbloqueia a moto speeder BARC dos Clones.'],
          ['veiculos', 'Destroyer Droid', '9MUTS2', 'Desbloqueia o Droideka como veículo terrestre.'],
          ['veiculos', 'Dwarf Spider Droid', 'NACMGG', 'Desbloqueia o Droide Aranha Anão dos Separatistas.'],
          ['voadores', 'Geonosian Solar Sailor', 'PJ2U3R', 'Desbloqueia o Veleiro Solar Geonosiano do Conde Dookan.'],
          ['voadores', 'Geonosian Starfighter', 'EDENEC', 'Desbloqueia o caça estelar Geonosiano.'],
          ['voadores', 'H-Type Nubian Yacht', '77QEJL', 'Desbloqueia o iate real prateado de Padmé Amidala.'],
          ['veiculos', 'Hailfire Droid', 'T7XF9Z', 'Desbloqueia o tanque com rodas gigantes Hailfire Droid.'],
          ['voadores', 'Hyena Bomber', 'NPGG24', 'Desbloqueia o bombardeiro droide Hyena.'],
          ['voadores', 'Jedi Shuttle', 'HRX2UK', 'Desbloqueia a nave de transporte Jedi.'],
          ['voadores', 'Kit Fisto\'s Jedi Starfighter', 'H68D3K', 'Desbloqueia o caça Jedi verde de Kit Fisto.'],
          ['voadores', 'MagnaGuard Starfighter', 'HJ5HHD', 'Desbloqueia o caça estelar dos MagnaGuards.'],
          ['voadores', 'Medical Frigate (torpedoes)', 'BET7CU', 'Desbloqueia a Fragata Médica equipada com torpedos.'],
          ['veiculos', 'MSE-6', 'S6GRNZ', 'Desbloqueia o pequeno droide rato MSE-6 dirigível.'],
          ['voadores', 'Neimoidian Shuttle', '6LT4QL', 'Desbloqueia o transporte Neimoidiano.'],
          ['voadores', 'Obi-Wan\'s Jedi Starfighter', '25FMVT', 'Desbloqueia o caça Jedi vermelho de Obi-Wan.'],
          ['veiculos', 'OG-9 Homing Spider Droid', '7NEC36', 'Desbloqueia o enorme Droide Aranha OG-9.'],
          ['voadores', 'Pirate Saucer (missiles)', 'Z567HR', 'Desbloqueia o disco voador pirata armado com mísseis.'],
          ['veiculos', 'Pirate Speeder Tank', '3NQGYL', 'Desbloqueia o tanque pirata de Hondo Ohnaka.'],
          ['voadores', 'Plo Koon\'s Jedi Starfighter', 'L4LCDV', 'Desbloqueia o caça Jedi azul de Plo Koon.'],
          ['voadores', 'Probe Droid', 'U2T4SP', 'Desbloqueia o Droide Sonda flutuante.'],
          ['voadores', 'Republic Attack Shuttle', 'BQCXWR', 'Desbloqueia a nave de ataque da República.'],
          ['voadores', 'Republic Cruiser (missiles & torpedoes)', 'J3MFJZ', 'Desbloqueia o Cruzador da República com mísseis e torpedos.'],
          ['voadores', 'Republic Dropship (rapid fire)', 'J2JNDD', 'Desbloqueia a nave de carga LAAT/c com tiro rápido.'],
          ['voadores', 'Republic Gunship', 'C7M3DU', 'Desbloqueia a nave de assalto Republic Gunship (LAAT/i).'],
          ['veiculos', 'RX-200 Tank', 'P8Z9M5', 'Desbloqueia o tanque atordoador RX-200 Falchion.'],
          ['voadores', 'Slave I', 'KDDQVD', 'Desbloqueia a icônica nave Slave I de Jango/Boba Fett.'],
          ['voadores', 'Soulless One (rapid fire)', '7RL23G', 'Desbloqueia a nave Soulless One de Grievous com tiro rápido.'],
          ['veiculos', 'STAP', '59UU88', 'Desbloqueia a plataforma voadora STAP dos Droides.'],
          ['veiculos', 'Starhawk Speeder Bike', '3RE9XV', 'Desbloqueia a moto speeder Starhawk dos piratas.'],
          ['voadores', 'Stealth Ship (missiles & torpedoes)', 'XPY46K', 'Desbloqueia a nave furtiva com mísseis e torpedos.'],
          ['veiculos', 'Super Tank', 'RYLVNW', 'Desbloqueia o Super Tanque invulnerável dos Separatistas.'],
          ['voadores', 'The Halo (rapid fire)', 'MHG3XB', 'Desbloqueia a nave Halo com tiro rápido.'],
          ['voadores', 'The Twilight', 'T4K5L4', 'Desbloqueia a nave cargueira The Twilight de Anakin e Ahsoka.'],
          ['voadores', 'Trident Assault Craft (missiles & torpedoes)', 'JSBLJS', 'Desbloqueia a nave tentáculo Trident com mísseis e torpedos.'],
          ['voadores', 'V-19 Torrent Starfighter', 'AKA9BB', 'Desbloqueia o caça V-19 Torrent da República.'],
          ['voadores', 'Vulture Droid', '7W7K7S', 'Desbloqueia o caça Droide Abutre.'],
          ['voadores', 'Xanadu Blood (rapid fire)', 'LQ2SVT', 'Desbloqueia a nave Xanadu Blood de Cad Bane com tiro rápido.'],
          ['voadores', 'Y-Wing Starfighter', 'XTL6Y3', 'Desbloqueia o bombardeiro Y-Wing da República.'],
          ['vantagens', 'Invincibility', 'J46P7A', 'Torna seus personagens e veículos imunes a dano.'],
          ['vantagens', 'Score X2', 'YZPHUV', 'Multiplica por 2 todos os Studs coletados.'],
          ['vantagens', 'Score X4', '43T5E5', 'Multiplica por 4 todos os Studs coletados.'],
          ['vantagens', 'Score X6', 'SEBHGR', 'Multiplica por 6 todos os Studs coletados.'],
          ['vantagens', 'Score X8', 'BYFSAQ', 'Multiplica por 8 todos os Studs coletados.'],
          ['vantagens', 'Score X10', 'N1CKR1', 'Multiplica por 10 todos os Studs coletados.'],
          ['vantagens', 'Stud Magnet', '6MZ5CH', 'Atrai automaticamente Studs próximos.'],
          ['vantagens', 'Character Studs', 'QD2C31', 'Faz inimigos derrotados soltarem Studs extras.'],
          ['vantagens', 'Regenerate Hearts', '2D7JNS', 'Regenera os corações de vida automaticamente.'],
          ['vantagens', 'Fast Build', 'GCHP7S', 'Acelera muito a montagem de peças LEGO.'],
          ['vantagens', 'Minikit Detector', 'CSD5NA', 'Indica na tela a posição dos Minikits escondidos.'],
          ['vantagens', 'Red Brick Detector', 'N3R01A', 'Indica na tela a posição dos Tijolos Vermelhos nas naves/fases.'],
          ['vantagens', 'Perfect Deflect', '3F5L56', 'Reflete disparos de volta exatamente para os inimigos.'],
          ['vantagens', 'Dual Wield', 'C4ES4R', 'Permite que Jedi e Sith empunhem dois sabres de luz ao mesmo tempo.'],
          ['vantagens', 'Dark Side', 'X1V4N2', 'Permite que qualquer Jedi use a Força do Lado Sombrio.'],
          ['vantagens', 'Super Saber Cut', 'BS828K', 'Permite cortar paredes LEGO muito mais rápido com o sabre.'],
          ['vantagens', 'Super Speeders', 'B1D3W3', 'Aumenta drasticamente a velocidade dos veículos terrestres.'],
          ['extras', 'Glow In The Dark', '4GT3VQ', 'Faz os personagens brilharem no escuro com efeito fluorescente.'],
          ['extras', 'Skip Cutscenes (Pular Cenas)', 'N0CUT5', 'Permite pular todas as cutscenes do jogo (deve ser inserido a cada inicialização).']
        ]
      },
      {
        id: 'lego-potc',
        title: 'LEGO Pirates of the Caribbean: The Video Game',
        year: 2011,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/311770/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/311770/header.jpg',
        howTo: 'Pause o jogo ou vá ao Menu Principal, acesse "Options" (Opções) e selecione "Codes" / "Enter Code" (Inserir Código).',
        note: 'Confirmado oficialmente pela Traveller\'s Tales: existem exatamente 20 códigos de personagens para este jogo. Não existem códigos para Chapéus Vermelhos (Extras) ou Veículos neste título.',
        items: [
          ['personagens', 'Ammand the Corsair', 'EW8T6T', 'Desbloqueia o Lorde Pirata Ammand, o Corsário.'],
          ['personagens', 'Angelica (Disguised)', 'DLRR45', 'Desbloqueia Angelica disfarçada (Navegando em Águas Misteriosas).'],
          ['personagens', 'Angry Cannibal', 'VGF32C', 'Desbloqueia o Canibal Furioso da Ilha de Pelegosto.'],
          ['personagens', 'Blackbeard (Barba Negra)', 'D3DW0D', 'Desbloqueia o temido Capitão Barba Negra com sua espada capaz de controlar navios e quebrar peças sombrias.'],
          ['personagens', 'Clanker', 'ZM37GT', 'Desbloqueia Clanker, membro amaldiçoado da tripulação do Holandês Voador.'],
          ['personagens', 'Clubba', '644THF', 'Desbloqueia Clubba, pirata amaldiçoado do Pérola Negra.'],
          ['personagens', 'Davy Jones', '4DJLKR', 'Desbloqueia o Capitão Davy Jones, capaz de atravessar obstáculos aquáticos e usar espada/garra.'],
          ['personagens', 'Governor Weatherby Swann', 'LD9454', 'Desbloqueia o Governador Swann de Port Royal.'],
          ['personagens', 'Gunner', 'Y611WB', 'Desbloqueia o Artilheiro da tripulação de Barba Negra.'],
          ['personagens', 'Hungry Cannibal', '64BNHG', 'Desbloqueia o Canibal Faminto da Ilha de Pelegosto.'],
          ['personagens', 'Jack Sparrow', 'VDJSPW', 'Desbloqueia o Capitão Jack Sparrow com sua bússola mágica e espada.'],
          ['personagens', 'Jacoby', 'BWO656', 'Desbloqueia Jacoby, pirata esqueleto armado com bombas explosivas (quebra peças prateadas).'],
          ['personagens', 'Jimmy Legs', '13GLW5', 'Desbloqueia Jimmy Legs da tripulação do Holandês Voador armado com chicote.'],
          ['personagens', 'King George', 'RKED43', 'Desbloqueia o Rei George II da Inglaterra.'],
          ['personagens', 'Koehler', 'RT093G', 'Desbloqueia Koehler, pirata da tripulação de Barbossa.'],
          ['personagens', 'Mistress Ching', 'GDETDE', 'Desbloqueia a Lorde Pirata chinesa Mistress Ching.'],
          ['personagens', 'Philip', 'WEV040', 'Desbloqueia o missionário Philip Swift de Navegando em Águas Misteriosas.'],
          ['personagens', 'Quartermaster', 'RX58HU', 'Desbloqueia o Contramestre zumbi de Barba Negra.'],
          ['personagens', 'The Spaniard', 'P861JO', 'Desbloqueia O Espanhol, comandante da frota espanhola em busca da Fonte da Juventude.'],
          ['personagens', 'Twigg', 'KDLFKD', 'Desbloqueia Twigg, pirata amaldiçoado da tripulação do Pérola Negra.']
        ]
      },
      {
        id: 'lego-hp-5-7',
        title: 'LEGO Harry Potter: Years 5-7',
        year: 2011,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/204120/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/204120/header.jpg',
        howTo: 'Pause o jogo a qualquer momento, selecione "Extras" e depois "Enter Code" (Inserir Código). Exceção: o código AAAAAA deve ser inserido na loja Gemialidades Weasley (Weasley\'s Joke Shop) no Beco Diagonal.',
        note: 'Inclui todos os 17+ códigos de Extras e Vantagens confirmados para PS3, incluindo o feitiço secreto Immobulus.',
        items: [
          ['vantagens', 'Invincibility', 'QQWC6B', 'Torna os personagens invencíveis contra qualquer dano ou inimigo.'],
          ['vantagens', 'Score x2', '74YKR7', 'Multiplica por 2 todos os Studs coletados.'],
          ['vantagens', 'Score x4', 'J3WHNK', 'Multiplica por 4 todos os Studs coletados.'],
          ['vantagens', 'Score x6', 'XK9ANE', 'Multiplica por 6 todos os Studs coletados.'],
          ['vantagens', 'Score x8', 'HUFV2H', 'Multiplica por 8 todos os Studs coletados.'],
          ['vantagens', 'Score x10', 'H8X69Y', 'Multiplica por 10 todos os Studs coletados.'],
          ['vantagens', 'Super Strength', 'BMEU6X', 'Concede super força a todos os personagens sem precisar tomar poção.'],
          ['vantagens', 'Extra Hearts', 'J9U6Z9', 'Adiciona corações extras à barra de vida.'],
          ['vantagens', 'Fall Rescue', 'ZEX7MV', 'Salva seu personagem automaticamente de quedas em abismos.'],
          ['vantagens', 'Fast Dig', 'Z9BFAD', 'Acelera a escavação de itens secretos no chão.'],
          ['vantagens', 'Character Studs', 'H27KGC', 'Faz inimigos e personagens derrotados deixarem Studs extras.'],
          ['vantagens', 'Collect Ghost Studs', '2FLY6B', 'Permite coletar os Studs fantasmas translúcidos que guiam o caminho.'],
          ['vantagens', 'Character Token Detector', 'HA79V8', 'Mostra indicadores na tela para localizar fichas de personagens.'],
          ['vantagens', 'Gold Brick Detector', '84QNQN', 'Mostra indicadores na tela para localizar Tijolos Dourados.'],
          ['vantagens', 'Hogwarts Crest Detector', 'TTMC6D', 'Mostra indicadores na tela para localizar Brasões de Hogwarts.'],
          ['vantagens', 'Red Brick Detector', '7AD7HE', 'Mostra indicadores na tela para localizar Tijolos Vermelhos.'],
          ['vantagens', 'Advanced Guide', 'F88VUW', 'Ativa guia avançado de localização para itens e objetivos no jogo.'],
          ['vantagens', 'Feitiço: Immobulus (Loja Weasley)', 'AAAAAA', 'Inserido na tela branca da Caixa Weasley na Gemialidades Weasley (Beco Diagonal): desbloqueia o feitiço Immobulus para congelar alvos e Diabretes da Cornualha.'],
          ['extras', 'Carrot Wands', 'AUC8EH', 'Transforma todas as varinhas em cenouras.'],
          ['extras', 'Christmas', 'T7PVVN', 'Adiciona gorros de Natal em todos os personagens.'],
          ['extras', 'Comedy Specs / Silhouettes', 'HZBVX7', 'Ativa óculos cômicos ou silhuetas escuras nos personagens.']
        ]
      },
      {
        id: 'lego-batman-2',
        title: 'LEGO Batman 2: DC Super Heroes',
        year: 2012,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/213330/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/213330/header.jpg',
        howTo: 'Pause o jogo, selecione "Extras" e depois "Enter Code" (Inserir Código). Para ativar os Tijolos Vermelhos desbloqueados, selecione-os no menu Extras.',
        note: 'Usar códigos não bloqueia troféus no PlayStation 3.',
        items: [
          ['personagens', 'Clown Goon', '9ZZZBP', 'Desbloqueia o capanga palhaço da gangue do Coringa.'],
          ['personagens', 'Lexbot', 'W49CSJ', 'Desbloqueia o robô de segurança LexBot de Lex Luthor (possui raio laser).'],
          ['personagens', 'Mime Goon', 'ZQA8MK', 'Desbloqueia o capanga mímico de Gotham.'],
          ['personagens', 'Policeman', 'V9SAGT', 'Desbloqueia o policial da força de Gotham City.'],
          ['personagens', 'Riddler Goon', 'Q285LK', 'Desbloqueia o capanga da gangue do Charada.'],
          ['personagens', 'Two-Face Goon', '95KPYJ', 'Desbloqueia o capanga da gangue do Duas-Caras.'],
          ['veiculos', 'Harley Quinn\'s Motorbike', 'C79LVH', 'Desbloqueia a motocicleta estilizada da Arlequina para explorar Gotham.'],
          ['vantagens', 'Studs x2', '74EZUT', 'Multiplica por 2 todos os Studs coletados (Tijolo Vermelho).'],
          ['vantagens', 'Attract Studs', 'MNZER6', 'Atrai automaticamente todos os Studs próximos.'],
          ['vantagens', 'Character Studs', 'TPJ37T', 'Faz inimigos derrotados soltarem Studs extras.'],
          ['vantagens', 'Extra Hearts', '4LGJ7T', 'Adiciona corações extras à barra de vida.'],
          ['vantagens', 'Regenerate Hearts', 'ZXEX5D', 'Regenera os corações perdidos automaticamente.'],
          ['vantagens', 'Fall Rescue', 'TPGPG2', 'Salva seu personagem automaticamente ao cair em abismos.'],
          ['vantagens', 'Super Build', 'JN2J6V', 'Acelera muito a montagem de peças LEGO.'],
          ['vantagens', 'Gold Brick Finder', 'MBXW7V', 'Indica na tela onde estão os Tijolos Dourados em Gotham.'],
          ['vantagens', 'Minikit Finder', 'LRJAG8', 'Indica na tela onde estão os Minikits nas fases.'],
          ['vantagens', 'Peril Finder', 'RYD3SJ', 'Indica na tela onde há cidadãos em perigo para resgatar.'],
          ['vantagens', 'Red Brick Finder', '5KKQ6G', 'Indica na tela onde estão os Tijolos Vermelhos.'],
          ['vantagens', 'Vine Grapples', 'JXN7FJ', 'Transforma os ganchos em cipós da Hera Venenosa com alcance facilitado.'],
          ['vantagens', 'Extra Toggle', '7TXH5K', 'Libera personagens extras para alternância no Modo Jogo Livre.'],
          ['extras', 'Beep Beep', 'ZHAXFH', 'Adiciona buzinas engraçadas aos veículos.'],
          ['extras', 'Disguises', 'BWQ2MS', 'Coloca óculos e bigodes cômicos nos personagens.']
        ]
      },
      {
        id: 'lego-lotr',
        title: 'LEGO The Lord of the Rings',
        year: 2012,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/214510/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/214510/header.jpg',
        howTo: 'Pause o jogo, entre no menu "Extras" e selecione "Enter Code" (Inserir Código).',
        note: 'Inclui todos os 20 personagens e 14 vantagens/extras disponíveis por código na Terra-média.',
        items: [
          ['personagens', 'Berserker', 'UE5Z7H', 'Desbloqueia o Uruk-hai Berserker do Abismo de Helm (quebra objetos de Mithril/prateados com bombas).'],
          ['personagens', 'Bilbo Baggins', 'J4337V', 'Desbloqueia Bilbo Bolseiro do Condado (pequeno, passa por dutos).'],
          ['personagens', 'Boromir (Captain)', 'HTYADU', 'Desbloqueia Boromir em armadura de Capitão de Gondor.'],
          ['personagens', 'Denethor', 'RJV4KB', 'Desbloqueia Denethor, o Regente de Gondor.'],
          ['personagens', 'Easterling', 'R7XKDH', 'Desbloqueia o guerreiro Oriental (Easterling) aliado de Sauron.'],
          ['personagens', 'Elrond (2nd Age)', 'A9FB4Q', 'Desbloqueia o Lorde Elfo Elrond da Segunda Era com armadura dourada e salto alto.'],
          ['personagens', 'Eomer', 'U47AOG', 'Desbloqueia Éomer, marechal dos Cavaleiros de Rohan.'],
          ['personagens', 'Galadriel', '7B4VWH', 'Desbloqueia a Dama Galadriel de Lothlórien com luz élfica.'],
          ['personagens', 'Gamling', 'AVJII1', 'Desbloqueia o capitão Gamling de Rohan.'],
          ['personagens', 'Gondor Ranger', 'LG5GI7', 'Desbloqueia o Patrulheiro de Gondor armado com arco.'],
          ['personagens', 'Grima Wormtongue', 'BU95CB', 'Desbloqueia Gríma Língua de Cobra, servo de Saruman.'],
          ['personagens', 'Hama', '73HJP6', 'Desbloqueia Háma, capitão da guarda de Edoras.'],
          ['personagens', 'King of the Dead', 'IH7E58', 'Desbloqueia o Rei dos Mortos (pode atravessar paredes sombrias e causar dano espectral).'],
          ['personagens', 'Lothlorien Elf', 'C2A58D', 'Desbloqueia o arqueiro Elfo de Lothlórien.'],
          ['personagens', 'Lurtz (Newborn)', 'QL28WB', 'Desbloqueia Lurtz recém-nascido em Isengard.'],
          ['personagens', 'Madril', 'C19F3A', 'Desbloqueia Madril, oficial dos patrulheiros de Osgiliath.'],
          ['personagens', 'Mouth of Sauron', 'F4M7FC', 'Desbloqueia o emissário sombrio Boca de Sauron (usa magia negra de Morgul).'],
          ['personagens', 'Radagast the Brown', '5LV6EB', 'Desbloqueia o mago Radagast, o Castanho, com cajado mágico.'],
          ['personagens', 'Ringwraith (Twilight)', 'LYQU1F', 'Desbloqueia o Espectro do Anel no plano espectral branco (quebra objetos de Morgul).'],
          ['personagens', 'Shagrat', 'PJB6MV', 'Desbloqueia o capitão Orc Shagrat da torre de Cirith Ungol.'],
          ['vantagens', 'Studs x2', '1F5YH2', 'Multiplica por 2 todos os Studs coletados.'],
          ['vantagens', 'Attract Studs', 'C7FJ7B', 'Atrai automaticamente Studs próximos.'],
          ['vantagens', 'Character Studs', 'PR3V4K', 'Faz inimigos derrotados soltarem Studs extras.'],
          ['vantagens', 'Mithril Hearts', '2MCRDN', 'Adiciona corações extras resistentes de Mithril à sua vida.'],
          ['vantagens', 'Regenerate Hearts', 'H5L6N6', 'Regenera os corações perdidos automaticamente.'],
          ['vantagens', 'Fall Rescue', 'WS68P2', 'Salva seu personagem automaticamente de quedas mortais.'],
          ['vantagens', 'Fast Build', 'A2LU58', 'Acelera muito a montagem de peças LEGO.'],
          ['vantagens', 'Action Assist', 'T1JM4R', 'Facilita eventos de ação rápida (QTE) apertando botões automaticamente.'],
          ['vantagens', 'Minikit Chest Finder', 'A24TVJ', 'Mostra indicadores na tela para localizar Baús de Minikits.'],
          ['vantagens', 'Mithril Brick Finder', 'B72D7E', 'Mostra indicadores na tela para localizar Tijolos de Mithril.'],
          ['vantagens', 'Quest Finder', 'EY4K32', 'Mostra indicadores na tela para localizar missões secundárias na Terra-média.'],
          ['extras', '8-Bit Music', 'GD35HC', 'Substitui a trilha sonora épica por versões retrô em 8-Bit.'],
          ['extras', 'Boss Disguises', 'F3H14H', 'Coloca disfarces cômicos nos chefes do jogo.'],
          ['extras', 'Disguises', 'MX26RJ', 'Coloca óculos e bigodes de disfarce nos personagens.'],
          ['extras', 'Poo Studs', 'D49TXY', 'Faz cavalos e animais soltarem Studs no chão.']
        ]
      },
      {
        id: 'lego-marvel-sh',
        title: 'LEGO Marvel Super Heroes',
        year: 2013,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/249130/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/249130/header.jpg',
        howTo: 'Pause o jogo, selecione "Extras" e depois "Enter Code" (Inserir Código) — ou acesse o terminal na Sala do Deadpool dentro do Helicarrier da S.H.I.E.L.D.',
        note: 'Atenção: usar os códigos de Iron Man (Hulkbuster) ou Spider-Man (Future Foundation) antecipadamente pode causar um bug conhecido de 99.9% que impede pegar 100% em alguns saves antigos; recomenda-se desbloqueá-los jogando normalmente se busca a Platina!',
        items: [
          ['personagens', 'Beetle', 'KXFQ87', 'Desbloqueia o vilão Besouro com asas voadoras e raios.'],
          ['personagens', 'Black Cat', 'P9OWL0', 'Desbloqueia a Gata Negra com garras acrobáticas e agilidade.'],
          ['personagens', 'Captain America (Classic)', '7HWU4L', 'Desbloqueia o Capitão América em seu traje clássico da Segunda Guerra.'],
          ['personagens', 'Carnage', 'AA0Z50', 'Desbloqueia o simbionte Carnificina com tentáculos e balanço de teia.'],
          ['personagens', 'Howard the Duck', 'J58RSS', 'Desbloqueia Howard, o Pato, equipado com seu lança-foguetes.'],
          ['personagens', 'Hydra Soldier', 'B7AA3K', 'Desbloqueia o soldado da organização H.Y.D.R.A.'],
          ['personagens', 'Iron Man (Mark 17 - Heartbreaker)', '2NGSRZ', 'Desbloqueia a armadura Mark 17 Heartbreaker com voo e repulsores.'],
          ['personagens', 'Iron Man (Mark 38 - Hulkbuster)', 'CK7SDS', 'Desbloqueia a gigantesca armadura Hulkbuster com super força (cuidado com bug de 100%).'],
          ['personagens', 'Iron Patriot', 'Q5X1J5', 'Desbloqueia o Patriota de Ferro com voo, mísseis e laser.'],
          ['personagens', 'M.O.D.O.K.', 'SZ8Q06', 'Desbloqueia o vilão voador M.O.D.O.K. com poderes mentais e laser.'],
          ['personagens', 'Spider-Man (Future Foundation)', 'WFOZXQ', 'Desbloqueia o Homem-Aranha com traje branco da Fundação Futuro (cuidado com bug de 100%).'],
          ['personagens', 'Thor (Classic)', 'H8CSE6', 'Desbloqueia Thor em seu visual clássico dos quadrinhos com o martelo Mjolnir.'],
          ['personagens', 'War Machine', 'TQ4C57', 'Desbloqueia o Máquina de Combate com armamento pesado e voo.'],
          ['personagens', 'Wolverine (with Cowl)', 'OAW2LB', 'Desbloqueia Wolverine usando seu capuz clássico amarelo e azul.'],
          ['veiculos', 'Avenging Cycle', '5T3CQU', 'Desbloqueia a motocicleta dos Vingadores para andar por Nova York.'],
          ['voadores', 'Pumpkin Chopper', '35E41W', 'Desbloqueia o helicóptero abóbora do Duende Verde.'],
          ['veiculos', 'S.H.I.E.L.D. Staff Car', 'D5B7O3', 'Desbloqueia o carro oficial dos agentes da S.H.I.E.L.D.'],
          ['veiculos', 'Spider Bike', 'SH9MZQ', 'Desbloqueia a moto temática do Homem-Aranha.'],
          ['vantagens', 'Studs x2', 'UZFBG4', 'Multiplica por 2 todos os Studs coletados (Tijolo Vermelho do Deadpool).'],
          ['vantagens', 'Minikit Detector', '7VKCT2', 'Mostra setas indicadoras na tela apontando para todos os Minikits escondidos.']
        ]
      },
      {
        id: 'lego-movie',
        title: 'The LEGO Movie Videogame',
        year: 2014,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/267530/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/267530/header.jpg',
        howTo: 'Em Bricksburg (ou no menu de Pausa > Extras), vá até a caixa gigante de LEGO ou selecione "Enter Code" e digite os códigos abaixo.',
        note: 'Além dos 19 personagens padrão, existem 4 combos exclusivos de Personagem + Calça Especial (cada um possui 2 códigos válidos, ambos listados abaixo).',
        items: [
          ['personagens', 'Abraham Lincoln', 'F3VG47', 'Desbloqueia Abraham Lincoln (Mestre Construtor).'],
          ['personagens', 'Cleopatra', 'P4YX22', 'Desbloqueia Cleópatra.'],
          ['personagens', 'Emmet (Clown)', 'FNHLTK', 'Desbloqueia Emmet vestido de palhaço.'],
          ['personagens', 'Emmet (Lizard)', 'UOOAQY', 'Desbloqueia Emmet em fantasia de lagarto.'],
          ['personagens', 'Emmet (Old West)', 'NIHX2B', 'Desbloqueia Emmet com roupa do Velho Oeste.'],
          ['personagens', 'Emmet (Pajamas)', 'HJ4C21', 'Desbloqueia Emmet de pijama.'],
          ['personagens', 'Gallant Guard', 'FXP9AN', 'Desbloqueia o Guarda Galante medieval.'],
          ['personagens', 'Green Ninja', 'OSSVNI', 'Desbloqueia Lloyd, o Ninja Verde (Mestre Construtor ágil).'],
          ['personagens', 'Lady Liberty', 'A76DN7', 'Desbloqueia a Estátua da Liberdade jogável.'],
          ['personagens', 'Larry The Barista', 'K7TDXJ', 'Desbloqueia Larry, o Barista da cafeteria de Bricksburg.'],
          ['personagens', 'Lord Vampyre', 'KGJ4DU', 'Desbloqueia Lorde Vampiro.'],
          ['personagens', 'Mrs. Scratchen-Post', 'UP7HJQ', 'Desbloqueia a Sra. Scratchen-Post (dona dos gatos).'],
          ['personagens', 'Panda Guy', 'NG73OM', 'Desbloqueia o Cara do Panda.'],
          ['personagens', 'Prospector', 'FHNCD1', 'Desbloqueia o Garimpeiro do Velho Oeste.'],
          ['personagens', 'Robo SWAT (Laser)', 'GFH2F8', 'Desbloqueia o Robô SWAT equipado com laser (corta peças douradas).'],
          ['personagens', 'Shakespeare', '31S3I5', 'Desbloqueia William Shakespeare (Mestre Construtor).'],
          ['personagens', 'Swamp Creature', 'BID12F', 'Desbloqueia a Criatura do Pântano.'],
          ['personagens', 'Vitruvius (Young)', 'BC2XJ5', 'Desbloqueia o jovem Vitruvius com cajado.'],
          ['personagens', 'Yeti', 'V4P96P', 'Desbloqueia o Yeti gigante.'],
          ['personagens', 'Angry Kitty + Construction Pants', '6LK78NN9', 'Combo Bônus: Desbloqueia a Gata Raivosa (Angry Kitty) e as Calças de Construção. (Alt: HVLH63VL)'],
          ['personagens', 'Angry Kitty + Construction Pants (Alt)', 'HVLH63VL', 'Código alternativo para desbloquear Angry Kitty + Calças de Construção.'],
          ['personagens', 'Blacktron Fan + Musical Pants', '6LKMNDHR', 'Combo Bônus: Desbloqueia o Fã de Blacktron e as Calças Musicais. (Alt: HVLLRX6R)'],
          ['personagens', 'Blacktron Fan + Musical Pants (Alt)', 'HVLLRX6R', 'Código alternativo para desbloquear Blacktron Fan + Calças Musicais.'],
          ['personagens', 'Johnny Thunder + Super Secret Pants', '6LK3FRL6', 'Combo Bônus: Desbloqueia Johnny Thunder e as Calças Super Secretas. (Alt: HVL4TQT4)'],
          ['personagens', 'Johnny Thunder + Super Secret Pants (Alt)', 'HVL4TQT4', 'Código alternativo para desbloquear Johnny Thunder + Calças Super Secretas.'],
          ['personagens', 'Robo Pilot + Astro Pants', '6LK3RRY4', 'Combo Bônus: Desbloqueia o Piloto Robô e as Calças Espaciais (Astro). (Alt: HVL4TB94)'],
          ['personagens', 'Robo Pilot + Astro Pants (Alt)', 'HVL4TB94', 'Código alternativo para desbloquear Robo Pilot + Calças Espaciais.']
        ]
      },
      {
        id: 'lego-hobbit',
        title: 'LEGO The Hobbit',
        year: 2014,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/285160/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/285160/header.jpg',
        howTo: 'Pause o jogo, entre no menu "Extras" e selecione "Enter Code" (Inserir Código).',
        note: 'Contém 27 códigos de personagens (incluindo o diretor Peter Jackson!) e o multiplicador de Studs x2.',
        items: [
          ['personagens', 'Alfrid', 'FAVZTR', 'Desbloqueia Alfrid Lickspittle, conselheiro do Mestre de Valle do Lago.'],
          ['personagens', 'Azog (Claw)', '84ZZSI', 'Desbloqueia Azog, o Profano, temido líder Orc com garra metálica.'],
          ['personagens', 'Bain', 'W5Z6AC', 'Desbloqueia Bain, filho de Bard, o Arqueiro.'],
          ['personagens', 'Bard', 'UER3JG', 'Desbloqueia Bard, o Arqueiro de Valle do Lago.'],
          ['personagens', 'Barliman Butterbur', 'XTVM8C', 'Desbloqueia o estalajadeiro Cevado Carrapicho de Bree.'],
          ['personagens', 'Barrow-wight', '555R9C', 'Desbloqueia a Criatura Tumular espectral.'],
          ['personagens', 'Beorn', 'KEID2V', 'Desbloqueia Beorn, o troca-peles que se transforma em urso gigante.'],
          ['personagens', 'Bolg', 'ZIBYHO', 'Desbloqueia o guerreiro Orc Bolg, filho de Azog.'],
          ['personagens', 'Braga', 'MXUXKO', 'Desbloqueia o capitão da guarda Braga.'],
          ['personagens', 'Bree Peasant / Peter Jackson', '5OJEUC', 'Desbloqueia o camponês de Bree (cameo do diretor Peter Jackson!).'],
          ['personagens', 'Elros', 'H2CAID', 'Desbloqueia Elros de Valfenda.'],
          ['personagens', 'Fimbul', 'THAVRM', 'Desbloqueia o líder caçador Orc Fimbul.'],
          ['personagens', 'Galadriel', '00TE7J', 'Desbloqueia a Dama Galadriel com poderes élficos de luz.'],
          ['personagens', 'Gollum', '3CE37P', 'Desbloqueia Gollum (escala paredes e pesca peixes).'],
          ['personagens', 'Grinnah', 'TPD7YW', 'Desbloqueia o Goblin Grinnah da Cidade dos Goblins.'],
          ['personagens', 'Lindir', 'V4Y5HZ', 'Desbloqueia Lindir, o elfo músico de Valfenda.'],
          ['personagens', 'Master of Lake-town', '9NOK35', 'Desbloqueia o Mestre da Cidade do Lago.'],
          ['personagens', 'Narzug', '4FYKKB', 'Desbloqueia o Orc Narzug.'],
          ['personagens', 'Necromancer', 'NM3I2O', 'Desbloqueia O Necromante (Sauron em Dol Guldur) com magia sombria.'],
          ['personagens', 'Percy', '74KN31', 'Desbloqueia Percy, o porteiro da Cidade do Lago.'],
          ['personagens', 'Rosie Cotton', 'TB4S6J', 'Desbloqueia Rosinha Villa do Condado. (Algumas versões usam TB3S6J)'],
          ['personagens', 'Sauron', 'OARA3D', 'Desbloqueia o Senhor do Escuro Sauron em sua armadura gigante com maça.'],
          ['personagens', 'Thrór (Armoured)', 'SYKSXF', 'Desbloqueia o Rei Anão Thrór em armadura dourada de Erebor.'],
          ['personagens', 'Tom Bombadil', '4Y95TJ', 'Desbloqueia o misterioso e alegre Tom Bombadil da Floresta Velha.'],
          ['personagens', 'Witch-king', 'V8AHMJ', 'Desbloqueia o Rei Bruxo de Angmar com poderes sombrios.'],
          ['personagens', 'Yazneg', 'S6VV33', 'Desbloqueia o tenente Orc Yazneg.'],
          ['vantagens', 'Studs x2', 'UZFBG4', 'Multiplica por 2 todos os Studs coletados no jogo.']
        ]
      },
      {
        id: 'lego-batman-3',
        title: 'LEGO Batman 3: Beyond Gotham',
        year: 2014,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/313690/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/313690/header.jpg',
        howTo: 'Pause o jogo, selecione "Extras" e clique em "Enter Code" (Inserir Código). Para ativar os Extras desbloqueados, ative-os no menu Extras.',
        note: 'Usar códigos não bloqueia troféus no PS3.',
        items: [
          ['personagens', 'Aquaman', 'V3GTHB', 'Desbloqueia o Rei de Atlântida Aquaman com tridente e habilidades aquáticas.'],
          ['personagens', 'Atrocitus', 'ZGCEAJ', 'Desbloqueia o líder dos Lanternas Vermelhos com anel de ira e voo.'],
          ['personagens', 'Bane', 'XZKLKQ', 'Desbloqueia Bane com super força ao injetar Veneno.'],
          ['personagens', 'Batgirl', '4LS32K', 'Desbloqueia a Batgirl com batarangues e gancho.'],
          ['personagens', 'Batman (Planet X, Zur-En-Arrh)', 'ZWQPJD', 'Desbloqueia o Batman colorido do Planeta X (Zur-En-Arrh).'],
          ['personagens', 'Beast Boy', 'YC3KZZ', 'Desbloqueia o Mutano (Beast Boy), capaz de se transformar em vários animais.'],
          ['personagens', 'Blue Beetle', 'APEKBV', 'Desbloqueia o Besouro Azul com voo, canhão sônico e escudo.'],
          ['personagens', 'Deathstroke', '5SW59X', 'Desbloqueia o mercenário Exterminador (Deathstroke) com espadas e armas.'],
          ['personagens', 'Doctor Fate', '4HRERD', 'Desbloqueia o Senhor Destino com voo, telecinese e feitiços mágicos.'],
          ['personagens', 'The Fierce Flame', 'NQ46RC', 'Desbloqueia o vilão Chama Feroz com ataques de fogo.'],
          ['personagens', 'Frankenstein', 'FQ4ESE', 'Desbloqueia o agente Frankenstein com super força e espada.'],
          ['personagens', 'Giganta', '95U7BM', 'Desbloqueia Giganta, capaz de crescer a um tamanho colossal.'],
          ['personagens', 'The Joker', '9WYGLP', 'Desbloqueia o Coringa com sua flor ácida e choque elétrico.'],
          ['personagens', 'Kevin Smith', 'J6ANCT', 'Desbloqueia o diretor de cinema Kevin Smith como personagem jogável!'],
          ['personagens', 'Lobo', 'B5ABPQ', 'Desbloqueia o caçador de recompensas espacial Lobo com gancho e força.'],
          ['personagens', 'Music Meister', 'S7GSDE', 'Desbloqueia o vilão Music Meister com controle mental musical.'],
          ['personagens', 'Nightwing', 'N9CZ7S', 'Desbloqueia o Asa Noturna com bastões elétricos e acrobacias.'],
          ['personagens', 'Plastic Man', 'H2VB8Z', 'Desbloqueia o Homem-Borracha, capaz de se transformar em aviões, chaves e objetos.'],
          ['personagens', 'Red Hood', 'TRQTPS', 'Desbloqueia o Capuz Vermelho (Jason Todd) com pistolas duplas.'],
          ['personagens', 'Superboy', 'QDQ3YL', 'Desbloqueia o Superboy com voo, visão de calor e super força.'],
          ['vantagens', 'Studs x2', '5MZ73E', 'Multiplica por 2 todos os Studs coletados (Tijolo Vermelho).'],
          ['vantagens', 'Minikit Detector', 'JYJAFX', 'Mostra setas indicadoras apontando para Minikits escondidos.'],
          ['vantagens', 'Quest Detector', 'KNJBD8', 'Mostra indicadores apontando para missões secundárias nos planetas e hubs.'],
          ['extras', 'Festive Hats', 'PHHGPH', 'Coloca gorros festivos de Natal nos personagens.'],
          ['extras', 'Fight Captions', 'EWTPKA', 'Exibe balões de onomatopeias estilo HQ ("POW!", "BAM!") durante as lutas.'],
          ['extras', 'Skip Cutscenes (Pular Cenas)', 'N0CUT5', 'Permite pular todas as cutscenes do jogo (precisa ser inserido novamente ao reiniciar o jogo).']
        ]
      },
      {
        id: 'lego-jw',
        title: 'LEGO Jurassic World',
        year: 2015,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/352400/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/352400/header.jpg',
        howTo: 'Pause o jogo, selecione "Extras" e escolha "Enter Code" (Inserir Código).',
        note: 'O código 3FE78R desbloqueia tanto o motorista quanto o veículo Jurassic Park Responder!',
        items: [
          ['personagens', 'ACU Trooper (Female)', 'AU25GR', 'Desbloqueia a soldado feminina da ACU (arma de choque).'],
          ['personagens', 'ACU Trooper (Male)', '28SPSR', 'Desbloqueia o soldado masculino da ACU (arma de choque).'],
          ['personagens', 'Carlos', 'VK3TP3', 'Desbloqueia Carlos (operador de helicóptero).'],
          ['personagens', 'Carter', '9GESXP', 'Desbloqueia Carter da expedição InGen em O Mundo Perdido.'],
          ['personagens', 'Cooper', '5BETZ5', 'Desbloqueia o mercenário Cooper de Jurassic Park III.'],
          ['personagens', 'Dennis Nedry (Costa Rica)', 'RAVKRT', 'Desbloqueia Dennis Nedry em traje de praia da Costa Rica.'],
          ['personagens', 'Dieter Stark', 'EKCKLC', 'Desbloqueia Dieter Stark da equipe de caça da InGen.'],
          ['personagens', 'Dino Handler Vic or Bob', 'YQ6S7Z', 'Desbloqueia o tratador de dinossauros Vic/Bob.'],
          ['personagens', 'Ellie Degler', 'AV9DTJ', 'Desbloqueia Ellie Degler de Jurassic Park III.'],
          ['personagens', 'Gyrosphere Operator Josh', '9NGZZQ', 'Desbloqueia Josh, operador das Girosferas de Jurassic World.'],
          ['personagens', 'Henry Wu (Jurassic World)', 'A3HC7E', 'Desbloqueia o geneticista Dr. Henry Wu (acessa terminais da InGen).'],
          ['personagens', 'InGen Guard Jerry', 'QKBCWT', 'Desbloqueia o guarda Jerry da InGen.'],
          ['personagens', 'InGen Hunter', '38YWVR', 'Desbloqueia o caçador da InGen armado com rifle tranquilizante.'],
          ['personagens', 'InGen Mechanic', 'RMVVB8', 'Desbloqueia o mecânico da InGen (conserta máquinas quebradas).'],
          ['personagens', 'InGen Mercenary', 'VZRSD3', 'Desbloqueia o mercenário contratado da InGen.'],
          ['personagens', 'InGen Scout', '8XL359', 'Desbloqueia o batedor/rastreador da InGen.'],
          ['personagens', 'Jimmy Fallon', '6MKHSG', 'Desbloqueia o apresentador Jimmy Fallon (participação especial no vídeo da Girosfera).'],
          ['personagens', 'John Hammond (Lost World)', 'PR2R6Y', 'Desbloqueia John Hammond na versão de O Mundo Perdido (cava âmbar).'],
          ['personagens', 'Juanito Rostagno', 'XTH9A3', 'Desbloqueia o minerador de âmbar Juanito Rostagno.'],
          ['personagens', 'Jurassic Park Driver (+ Veículo)', '3FE78R', 'Desbloqueia o Motorista de Jurassic Park e também o veículo Jurassic Park Responder!'],
          ['personagens', 'Jurassic Park Warden (Female)', '8WY3FV', 'Desbloqueia a guarda florestal feminina de Jurassic Park.'],
          ['personagens', 'Jurassic Park Warden (Male)', 'XJS7UY', 'Desbloqueia o guarda florestal masculino de Jurassic Park.'],
          ['personagens', 'Jurassic World Paddock Worker', 'BX9Z6R', 'Desbloqueia o trabalhador dos cercados de Jurassic World.'],
          ['personagens', 'Jurassic World Ranger', 'GW9TGH', 'Desbloqueia o guarda de Jurassic World.'],
          ['personagens', 'Jurassic World Worker (Female)', 'L5AU6Y', 'Desbloqueia a funcionária de Jurassic World.'],
          ['personagens', 'Nash (Runway)', 'BRLNWC', 'Desbloqueia o piloto Nash de Jurassic Park III.'],
          ['personagens', 'Raptor Handler Jenny', 'SXZ7CC', 'Desbloqueia Jenny, treinadora de Velociraptors.'],
          ['personagens', 'S.S. Venture Crewman', '62539J', 'Desbloqueia o tripulante do navio S.S. Venture.'],
          ['personagens', 'Scientist (Female)', 'XVGXGF', 'Desbloqueia a cientista feminina do laboratório.'],
          ['personagens', 'Scientist (Male)', 'SKKLWC', 'Desbloqueia o cientista masculino do laboratório.'],
          ['personagens', 'Udesky (Alt)', 'PFEBS6', 'Desbloqueia Udesky em traje alternativo de Jurassic Park III.'],
          ['personagens', 'Young Raptor Handler', '7VNLJT', 'Desbloqueia o jovem treinador de Raptors de Jurassic World.'],
          ['veiculos', 'Jurassic Park Responder Vehicle', '3FE78R', 'Desbloqueado automaticamente junto com o Jurassic Park Driver usando o código 3FE78R.'],
          ['vantagens', 'Studs Score Multiplier x2', '5MZ73E', 'Multiplica por 2 todos os Studs coletados (Tijolo Vermelho).'],
          ['vantagens', 'Minikit Detector', 'JYJAFX', 'Mostra indicadores na tela apontando para todos os Minikits escondidos.']
        ]
      },
      {
        id: 'lego-dimensions',
        title: 'LEGO Dimensions',
        year: 2015,
        cover: 'https://images.igdb.com/igdb/image/upload/t_cover_big_2x/co8ghf.jpg',
        coverFallback: '',
        howTo: 'Pause o jogo, entre no menu "Extras" e selecione "Enter Code" (Inserir Código) no topo da lista.',
        note: 'Em LEGO Dimensions os personagens físicos usam o Toy Pad, mas existem 3 códigos de Tijolos Vermelhos e 30 códigos oficiais de 20.000 Studs cada (o código JG17LG pode até ser reutilizado após reiniciar o jogo)!',
        items: [
          ['vantagens', 'Dwarf\'s Bounty (Studs x2)', 'RY7P8Z', 'Tijolo Vermelho do Senhor dos Anéis: multiplica por 2 todos os Studs coletados no jogo.'],
          ['vantagens', 'The Way of the Brick (Fast Build)', '5MZ73E', 'Tijolo Vermelho: faz todas as construções rápidas/hopping bricks completarem muito mais depressa.'],
          ['vantagens', 'Rare Artifact Detector (Minikit Detector)', 'JYJAFX', 'Tijolo Vermelho: alerta e aponta para Minikits escondidos nas fases.'],
          ['vantagens', '20.000 Studs (Código Reutilizável)', 'JG17LG', 'Concede +20.000 Studs instantaneamente (pode ser reutilizado ao sair e entrar no jogo).'],
          ['vantagens', '20.000 Studs #01', 'POWH42', 'Concede +20.000 Studs instantaneamente (use a letra O, não o zero).'],
          ['vantagens', '20.000 Studs #02', 'GH1K2F', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #03', 'BV4LVR', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #04', 'S9HTLW', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #05', 'BRHI51', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #06', 'DC0946', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #07', 'JSPK47', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #08', 'DDEL45', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #09', 'GWQP48', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #10', 'KFDE58', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #11', 'NMHI85', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #12', 'AS1H57', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #13', 'ASHW56', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #14', 'AS9O44', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #15', 'NMB453', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #16', 'KLW244', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #17', 'FS2T86', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #18', 'MNVB64', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #19', 'BVDE66', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #20', 'ALO148', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #21', 'UET267', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #22', 'LLWU54', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #23', 'XHEI55', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #24', 'UTRE80', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #25', 'EI5HPQ', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #26', 'JM9POL', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #27', 'CP82B4', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['vantagens', '20.000 Studs #28', 'JK1146', 'Concede +20.000 Studs instantaneamente para gastar no jogo.'],
          ['extras', 'Faulty Flux Drive', 'HY83NB', 'Tijolo Vermelho de De Volta para o Futuro: adiciona efeitos especiais de raios elétricos nos veículos.']
        ]
      },
      {
        id: 'lego-avengers',
        title: 'LEGO Marvel\'s Avengers',
        year: 2016,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/405310/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/405310/header.jpg',
        howTo: 'Pause o jogo, selecione "Extras" e escolha "Input Code" (Inserir Código) — ou use o Terminal de Códigos na Sala do Colecionador (abaixo da projeção das Joias do Infinito).',
        note: 'Usar esses códigos desbloqueia personagens diretamente sem gastar Studs e não impede troféus.',
        items: [
          ['personagens', 'A-Bomb', '2K8QCG', 'Desbloqueia Rick Jones como Bomba-A (super força e ataque rolante).'],
          ['personagens', 'Amadeus Cho', '3ZDB2W', 'Desbloqueia o gênio Amadeus Cho (acessa terminais tecnológicos).'],
          ['personagens', 'Bengal', '8HG9HC', 'Desbloqueia o vigilante Bengal com lâminas e acrobacias.'],
          ['personagens', 'Butter Ball', 'MJNFAJ', 'Desbloqueia o herói invulnerável Butter Ball (Bola de Manteiga).'],
          ['personagens', 'Chase', '93NNGB', 'Desbloqueia Chase Stein dos Fugitivos (Runaways).'],
          ['personagens', 'Cottonmouth', 'BTS8M6', 'Desbloqueia o vilão Boca de Algodão da Sociedade da Serpente.'],
          ['personagens', 'Count Nefaria', 'ZNCK2S', 'Desbloqueia o Conde Nefaria com voo, laser e super força.'],
          ['personagens', 'Diamondback', 'UNECSY', 'Desbloqueia Cascavel (Diamondback) armada com diamantes explosivos.'],
          ['personagens', 'Finesse', 'WU9YBF', 'Desbloqueia Finesse da Academia dos Vingadores.'],
          ['personagens', 'Firebird', 'RABVV7', 'Desbloqueia Firebird com voo e poderes flamejantes.'],
          ['personagens', 'Iron Man (Mark 35 Silver Centurion)', '4AKZ4G', 'Desbloqueia a armadura Mark 33/35 Centurião de Prata com voo e mísseis.'],
          ['personagens', 'Mantis', 'M562MB', 'Desbloqueia Mantis com artes marciais e controle mental.'],
          ['personagens', 'Quasar', 'N4YANB', 'Desbloqueia Quasar com voo e energia cósmica dos Bandos Quânticos.'],
          ['personagens', 'Skaar', 'MFUPE7', 'Desbloqueia Skaar (filho do Hulk) com super força e espada gigante.'],
          ['personagens', 'Speed', 'K66TQP', 'Desbloqueia Célere (Speed) dos Jovens Vingadores com super velocidade.'],
          ['personagens', 'Striker', 'XP9QX9', 'Desbloqueia Striker com ataques elétricos.'],
          ['personagens', 'Swordsman', 'R9CWTF', 'Desbloqueia o Espadachim com ataques de lâmina.'],
          ['personagens', 'Thunderstrike', 'JWRGP4', 'Desbloqueia Trovejante (Thunderstrike) com sua maça encantada.'],
          ['personagens', 'Tigra', 'D4RREH', 'Desbloqueia Tigresa (Tigra) com garras, rastreamento e super salto.'],
          ['personagens', 'Veil', 'A7BRT4', 'Desbloqueia Véu (Veil) capaz de atravessar grades em forma de gás.'],
          ['voadores', 'Quinjet (Mini)', '9KFJ7A', 'Desbloqueia o Mini Quinjet dos Vingadores para voar pelos hubs.'],
          ['vantagens', 'Fast Build (Tijolo Vermelho)', '5MZ73E', 'Acelera muito a velocidade de construção de objetos LEGO.'],
          ['vantagens', 'Minikit Detector (Tijolo Vermelho)', 'JYJAFX', 'Mostra indicadores na tela apontando para Minikits escondidos.']
        ]
      },
      {
        id: 'lego-sw-tfa',
        title: 'LEGO Star Wars: The Force Awakens',
        year: 2016,
        cover: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/438640/library_600x900.jpg',
        coverFallback: 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/438640/header.jpg',
        howTo: 'Pause o jogo a qualquer momento, vá em "Extras" e selecione "Enter Code" (Inserir Código). Alguns personagens podem precisar ser comprados com Studs após o desbloqueio.',
        note: 'Existem 31 códigos de personagens (incluindo o código especial 3RRVAV / BA3MV3 para FN-2187 sem capacete). Não existem códigos de naves ou Tijolos Vermelhos neste título.',
        items: [
          ['personagens', 'B-U4D', 'QLLJXD', 'Aceita missões da Resistência, atravessa áreas tóxicas e atravessa áreas frias.'],
          ['personagens', 'Caluan Ematt', '26F2CF', 'Usa terminais da Resistência, escaneia objetos ocultos e acerta alvos LEGO.'],
          ['personagens', 'Chief Petty Officer Unamo', '2DZXDM', 'Aceita missões da Primeira Ordem, usa terminais da Primeira Ordem e escaneia objetos ocultos.'],
          ['personagens', 'Crokind Shand', 'BQPKPA', 'Usa missões de caçador de recompensas, objetos de agilidade e escala paredes LEGO.'],
          ['personagens', 'Dasha Promenti', 'BJZA6F', 'Aceita missões de catador, usa objetos de agilidade e escala paredes LEGO.'],
          ['personagens', 'FN-2112', '4T3UNK', 'Aceita missões da Primeira Ordem, usa terminais da Primeira Ordem e atira em alvos LEGO.'],
          ['personagens', 'FN-2187 (Sem Capacete)', '3RRVAV', 'Desbloqueia Finn em seu uniforme de Stormtrooper FN-2187 sem capacete. (Código alternativo: BA3MV3)'],
          ['personagens', 'FN-2187 (Sem Capacete - Alt)', 'BA3MV3', 'Código alternativo para desbloquear FN-2187 sem capacete.'],
          ['personagens', 'Flametrooper', 'LRYUBB', 'Aceita missões da Primeira Ordem, destrói peças LEGO douradas e usa terminais da Primeira Ordem.'],
          ['personagens', 'Goss Toowers', 'QZTZX9', 'Aceita missões da Resistência, usa terminais da Resistência e atira em alvos LEGO.'],
          ['personagens', 'GTAW-74 "Geetaw"', '2YU4NX', 'Atravessa áreas tóxicas e áreas extremamente frias sem sofrer dano.'],
          ['personagens', 'Guavian Security Soldier', 'C73CNV', 'Destrói peças LEGO prateadas, atira em alvos e puxa ganchos LEGO.'],
          ['personagens', 'Hobin Carsamba', 'E889GQ', 'Desbloqueia o personagem Hobin Carsamba para usar no Modo Jogo Livre.'],
          ['personagens', 'Hoogenz', 'V3H6RU', 'Aceita missões de catador, atravessa áreas tóxicas e atira em alvos LEGO.'],
          ['personagens', 'Jessika Pava', 'SBUSCW', 'Puxa ganchos LEGO, usa objetos de agilidade e escala paredes LEGO.'],
          ['personagens', 'Kaydel Ko Connix', '9FJKF4', 'Aceita missões da Resistência, usa terminais da Resistência e escaneia objetos ocultos.'],
          ['personagens', 'Korr Sella', 'NGSEKH', 'Aceita missões da Resistência, usa terminais da Resistência e atira em alvos LEGO.'],
          ['personagens', 'Lieutenant Bastian', 'XQZ7C6', 'Aceita missões da Resistência, atravessa áreas tóxicas e puxa ganchos LEGO.'],
          ['personagens', 'Major Brance', 'Q8KRC6', 'Aceita missões da Resistência, usa terminais da Resistência e comanda tropas.'],
          ['personagens', 'Mi\'no Teest', 'GBE8ZC', 'Atira em alvos LEGO e puxa ganchos LEGO.'],
          ['personagens', 'Monn Tatth', 'A5JR9V', 'Aceita missões de catador, escaneia objetos ocultos e puxa ganchos LEGO.'],
          ['personagens', 'Nien Nunb', 'P8KXSA', 'Aceita missões da Resistência, usa terminais da Resistência e atira em alvos LEGO.'],
          ['personagens', 'Officer Sumistu', 'GVNBWB', 'Aceita missões da Primeira Ordem, usa terminais da Primeira Ordem e escaneia objetos ocultos.'],
          ['personagens', 'Oskus Stooratt', 'K6JXJT', 'Destrói peças LEGO prateadas e atira em alvos LEGO.'],
          ['personagens', 'Quinar', 'A4EHFJ', 'Aceita missões de catador, usa alças de força e atravessa áreas frias.'],
          ['personagens', 'R-3PO', 'BEMT2T', 'Aceita missões de tradução, atravessa áreas tóxicas e atravessa áreas frias.'],
          ['personagens', 'R2-Q5', 'VVVSEA', 'Usa terminais astromecânicos, atravessa áreas tóxicas e atravessa áreas frias.'],
          ['personagens', 'Snap Wexley', 'HTN3RD', 'Aceita missões da Resistência, usa terminais da Resistência e puxa ganchos LEGO.'],
          ['personagens', 'Special Forces TIE Pilot', '59J67X', 'Aceita missões da Primeira Ordem, usa terminais da Primeira Ordem e puxa ganchos LEGO.'],
          ['personagens', 'Teedo', 'CP6ETU', 'Aceita missões de catador, encaixa em soquetes de bastão e usa escotilhas de acesso.'],
          ['personagens', 'Trentus Savay', '638FNX', 'Aceita missões da Primeira Ordem, usa terminais da Primeira Ordem e puxa ganchos LEGO.'],
          ['personagens', 'Unkar Thug', 'YABPYU', 'Aceita missões de catador, usa alças de força e atira em alvos LEGO.'],
          ['personagens', 'Wollivan', 'J3GMHE', 'Usa escotilhas de acesso pequenas e atira em alvos LEGO.']
        ]
      }
    ];

    const APP_STATE_KEY = 'lego_ps3_app_state_v1';
    let selectedGameId = GAMES_DATA[0].id;
    let activeCategory = 'all';
    let searchQuery = '';
    let searchScope = 'game';
    let menuFilter = '';
    let usedCodes = {};
    let pendingRestoreScrollY = 0;

    try {
      const saved = localStorage.getItem('lego_ps3_used_codes_v1');
      if (saved) usedCodes = JSON.parse(saved);
    } catch (e) {
      usedCodes = {};
    }

    try {
      const rawState = localStorage.getItem(APP_STATE_KEY);
      if (rawState) {
        const parsed = JSON.parse(rawState);
        if (parsed && typeof parsed === 'object') {
          if (parsed.selectedGameId === 'all' || GAMES_DATA.some(g => g.id === parsed.selectedGameId)) {
            selectedGameId = parsed.selectedGameId;
          }
          if (parsed.activeCategory === 'all' || CATEGORIES.some(c => c.id === parsed.activeCategory)) {
            activeCategory = parsed.activeCategory;
          }
          if (typeof parsed.searchQuery === 'string') {
            searchQuery = parsed.searchQuery;
          }
          if (parsed.searchScope === 'all' || parsed.searchScope === 'game') {
            searchScope = parsed.searchScope;
          }
          if (typeof parsed.menuFilter === 'string') {
            menuFilter = parsed.menuFilter;
          }
          if (typeof parsed.scrollY === 'number' && parsed.scrollY > 0) {
            pendingRestoreScrollY = parsed.scrollY;
          }
        }
      }
    } catch (e) {}

    function saveAppState() {
      try {
        const state = {
          selectedGameId,
          activeCategory,
          searchQuery,
          searchScope,
          menuFilter,
          scrollY: Math.max(0, Math.round(window.scrollY || window.pageYOffset || 0)),
          updatedAt: Date.now()
        };
        localStorage.setItem(APP_STATE_KEY, JSON.stringify(state));
      } catch (e) {}
    }

    function saveUsedCodes() {
      try {
        localStorage.setItem('lego_ps3_used_codes_v1', JSON.stringify(usedCodes));
      } catch (e) {}
    }

    function escapeHtml(str) {
      return String(str)
        .replace(/&/g, '&amp;')
        .replace(/</g, '&lt;')
        .replace(/>/g, '&gt;')
        .replace(/"/g, '&quot;')
        .replace(/'/g, '&#39;');
    }

    let toastTimer = null;
    function showToast(msg) {
      const toast = document.getElementById('toast');
      const toastMsg = document.getElementById('toastMsg');
      toastMsg.textContent = msg;
      toast.classList.remove('opacity-0', 'translate-y-2');
      toast.classList.add('opacity-100', 'translate-y-0');
      if (toastTimer) clearTimeout(toastTimer);
      toastTimer = setTimeout(() => {
        toast.classList.add('opacity-0', 'translate-y-2');
        toast.classList.remove('opacity-100', 'translate-y-0');
      }, 1800);
    }

    function copyCode(code) {
      if (navigator.clipboard && navigator.clipboard.writeText) {
        navigator.clipboard.writeText(code).then(() => {
          showToast('Código ' + code + ' copiado!');
        }).catch(() => fallbackCopy(code));
      } else {
        fallbackCopy(code);
      }
    }

    function fallbackCopy(code) {
      const ta = document.createElement('textarea');
      ta.value = code;
      ta.style.position = 'fixed';
      ta.style.left = '-9999px';
      document.body.appendChild(ta);
      ta.select();
      try {
        document.execCommand('copy');
        showToast('Código ' + code + ' copiado!');
      } catch (e) {
        showToast('Código: ' + code);
      }
      document.body.removeChild(ta);
    }

    function renderGameMenu() {
      const listEl = document.getElementById('gameMenuList');
      const q = menuFilter.trim().toLowerCase();
      const filtered = GAMES_DATA.filter(g => !q || g.title.toLowerCase().includes(q) || String(g.year).includes(q));

      if (filtered.length === 0) {
        listEl.innerHTML = '<div class="p-4 text-xs text-slate-500 text-center">Nenhum jogo encontrado.</div>';
        return;
      }

      const totalCodes = GAMES_DATA.reduce((acc, g) => acc + (g.id === 'lego-rock-band' ? 0 : g.items.length), 0);
      const isAllSelected = selectedGameId === 'all' || searchScope === 'all';
      const todosBtn = !q ? `
        <button type="button" data-game-id="all" class="game-menu-btn w-full text-left px-3 py-2.5 rounded-xl border transition flex items-center justify-between gap-2 mb-1 ${isAllSelected ? 'bg-amber-400/20 border-amber-400 text-white shadow-sm' : 'bg-slate-800/50 border-slate-700/70 text-slate-200 hover:bg-slate-800 hover:text-white'}">
          <div class="min-w-0 flex items-center gap-2">
            <span class="text-lg leading-none">📚</span>
            <div class="min-w-0">
              <div class="text-sm font-extrabold leading-snug">Todos os Jogos</div>
              <div class="text-[11px] ${isAllSelected ? 'text-amber-300' : 'text-slate-400'}">Ordem cronológica (2007–2016)</div>
            </div>
          </div>
          <span class="shrink-0 px-2 py-0.5 text-[11px] font-bold rounded-full ${isAllSelected ? 'bg-amber-400 text-slate-950' : 'bg-slate-800 text-slate-300'}">${totalCodes}</span>
        </button>
      ` : '';

      listEl.innerHTML = todosBtn + filtered.map((game) => {
        const idx = GAMES_DATA.findIndex(x => x.id === game.id) + 1;
        const isSelected = game.id === selectedGameId && searchScope === 'game';
        const count = game.id === 'lego-rock-band' ? 'Info' : game.items.length;
        return `
          <button type="button" data-game-id="${game.id}" class="game-menu-btn w-full text-left px-3 py-2.5 rounded-xl border transition flex items-start justify-between gap-2 ${isSelected ? 'bg-amber-400/15 border-amber-400/50 text-white' : 'bg-transparent border-transparent text-slate-300 hover:bg-slate-800/80 hover:text-white'}">
            <div class="min-w-0">
              <div class="text-xs font-bold ${isSelected ? 'text-amber-300' : 'text-slate-500'}">#${String(idx).padStart(2, '0')} • ${game.year}</div>
              <div class="text-sm font-semibold leading-snug break-words">${escapeHtml(game.title)}</div>
            </div>
            <span class="shrink-0 mt-0.5 px-2 py-0.5 text-[11px] font-bold rounded-full ${isSelected ? 'bg-amber-400 text-slate-950' : 'bg-slate-800 text-slate-400'}">${count}</span>
          </button>
        `;
      }).join('');

      document.getElementById('globalStatsBadge').textContent = `${GAMES_DATA.length} jogos • ${totalCodes} códigos`;
      updateMenuUsedBadge();
    }

    function updateMenuUsedBadge() {
      const badge = document.getElementById('menuUsedBadge');
      if (!badge) return;
      let total = 0;
      let used = 0;
      GAMES_DATA.forEach(g => {
        if (g.id === 'lego-rock-band') return;
        g.items.forEach(item => {
          total++;
          const key = g.id + '::' + item[2] + '::' + item[1];
          if (usedCodes[key]) used++;
        });
      });
      const pct = total > 0 ? Math.round((used / total) * 100) : 0;
      badge.textContent = `${used}/${total} usados (${pct}%)`;
    }

    function renderCategoryFilters(itemsToCount) {
      const bar = document.getElementById('categoryFilterBar');
      const counts = { all: itemsToCount.length, personagens: 0, veiculos: 0, voadores: 0, barcos: 0, vantagens: 0, extras: 0 };
      itemsToCount.forEach(item => {
        if (counts[item[0]] !== undefined) counts[item[0]]++;
      });

      const allBtn = `
        <button type="button" data-cat="all" class="cat-filter-btn px-3 py-1.5 rounded-xl text-xs font-bold border transition flex items-center gap-1.5 ${activeCategory === 'all' ? 'bg-white text-slate-950 border-white' : 'bg-slate-800/90 text-slate-300 border-slate-700 hover:bg-slate-700'}">
          <span>🧱</span>
          <span>Todas</span>
          <span class="px-1.5 py-0.2 rounded-full text-[11px] ${activeCategory === 'all' ? 'bg-slate-900/15 text-slate-950' : 'bg-slate-950/60 text-slate-400'}">${counts.all}</span>
        </button>
      `;

      const catBtns = CATEGORIES.map(cat => {
        const isActive = activeCategory === cat.id;
        return `
          <button type="button" data-cat="${cat.id}" class="cat-filter-btn px-3 py-1.5 rounded-xl text-xs font-bold border transition flex items-center gap-1.5 ${isActive ? 'bg-amber-400 text-slate-950 border-amber-400' : 'bg-slate-800/90 text-slate-300 border-slate-700 hover:bg-slate-700'}">
            <span>${cat.emoji}</span>
            <span>${cat.label}</span>
            <span class="px-1.5 py-0.2 rounded-full text-[11px] ${isActive ? 'bg-slate-950/15 text-slate-950' : 'bg-slate-950/60 text-slate-400'}">${counts[cat.id]}</span>
          </button>
        `;
      }).join('');

      bar.innerHTML = allBtn + catBtns;
    }

    let renderJobId = 0;
    let renderRafId = null;

    function buildChronoGameBlock(game, idx, gameMatched) {
      const catSectionsHtml = CATEGORIES
        .filter(cat => activeCategory === 'all' || activeCategory === cat.id)
        .map(cat => {
          const catItems = gameMatched.filter(item => item[0] === cat.id).map(item => ({ game, item }));
          if (catItems.length === 0) return '';
          return renderCategorySection(cat, catItems, false);
        }).join('');

      return `
        <div class="chrono-game-block space-y-4 pt-2" id="chronological-${game.id}">
          <div class="bg-gradient-to-r from-amber-400/15 via-slate-900 to-slate-900 border border-amber-400/40 rounded-2xl p-4 sm:p-5 flex flex-wrap sm:flex-nowrap items-center justify-between gap-4">
            <div class="flex items-center gap-3.5 sm:gap-4 min-w-0">
              ${renderCoverThumb(game, 'w-16 sm:w-20')}
              <div class="min-w-0">
                <div class="text-xs font-extrabold uppercase tracking-wider text-amber-400">Jogo #${String(idx + 1).padStart(2, '0')} • Lançamento: ${game.year}</div>
                <h3 class="text-lg sm:text-2xl font-extrabold text-white mt-0.5">${escapeHtml(game.title)}</h3>
                <p class="text-xs text-slate-300 mt-1">🕹️ ${escapeHtml(game.howTo)}</p>
              </div>
            </div>
            <span class="px-3 py-1 rounded-full bg-amber-400 text-slate-950 text-xs font-extrabold shrink-0">${game.id === 'lego-rock-band' ? 'Sem códigos' : gameMatched.length + ' códigos'}</span>
          </div>
          <div class="space-y-4">
            ${catSectionsHtml}
          </div>
        </div>
      `;
    }

    function renderMainContent() {
      const currentJob = ++renderJobId;
      if (renderRafId !== null) {
        cancelAnimationFrame(renderRafId);
        renderRafId = null;
      }

      const headerEl = document.getElementById('gameHeaderCard');
      const containerEl = document.getElementById('codesContainer');
      const q = searchQuery.trim().toLowerCase();

      if (searchScope === 'all' || selectedGameId === 'all') {
        const allItemsWithGame = [];
        GAMES_DATA.forEach(g => {
          g.items.forEach(item => {
            allItemsWithGame.push({ game: g, item });
          });
        });

        const matchedByQuery = allItemsWithGame.filter(({ game, item }) => {
          if (!q) return true;
          return (
            item[1].toLowerCase().includes(q) ||
            item[2].toLowerCase().includes(q) ||
            item[3].toLowerCase().includes(q) ||
            game.title.toLowerCase().includes(q) ||
            String(game.year).includes(q)
          );
        });

        renderCategoryFilters(matchedByQuery.map(x => x.item));

        headerEl.innerHTML = `
          <div class="flex flex-wrap items-center justify-between gap-2">
            <div>
              <span class="text-xs font-bold uppercase tracking-wider text-amber-400">📚 Ordem Cronológica • 2007 → 2016</span>
              <h2 class="text-xl sm:text-2xl font-extrabold text-white">Todos os 19 Jogos LEGO de PlayStation 3</h2>
            </div>
            <span class="px-3 py-1 rounded-full bg-amber-400/15 border border-amber-400/30 text-amber-300 text-xs font-bold">${matchedByQuery.length} itens exibidos</span>
          </div>
          <p class="text-sm text-slate-300">Role para baixo para navegar por todos os 19 jogos em ordem de lançamento, com o nome de cada jogo, suas instruções e todos os códigos identificados pelo emoji da categoria.</p>
        `;

        const matchedGames = [];
        GAMES_DATA.forEach((game, idx) => {
          const gameMatched = game.items.filter(item => {
            const matchesQuery = !q || (
              item[1].toLowerCase().includes(q) ||
              item[2].toLowerCase().includes(q) ||
              item[3].toLowerCase().includes(q) ||
              game.title.toLowerCase().includes(q) ||
              String(game.year).includes(q)
            );
            const matchesCat = activeCategory === 'all' || item[0] === activeCategory;
            return matchesQuery && matchesCat;
          });
          if (gameMatched.length > 0) {
            matchedGames.push({ game, idx, gameMatched });
          }
        });

        if (matchedGames.length === 0) {
          containerEl.innerHTML = '<div class="bg-slate-900 border border-slate-800 rounded-2xl p-8 text-center text-slate-400 text-sm">Nenhum código encontrado para essa busca/categoria.</div>';
          return;
        }

        const INITIAL_BATCH = 2;
        const CHUNK_SIZE = 2;
        const initialHtml = matchedGames
          .slice(0, INITIAL_BATCH)
          .map(entry => buildChronoGameBlock(entry.game, entry.idx, entry.gameMatched))
          .join('');
        containerEl.innerHTML = initialHtml;

        let cursor = INITIAL_BATCH;
        function renderNextBatch() {
          if (currentJob !== renderJobId) {
            renderRafId = null;
            return;
          }
          if (cursor >= matchedGames.length) {
            renderRafId = null;
            return;
          }
          const slice = matchedGames.slice(cursor, cursor + CHUNK_SIZE);
          cursor += slice.length;
          const chunkHtml = slice
            .map(entry => buildChronoGameBlock(entry.game, entry.idx, entry.gameMatched))
            .join('');
          containerEl.insertAdjacentHTML('beforeend', chunkHtml);
          if (cursor < matchedGames.length) {
            renderRafId = requestAnimationFrame(renderNextBatch);
          } else {
            renderRafId = null;
            if (pendingRestoreScrollY > 0) {
              const targetY = pendingRestoreScrollY;
              pendingRestoreScrollY = 0;
              requestAnimationFrame(() => window.scrollTo(0, targetY));
            }
          }
        }

        if (cursor < matchedGames.length) {
          renderRafId = requestAnimationFrame(renderNextBatch);
        } else if (pendingRestoreScrollY > 0) {
          const targetY = pendingRestoreScrollY;
          pendingRestoreScrollY = 0;
          requestAnimationFrame(() => window.scrollTo(0, targetY));
        }
        return;
      }

      const game = GAMES_DATA.find(g => g.id === selectedGameId) || GAMES_DATA[0];
      const matchedByQuery = game.items.filter(item => {
        if (!q) return true;
        return (
          item[1].toLowerCase().includes(q) ||
          item[2].toLowerCase().includes(q) ||
          item[3].toLowerCase().includes(q)
        );
      });

      renderCategoryFilters(matchedByQuery);

      const gameIndex = GAMES_DATA.findIndex(g => g.id === game.id) + 1;
      headerEl.innerHTML = `
        <div class="flex flex-col sm:flex-row items-start gap-4 sm:gap-5">
          ${renderCoverThumb(game, 'w-28 sm:w-36 mx-auto sm:mx-0')}
          <div class="flex-1 min-w-0 w-full space-y-3">
            <div class="flex flex-wrap items-start justify-between gap-3">
              <div>
                <div class="flex items-center gap-2 text-xs font-bold text-amber-400 uppercase tracking-wider">
                  <span>Jogo #${String(gameIndex).padStart(2, '0')} de 19</span>
                  <span>•</span>
                  <span>${game.year}</span>
                </div>
                <h2 class="text-xl sm:text-2xl font-extrabold text-white mt-0.5">${escapeHtml(game.title)}</h2>
              </div>
              <div class="flex items-center gap-2">
                <span class="px-3 py-1 rounded-full bg-slate-800 border border-slate-700 text-slate-200 text-xs font-bold">${game.id === 'lego-rock-band' ? 'Sem códigos digitáveis' : game.items.length + ' códigos'}</span>
              </div>
            </div>
            <div class="bg-slate-950/70 border border-slate-800 rounded-xl p-3.5 text-sm text-slate-200 space-y-1.5">
              <div class="font-bold text-amber-300 text-xs uppercase tracking-wider">🕹️ Como inserir códigos no PS3</div>
              <p class="text-slate-300 leading-relaxed">${escapeHtml(game.howTo)}</p>
              ${game.note ? `<p class="text-xs text-slate-400 pt-1 border-t border-slate-800/80">💡 ${escapeHtml(game.note)}</p>` : ''}
            </div>
          </div>
        </div>
      `;

      const finalItems = matchedByQuery
        .filter(item => activeCategory === 'all' || item[0] === activeCategory)
        .map(item => ({ game, item }));

      if (finalItems.length === 0) {
        containerEl.innerHTML = '<div class="bg-slate-900 border border-slate-800 rounded-2xl p-8 text-center text-slate-400 text-sm">Nenhum código nesta categoria para este jogo ou para o termo buscado.</div>';
        return;
      }

      containerEl.innerHTML = CATEGORIES
        .filter(cat => activeCategory === 'all' || activeCategory === cat.id)
        .map(cat => {
          const catItems = finalItems.filter(x => x.item[0] === cat.id);
          if (catItems.length === 0) return '';
          return renderCategorySection(cat, catItems, false);
        }).join('');

      if (pendingRestoreScrollY > 0) {
        const targetY = pendingRestoreScrollY;
        pendingRestoreScrollY = 0;
        requestAnimationFrame(() => window.scrollTo(0, targetY));
      }
    }

    function renderCoverThumb(game, widthClasses) {
      if (!game.cover) return '';
      return `
        <button type="button" onclick="openCoverModal('${game.id}')" oncontextmenu="return false;" title="Ampliar capa de ${escapeHtml(game.title)}" class="cover-protected relative ${widthClasses} aspect-[2/3] shrink-0 rounded-xl overflow-hidden border border-slate-700/80 bg-slate-950 shadow-xl shadow-black/50 hover:border-amber-400/70 transition-colors focus:outline-none focus:ring-2 focus:ring-amber-400">
          <img
            src="${game.cover}"
            data-fallback="${game.coverFallback || ''}"
            alt="Capa oficial de ${escapeHtml(game.title)}"
            loading="lazy"
            draggable="false"
            referrerpolicy="no-referrer"
            onerror="handleCoverError(this)"
            class="w-full h-full object-cover pointer-events-none select-none"
          />
          <span class="absolute inset-0 z-10" aria-hidden="true"></span>
        </button>
      `;
    }

    async function handleCoverError(img) {
      if (!img.dataset.triedIdb && typeof window.resolveOfflineCachedImg === 'function') {
        img.dataset.triedIdb = '1';
        const restored = await window.resolveOfflineCachedImg(img);
        if (restored) return;
      }
      const fb = img.dataset.fallback;
      if (fb && img.src !== fb) {
        img.dataset.fallback = '';
        img.src = fb;
        return;
      }
      const btn = img.closest('button');
      if (btn) btn.style.display = 'none';
    }

    function openCoverModal(gameId) {
      const game = GAMES_DATA.find(g => g.id === gameId);
      if (!game || !game.cover) return;
      const modal = document.getElementById('coverModal');
      const img = document.getElementById('coverModalImg');
      const titleEl = document.getElementById('coverModalTitle');
      const yearEl = document.getElementById('coverModalYear');
      delete img.dataset.triedIdb;
      img.dataset.fallback = game.coverFallback || '';
      img.src = game.cover;
      img.alt = 'Capa oficial de ' + game.title;
      titleEl.textContent = game.title;
      yearEl.textContent = String(game.year);
      modal.classList.remove('hidden');
      modal.classList.add('flex');
    }

    function closeCoverModal() {
      const modal = document.getElementById('coverModal');
      modal.classList.add('hidden');
      modal.classList.remove('flex');
    }

    document.addEventListener('keydown', (e) => {
      if (e.key === 'Escape') closeCoverModal();
    });

    function renderCategorySection(cat, wrappedItems, showGameTag) {
      return `
        <section class="bg-slate-900/90 border ${cat.borderClass} rounded-2xl overflow-hidden shadow-lg shadow-black/20">
          <div class="px-5 py-3.5 bg-gradient-to-r ${cat.headerBg} border-b border-slate-800 flex items-center justify-between gap-2">
            <div class="flex items-center gap-2.5">
              <span class="text-2xl leading-none" aria-hidden="true">${cat.emoji}</span>
              <h3 class="text-base sm:text-lg font-extrabold text-white">${cat.label}</h3>
            </div>
            <span class="px-2.5 py-0.5 rounded-full text-xs font-bold border ${cat.badgeClass}">${wrappedItems.length}</span>
          </div>
          <div class="p-4 grid grid-cols-1 md:grid-cols-2 gap-3">
            ${wrappedItems.map(({ game, item }) => {
              const [, name, code, desc] = item;
              const key = game.id + '::' + code + '::' + name;
              const isChecked = !!usedCodes[key];
              return `
                <article class="code-card rounded-xl p-3.5 border transition flex flex-col justify-between gap-2.5 ${isChecked ? 'bg-emerald-950/20 border-emerald-500/40' : 'bg-slate-950/70 border-slate-800 hover:border-slate-700'}">
                  <div class="flex items-start justify-between gap-2">
                    <div class="min-w-0">
                      ${showGameTag ? `<div class="text-[11px] font-bold text-amber-400 mb-0.5 truncate">${escapeHtml(game.title)}</div>` : ''}
                      <div class="flex items-center gap-1.5 flex-wrap">
                        <span class="text-base leading-none" aria-hidden="true">${cat.emoji}</span>
                        <h4 class="font-bold text-slate-100 text-sm sm:text-base leading-snug ${isChecked ? 'line-through text-slate-400' : ''}">${escapeHtml(name)}</h4>
                        <span class="px-2 py-0.5 rounded-full text-[10px] font-bold border ${cat.badgeClass}">${cat.emoji} ${cat.label}</span>
                      </div>
                    </div>
                    <label class="inline-flex items-center gap-1.5 text-xs text-slate-400 cursor-pointer shrink-0 select-none" title="Marcar como já usado">
                      <input type="checkbox" data-used-key="${escapeHtml(key)}" class="used-checkbox w-4 h-4 rounded accent-emerald-500 cursor-pointer" ${isChecked ? 'checked' : ''} />
                      <span class="hidden sm:inline">Usado</span>
                    </label>
                  </div>

                  <p class="text-xs sm:text-sm text-slate-300 leading-relaxed">${escapeHtml(desc)}</p>

                  <div class="flex items-center justify-between gap-2 pt-1 border-t border-slate-800/80">
                    <code class="font-mono-code text-sm sm:text-base font-bold tracking-wider px-2.5 py-1 rounded-lg bg-slate-900 border border-slate-700 text-amber-300 select-all">${escapeHtml(code)}</code>
                    <button type="button" data-copy-code="${escapeHtml(code)}" class="copy-code-btn px-3 py-1.5 rounded-lg bg-slate-800 hover:bg-amber-400 hover:text-slate-950 text-slate-200 text-xs font-bold border border-slate-700 transition">📋 Copiar</button>
                  </div>
                </article>
              `;
            }).join('')}
          </div>
        </section>
      `;
    }

    const sidebarEl = document.getElementById('sidebar');
    const backdropEl = document.getElementById('mobileBackdrop');

    function isMenuOpen() {
      return !sidebarEl.classList.contains('-translate-x-full');
    }

    function closeMobileMenu() {
      sidebarEl.style.transition = '';
      sidebarEl.style.transform = '';
      backdropEl.style.opacity = '';
      sidebarEl.classList.add('-translate-x-full');
      backdropEl.classList.add('hidden');
    }

    function openMobileMenu() {
      sidebarEl.style.transition = '';
      sidebarEl.style.transform = '';
      backdropEl.style.opacity = '';
      sidebarEl.classList.remove('-translate-x-full');
      backdropEl.classList.remove('hidden');
    }

    document.getElementById('mobileMenuBtn').addEventListener('click', openMobileMenu);
    document.getElementById('closeMobileMenuBtn').addEventListener('click', closeMobileMenu);
    backdropEl.addEventListener('click', closeMobileMenu);

    (function setupTouchSwipeMenu() {
      let startX = 0;
      let startY = 0;
      let startTime = 0;
      let dragging = false;
      let directionLocked = false;
      let opening = false;
      let sidebarWidth = 320;

      document.addEventListener('touchstart', (e) => {
        if (window.innerWidth >= 1024 || e.touches.length !== 1) return;
        const touch = e.touches[0];
        const open = isMenuOpen();
        if (!open && touch.clientX > 50) return;

        startX = touch.clientX;
        startY = touch.clientY;
        startTime = Date.now();
        opening = !open;
        dragging = true;
        directionLocked = false;
        sidebarWidth = sidebarEl.offsetWidth || 320;
      }, { passive: true });

      document.addEventListener('touchmove', (e) => {
        if (!dragging || e.touches.length !== 1) return;
        const touch = e.touches[0];
        const dx = touch.clientX - startX;
        const dy = touch.clientY - startY;

        if (!directionLocked) {
          if (Math.abs(dy) > Math.abs(dx) && Math.abs(dy) > 8) {
            dragging = false;
            return;
          }
          if (Math.abs(dx) > 10) {
            directionLocked = true;
            sidebarEl.style.transition = 'none';
            if (opening) {
              backdropEl.classList.remove('hidden');
            }
          } else {
            return;
          }
        }

        if (e.cancelable) e.preventDefault();

        if (opening) {
          const offset = Math.min(0, Math.max(-sidebarWidth, -sidebarWidth + Math.max(0, dx)));
          const progress = 1 + offset / sidebarWidth;
          sidebarEl.style.transform = `translateX(${offset}px)`;
          backdropEl.style.opacity = String(progress);
        } else {
          const offset = Math.max(-sidebarWidth, Math.min(0, dx));
          const progress = 1 + offset / sidebarWidth;
          sidebarEl.style.transform = `translateX(${offset}px)`;
          backdropEl.style.opacity = String(progress);
        }
      }, { passive: false });

      function finishDrag(e) {
        if (!dragging) return;
        dragging = false;
        if (!directionLocked) return;

        const touch = (e.changedTouches && e.changedTouches[0]) || null;
        const dx = touch ? touch.clientX - startX : 0;
        const elapsed = Math.max(1, Date.now() - startTime);
        const fastFlick = Math.abs(dx) > 35 && elapsed < 260;

        if (opening) {
          if (dx > sidebarWidth * 0.28 || (fastFlick && dx > 0)) {
            openMobileMenu();
          } else {
            closeMobileMenu();
          }
        } else {
          if (dx < -sidebarWidth * 0.28 || (fastFlick && dx < 0)) {
            closeMobileMenu();
          } else {
            openMobileMenu();
          }
        }
      }

      document.addEventListener('touchend', finishDrag, { passive: true });
      document.addEventListener('touchcancel', () => {
        if (!dragging) return;
        dragging = false;
        if (directionLocked) {
          if (opening) closeMobileMenu();
          else openMobileMenu();
        }
      }, { passive: true });
    })();

    const gameFilterInput = document.getElementById('gameFilterInput');
    gameFilterInput.value = menuFilter;
    gameFilterInput.addEventListener('input', (e) => {
      menuFilter = e.target.value;
      renderGameMenu();
      saveAppState();
    });

    document.getElementById('gameMenuList').addEventListener('click', (e) => {
      const btn = e.target.closest('.game-menu-btn');
      if (!btn) return;
      const clickedId = btn.getAttribute('data-game-id');
      selectedGameId = clickedId;
      searchScope = clickedId === 'all' ? 'all' : 'game';
      pendingRestoreScrollY = 0;
      if ('serviceWorker' in navigator && location.protocol.startsWith('http')) {
      navigator.serviceWorker.register('./sw.js').catch(() => {});
    }
    updateScopeButtons();
      renderGameMenu();
      renderMainContent();
      closeMobileMenu();
      window.scrollTo({ top: 0, behavior: 'smooth' });
      saveAppState();
    });

    document.getElementById('categoryFilterBar').addEventListener('click', (e) => {
      const btn = e.target.closest('.cat-filter-btn');
      if (!btn) return;
      activeCategory = btn.getAttribute('data-cat');
      pendingRestoreScrollY = 0;
      renderMainContent();
      saveAppState();
    });

    const codeSearchInput = document.getElementById('codeSearchInput');
    const clearSearchBtn = document.getElementById('clearSearchBtn');
    codeSearchInput.value = searchQuery;
    clearSearchBtn.classList.toggle('hidden', !searchQuery);
    let searchDebounceTimer = null;
    codeSearchInput.addEventListener('input', (e) => {
      searchQuery = e.target.value;
      clearSearchBtn.classList.toggle('hidden', !searchQuery);
      clearTimeout(searchDebounceTimer);
      searchDebounceTimer = setTimeout(() => {
        pendingRestoreScrollY = 0;
        renderMainContent();
        saveAppState();
      }, 110);
    });

    clearSearchBtn.addEventListener('click', () => {
      searchQuery = '';
      codeSearchInput.value = '';
      clearSearchBtn.classList.add('hidden');
      pendingRestoreScrollY = 0;
      renderMainContent();
      saveAppState();
    });

    function updateScopeButtons() {
      const gBtn = document.getElementById('scopeGameBtn');
      const aBtn = document.getElementById('scopeAllBtn');
      if (searchScope === 'game') {
        gBtn.className = 'px-3 py-2 text-xs font-semibold rounded-xl border transition bg-amber-400 text-slate-950 border-amber-400';
        aBtn.className = 'px-3 py-2 text-xs font-semibold rounded-xl border transition bg-slate-800 text-slate-300 border-slate-700 hover:bg-slate-700';
      } else {
        aBtn.className = 'px-3 py-2 text-xs font-semibold rounded-xl border transition bg-amber-400 text-slate-950 border-amber-400';
        gBtn.className = 'px-3 py-2 text-xs font-semibold rounded-xl border transition bg-slate-800 text-slate-300 border-slate-700 hover:bg-slate-700';
      }
    }

    document.getElementById('scopeGameBtn').addEventListener('click', () => {
      if (selectedGameId === 'all') selectedGameId = GAMES_DATA[0].id;
      searchScope = 'game';
      pendingRestoreScrollY = 0;
      updateScopeButtons();
      renderGameMenu();
      renderMainContent();
      saveAppState();
    });

    document.getElementById('scopeAllBtn').addEventListener('click', () => {
      searchScope = 'all';
      pendingRestoreScrollY = 0;
      updateScopeButtons();
      renderGameMenu();
      renderMainContent();
      saveAppState();
    });

    document.getElementById('codesContainer').addEventListener('click', (e) => {
      const copyBtn = e.target.closest('.copy-code-btn');
      if (copyBtn) {
        copyCode(copyBtn.getAttribute('data-copy-code'));
      }
    });

    document.getElementById('codesContainer').addEventListener('change', (e) => {
      if (e.target.classList.contains('used-checkbox')) {
        const key = e.target.getAttribute('data-used-key');
        const checked = e.target.checked;
        if (checked) {
          usedCodes[key] = true;
        } else {
          delete usedCodes[key];
        }
        saveUsedCodes();
        updateMenuUsedBadge();
        const card = e.target.closest('article');
        if (card) {
          card.classList.toggle('bg-emerald-950/20', checked);
          card.classList.toggle('border-emerald-500/40', checked);
          card.classList.toggle('bg-slate-950/70', !checked);
          card.classList.toggle('border-slate-800', !checked);
          card.classList.toggle('hover:border-slate-700', !checked);
          const title = card.querySelector('h4');
          if (title) {
            title.classList.toggle('line-through', checked);
            title.classList.toggle('text-slate-400', checked);
          }
        }
      }
    });

    let scrollSaveTimer = null;
    window.addEventListener('scroll', () => {
      clearTimeout(scrollSaveTimer);
      scrollSaveTimer = setTimeout(() => saveAppState(), 200);
    }, { passive: true });

    document.addEventListener('visibilitychange', () => {
      if (document.visibilityState === 'hidden') {
        saveUsedCodes();
        saveAppState();
      }
    });

    window.addEventListener('pagehide', () => {
      saveUsedCodes();
      saveAppState();
    });

    window.addEventListener('beforeunload', () => {
      saveUsedCodes();
      saveAppState();
    });

    let deferredInstallPrompt = null;
    window.addEventListener('beforeinstallprompt', (e) => {
      e.preventDefault();
      deferredInstallPrompt = e;
    });

    function closePwaModal() {
      const m = document.getElementById('pwaInstallModal');
      if (m) {
        m.classList.add('hidden');
        m.classList.remove('flex');
      }
    }

    const installPwaBtn = document.getElementById('installPwaBtn');
    if (installPwaBtn) {
      installPwaBtn.addEventListener('click', async () => {
        if (deferredInstallPrompt) {
          deferredInstallPrompt.prompt();
          try { await deferredInstallPrompt.userChoice; } catch (err) {}
          deferredInstallPrompt = null;
        } else {
          const m = document.getElementById('pwaInstallModal');
          if (m) {
            m.classList.remove('hidden');
            m.classList.add('flex');
          }
        }
      });
    }

    updateScopeButtons();
    renderGameMenu();
    renderMainContent();

    document.addEventListener('touchstart', (e) => {
      if (e.touches.length > 1) e.preventDefault();
    }, { passive: false });

    document.addEventListener('touchmove', (e) => {
      if (e.touches.length > 1) e.preventDefault();
    }, { passive: false });

    ['gesturestart', 'gesturechange', 'gestureend'].forEach((evt) => {
      document.addEventListener(evt, (e) => e.preventDefault(), { passive: false });
    });

    document.addEventListener('wheel', (e) => {
      if (e.ctrlKey) e.preventDefault();
    }, { passive: false });

    document.addEventListener('keydown', (e) => {
      if ((e.ctrlKey || e.metaKey) && ['+', '-', '=', '_', '0'].includes(e.key)) {
        e.preventDefault();
      }
    });

    document.addEventListener('contextmenu', (e) => {
      const tag = e.target && e.target.tagName;
      if (tag !== 'INPUT' && tag !== 'TEXTAREA') {
        e.preventDefault();
      }
    });

    document.addEventListener('selectstart', (e) => {
      const tag = e.target && e.target.tagName;
      if (tag !== 'INPUT' && tag !== 'TEXTAREA') {
        e.preventDefault();
      }
    });

    document.addEventListener('selectionchange', () => {
      const active = document.activeElement;
      const tag = active && active.tagName;
      if (tag !== 'INPUT' && tag !== 'TEXTAREA') {
        const sel = window.getSelection();
        if (sel && sel.rangeCount > 0 && !sel.isCollapsed) {
          sel.removeAllRanges();
        }
      }
    });

    document.addEventListener('dragstart', (e) => {
      if (e.target.tagName === 'IMG' || e.target.closest('.cover-protected, #coverModal')) {
        e.preventDefault();
      }
    });

    (function setupLocalImageCache() {
      if (!('indexedDB' in window)) return;
      const DB_NAME = 'lego_ps3_img_cache_v1';
      const STORE_NAME = 'images';
      let dbPromise = null;

      function openDb() {
        if (dbPromise) return dbPromise;
        dbPromise = new Promise((resolve, reject) => {
          try {
            const req = indexedDB.open(DB_NAME, 1);
            req.onupgradeneeded = () => {
              const db = req.result;
              if (!db.objectStoreNames.contains(STORE_NAME)) db.createObjectStore(STORE_NAME);
            };
            req.onsuccess = () => resolve(req.result);
            req.onerror = () => reject(req.error);
          } catch (e) { reject(e); }
        });
        return dbPromise;
      }

      async function getCachedBlob(url) {
        try {
          const db = await openDb();
          return await new Promise((resolve) => {
            const tx = db.transaction(STORE_NAME, 'readonly');
            const req = tx.objectStore(STORE_NAME).get(url);
            req.onsuccess = () => resolve(req.result || null);
            req.onerror = () => resolve(null);
          });
        } catch (e) { return null; }
      }

      async function saveCachedBlob(url, blob) {
        try {
          const db = await openDb();
          await new Promise((resolve) => {
            const tx = db.transaction(STORE_NAME, 'readwrite');
            tx.objectStore(STORE_NAME).put(blob, url);
            tx.oncomplete = () => resolve();
            tx.onerror = () => resolve();
          });
        } catch (e) {}
      }

      async function cacheIfPossible(url) {
        if (!url || !url.startsWith('https://')) return;
        const existing = await getCachedBlob(url);
        if (existing) return;
        try {
          const res = await fetch(url, { mode: 'cors', credentials: 'omit' });
          if (res && res.ok) {
            const blob = await res.blob();
            if (blob && blob.size > 0) await saveCachedBlob(url, blob);
          }
        } catch (e) {}
      }

      window.resolveOfflineCachedImg = async function(imgEl) {
        const src = imgEl && imgEl.getAttribute('src');
        if (!src || !src.startsWith('https://')) return false;
        const blob = await getCachedBlob(src);
        if (blob) {
          imgEl.src = URL.createObjectURL(blob);
          return true;
        }
        return false;
      };

      if (navigator.onLine) {
        setTimeout(() => {
          const urls = [
            'https://upload.wikimedia.org/wikipedia/commons/9/91/Ps3-fat-console.png?utm_source=commons.wikimedia.org&utm_campaign=index&utm_content=original',
            'https://upload.wikimedia.org/wikipedia/en/0/0a/Lego_Rock_Band.jpg?utm_source=en.wikipedia.org&utm_campaign=index&utm_content=original'
          ];
          GAMES_DATA.forEach(g => { if (g.cover) urls.push(g.cover); });
          urls.forEach(u => cacheIfPossible(u));
        }, 1200);
      }
    })();
