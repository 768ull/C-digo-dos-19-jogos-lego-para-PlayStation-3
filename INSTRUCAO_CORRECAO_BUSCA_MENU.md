# Instrução obrigatória: busca do menu hambúrguer

## Problema
Ao tocar no botão de menu hambúrguer (☰), o app está interpretando o mesmo toque como uma ativação da busca que fica dentro do menu lateral. O teclado Android aparece sem o usuário tocar na busca.

## Comportamento exigido
1. O toque no botão ☰ deve apenas abrir o menu lateral.
2. O gesto de arrastar a partir da borda para abrir o menu também deve apenas abrir o menu.
3. Durante a abertura e a animação do menu, a busca deve permanecer inativa, sem foco e sem teclado.
4. A busca só pode ser ativada quando o usuário tocar diretamente na barra de busca depois que o menu estiver totalmente aberto.
5. Somente esse toque direto pode criar/ativar o campo de texto e abrir o teclado.
6. Ao fechar o menu, desativar a busca, remover o foco e ocultar o teclado. Na próxima abertura, começar novamente inativa.

## Preservação obrigatória
- Manter o aplicativo nativo em Kotlin e Jetpack Compose.
- Preservar todos os jogos, códigos, capas, dados offline e funcionalidades existentes.
- Preservar as interfaces PS3 (azul) e Xbox 360 (verde).
- Não alterar versão, versionCode ou release para esta correção: manter versão 1.5.2 e versionCode 36.
- Não fazer alterações não relacionadas ao foco/toque da busca e à abertura do menu.

## Critérios de aceite
- Abrir o menu usando o botão ☰: teclado continua fechado e a busca não fica ativa.
- Abrir o menu usando gesto de arrastar: teclado continua fechado e a busca não fica ativa.
- Tocar diretamente na barra de busca com o menu aberto: o campo fica ativo e a pesquisa funciona normalmente.
- Fechar e abrir novamente o menu: o comportamento volta ao estado inativo.

## Histórico
O código-fonte recebeu uma alteração relacionada a esse problema no commit:
`fd4f96b6ace5a93b423789e18e00d1e222eddc2e`.

Essa alteração ainda precisa ser compilada e testada no APK em um dispositivo Android. Não declarar o problema resolvido antes de validar os critérios acima.
