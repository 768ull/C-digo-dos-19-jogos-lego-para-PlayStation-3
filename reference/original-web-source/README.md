# Preservação dos projetos originais

Esta pasta contém uma cópia extraída e restaurada dos arquivos originais do projeto Web/PWA.

- `index.html`
- `css/styles.css`
- `js/app.js`
- `manifest.json`
- `sw.js`
- `icons/icon-192.png`
- `icons/icon-512.png`

Esses arquivos são mantidos como fonte de referência e comparação de funcionalidades. Eles não fazem parte de `app/src/main/assets` e não são empacotados no APK Android.

Os arquivos compactados originais continuam preservados na raiz do repositório:
- `codigos-lego-ps3-projeto-fonte.zip`
- `codigos-lego-ps3-android-nativo (1).zip`
- `codigos-lego-ps3-android-nativo.zip`

A fonte Kotlin/Jetpack Compose Android original também está preservada em `reference/android-native-compose/MainActivity.kt`.

O aplicativo distribuído é implementado nativamente com Kotlin e Jetpack Compose. Não usa WebView para renderizar o site.
