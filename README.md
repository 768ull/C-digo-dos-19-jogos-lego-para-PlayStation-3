# Códigos LEGO — PlayStation 3

Aplicativo Android nativo para consultar e organizar códigos dos jogos LEGO lançados para PlayStation 3.

## Versão de teste
- Catálogo navegável de 19 jogos.
- Pesquisa por nome e universo.
- Favoritos salvos no aparelho.
- Tela individual de cada jogo.
- Tema claro e escuro.
- Categorias preparadas para personagens, veículos e extras.

**Atenção:** esta primeira versão implementa o catálogo e a navegação. Os códigos específicos ainda não foram cadastrados; o aplicativo não inventa códigos.

## Gerar APK
Cada envio para a branch `main` inicia a ação **Android Debug APK**. Quando terminar com sucesso, abra **Actions**, selecione a execução mais recente e baixe `LEGO-PS3-debug-apk`.

Também é possível iniciar manualmente em **Actions → Android Debug APK → Run workflow**.

Compilação: JDK 17, Gradle 8.9, Android Gradle Plugin 8.7.3 e Android SDK 35. O APK é de depuração para testes.