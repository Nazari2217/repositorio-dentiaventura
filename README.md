# 🦷 DentiAventura

Aplicativo Android (Kotlin + Jetpack Compose) que transforma a escovação dos dentes em uma aventura para crianças:
escovação guiada de 2 minutos, rotina diária, medalhas, quiz educativo e perfil personalizável.

## Funcionalidades

| Tela | O que faz |
|------|-----------|
| **Início** | Saudação com o apelido/avatar e quantas escovações foram feitas hoje |
| **Escovação** | Cronômetro de 2 minutos com 4 etapas, pausa e confirmação ao encerrar |
| **Rotina** | Mostra se escovou de manhã, tarde e noite (dados do Room) |
| **Medalhas** | Primeira escovação, dia completo, sequência de 3 dias e mestre do quiz |
| **Quiz** | Perguntas vindas da API REST (Loading / Sucesso / Erro), com modo offline |
| **Perfil** | Apelido e avatar (DataStore) e botão para apagar o histórico (com confirmação) |

## Arquitetura (MVVM + Repository)

```
com.example.dentiaventura
├── DentiAventuraApplication.kt   # AppContainer: injeção de dependência manual
├── MainActivity.kt
├── domain/                       # Modelos e regras puras (CalculadoraMedalhas)
├── data/
│   ├── local/                    # Room (AppDatabase, DAOs, entidades) + DataStore do perfil
│   ├── remote/                   # Retrofit (QuizApi)
│   └── repository/               # Escovacao/Quiz/PerfilRepository
├── ui/
│   ├── navigation/               # NavHost, Scaffold + NavigationBar, rotas
│   ├── components/               # Botões, diálogo de confirmação, tela de loading
│   ├── theme/
│   └── home | escovacao | rotina | medalhas | quiz | perfil
│        └── *Screen.kt (Compose) + *ViewModel.kt (StateFlow<UiState>)
└── util/
```

Fluxo de dados: `Screen` → observa `StateFlow<UiState>` do `ViewModel` → chama o `Repository` → `Room` / `DataStore` / `Retrofit`.

## Requisitos do trabalho x onde está no código

- **MVVM + Repository**: pacotes `ui/*/…ViewModel.kt`, `data/repository/`
- **Compose**: `Scaffold`, `LazyColumn` (Rotina/Medalhas), `verticalScroll` nas demais, `rememberSaveable` (Perfil, diálogos)
- **Navegação**: `NavHost` + `NavigationBar` em `ui/navigation/`
- **Diálogos de confirmação**: encerrar escovação, sair do quiz, apagar histórico (`DialogoConfirmacao`)
- **Room**: escovações e resultados do quiz (`data/local/`)
- **DataStore**: apelido e avatar (`PerfilDataStore`)
- **REST + Coroutines**: `QuizApi` (Retrofit) chamada em `viewModelScope`, com estados `Carregando`/`Perguntando`/`Erro`
- **Testes unitários**: `app/src/test/`

## API REST

O quiz busca `perguntas.json` em `BuildConfig.API_BASE_URL` (definido em `app/build.gradle.kts`).
O arquivo de exemplo está em [`api/perguntas.json`](api/perguntas.json) e pode ser servido pelo próprio GitHub (`raw.githubusercontent.com`).
Troque `SEU_USUARIO` na URL pelo dono do repositório. Se a API estiver fora do ar, o app mostra o erro e oferece **Jogar offline**.

## Como rodar

1. Abra a pasta no Android Studio (Ladybug ou mais novo) com JDK 17.
2. Aguarde o sync do Gradle e rode no emulador/dispositivo (minSdk 24).
3. Testes: `./gradlew test`

## Equipe e fluxo de trabalho

Veja [`docs/GIT.md`](docs/GIT.md).
