# Contribuindo com o Banco BNA

Sistema bancário de estudo: API REST em Java/Spring Boot, PostgreSQL e dashboard web.

## Fluxo de trabalho

1. Crie uma branch a partir da `main`: `feat/nome-curto`, `fix/nome-curto` ou `docs/nome-curto`.
2. Commits pequenos, no padrão `tipo: descrição curta`.
3. Abra um pull request explicando a mudança e como testou.
4. Faça merge somente com os testes passando.

## Rodando localmente

```bash
# Back-end (defina a senha do banco no ambiente)
export DB_PASSWORD="sua-senha-local"
./gradlew bootRun

# Testes
./gradlew test
```

O front-end fica em `frontend/` (React/Vite): `npm install` e `npm run dev` dentro da pasta.

## Cuidados

- Nunca versione senha ou segredo; a senha do banco vem de `DB_PASSWORD`.
- Mudanças em regras de transferência devem vir acompanhadas de teste.
- Não versione artefatos gerados (`build/`, `node_modules/`, `dist/`).
