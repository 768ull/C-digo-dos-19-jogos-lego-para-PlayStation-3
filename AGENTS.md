# Instruções para manutenção do aplicativo

## Histórico de Informações do aplicativo

A tela **Configurações → Informações do aplicativo** lê seu histórico exclusivamente do arquivo:

`app/src/main/assets/app_info_changelog.json`

O arquivo é um asset Android e é empacotado automaticamente em cada novo APK. O código da tela carrega e interpreta o JSON localmente; não precisa de internet, serviço externo nem login.

### Regra obrigatória para futuras alterações

Sempre que uma tarefa alterar comportamento, interface, recursos, dados apresentados ou corrigir um problema percebido pelo usuário:

1. Atualize `app/src/main/assets/app_info_changelog.json` no mesmo conjunto de alterações.
2. Registre as novidades em `changes`, as funções/elementos substituídos em `replaced` e observações relevantes em `notes`.
3. Acrescente o registro à lista `releases` sem apagar o histórico anterior. Agrupe alterações na versão atual enquanto ela não for publicada como uma nova versão.
4. Atualize `currentVersion`, `currentVersionCode` e `updatedAt` somente quando os metadados de versão do Gradle forem realmente alterados.
5. Use linguagem simples em português, descrevendo o que o usuário verá e como o recurso funciona. Não registre tarefas internas, commits ou detalhes técnicos sem valor para o usuário.
6. Não invente novidades. Registre apenas o que foi implementado no código/dados do aplicativo.
7. Não edite textos fixos de changelog dentro de `MainActivity.kt`: a tela deve permanecer dirigida pelo JSON.
8. Se a solicitação for apenas salvar informação no repositório e não gerar APK, faça os commits com `[skip ci]` e não inicie uma compilação.

### Estrutura do JSON

- `schemaVersion`: versão do formato do arquivo.
- `currentVersion` e `currentVersionCode`: versão atual do aplicativo.
- `updatedAt`: data da última atualização do histórico, no formato `AAAA-MM-DD`.
- `releases`: histórico em ordem do mais recente para o mais antigo.
- Cada registro contém `version`, `versionCode`, `date`, `title`, `changes[]`, `replaced[]` e `notes[]`.

### Como a atualização chega ao APK

O Gradle já empacota todo arquivo dentro de `app/src/main/assets`. Portanto, quando o JSON for atualizado no repositório e um APK for criado depois, a tela Informações do aplicativo exibirá o histórico atualizado sem precisar alterar novamente a interface Kotlin.

A versão mostrada como instalada continua sendo lida dos metadados reais do APK (`versionName` e `versionCode`); o texto do histórico não substitui esses metadados.

9. Respeite exclusões explícitas do usuário: se ele disser que uma correção técnica de ícone, imagem, asset, empacotamento ou manutenção não deve aparecer em **Informações do aplicativo**, não registre essa tarefa em `app_info_changelog.json`. Essa exclusão específica prevalece sobre a regra geral de registrar alterações visíveis.
