# Fluxo de Git da equipe

Regras para o repositório mostrar o trabalho de todos os integrantes.

1. **Suba o código-fonte, nunca um `.zip`.** Use `git` pelo terminal ou pelo Android Studio (VCS → Share Project on GitHub).
2. Cada integrante **clona** o repositório e trabalha na sua própria branch:
   ```
   git checkout -b feature/quiz-api
   ```
3. **Commits pequenos e com mensagem clara**, no formato `tipo: o que mudou`:
   `feat: tela de quiz consome API`, `fix: corrige validação da resposta`, `docs: atualiza README`, `test: testes das medalhas`.
4. Abra **Pull Request** para `main`; o colega revisa antes do merge.
5. Cada um commita com o **próprio nome/e-mail** (`git config user.name` / `user.email`).

## Sugestão de divisão

| Integrante | Foco |
|------------|------|
| Integrante A | `data/` (Room, DataStore, Retrofit, repositórios) e testes |
| Integrante B | `ui/` (telas, navegação, ViewModels) e README/documentação |

## Primeiro envio

```
git init
git add .
git commit -m "chore: projeto base com MVVM, Room, DataStore e Retrofit"
git branch -M main
git remote add origin https://github.com/SEU_USUARIO/DentiAventura.git
git push -u origin main
```
(`gradlew` e `gradle/wrapper/` devem ir junto; o `.gitignore` já cuida do resto.)
