# Códigos LEGO PS3 — Projeto Nativo Android (Kotlin + Jetpack Compose)

Este é um projeto **100% nativo para Android** (sem WebView), construído com **Kotlin + Jetpack Compose + Material 3**.

## Recursos incluídos
- **100% Offline**: todos os 19 jogos e 894+ códigos estão embutidos em `app/src/main/assets/games_data.json`.
- **Tela cheia real (Edge-to-Edge sem borda preta na câmera frontal)**: configurado com `LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES` (`android:windowLayoutInDisplayCutoutMode="shortEdges"`) e barras do sistema ocultas em modo imersivo.
- **Ícone personalizado do aplicativo**: gerado em todas as densidades (`mipmap-mdpi` até `mipmap-xxxhdpi` + `ic_launcher_foreground`) combinando o emblema **LEGO**, o selo **PS3** e o console **PlayStation 3**.
- **Progresso salvo offline**: marcações de códigos usados (`0/894 usados`) e último jogo aberto salvos via `SharedPreferences`.

## Como gerar o APK no Android Studio
1. Extraia o arquivo `.zip`.
2. Abra o **Android Studio** e clique em **Open** selecionando a pasta extraída.
3. Aguarde a sincronização do Gradle.
4. No menu superior, clique em **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. Quando finalizar, clique em **locate** para pegar o arquivo `app-debug.apk` pronto para instalar no seu celular Android.
