# questie?

## Introducao
Questie e um sistema gamificado de corridas de desafios. Usuarios entram, escolhem uma corrida com tempo limite e respondem perguntas de multipla escolha. O sistema registra pontuacao, ranking e historico. A sessao controla o progresso da corrida e interceptadores bloqueiam acessos indevidos. Flash messages informam sucesso ou erros durante o uso.

## Entidades
- Player: id, name, email, admin, completedRaces (lista de corridas concluidas).
- Categorie: id, name.
- Race: title, description, timeSeconds, active, category, createdBy, questions.
- Question: statement, options (4 opcoes), answer (indice 0-3), race.
- Result: player, race, correctAnswers, score, createdAt.
- RaceSession (sessao): raceId, questions, currentIndex, correctAnswers, raceStartedAt.

## Rotas principais
Autenticacao:
- GET /login: tela de login
- POST /login: autentica ou registra jogador
- GET /login/logout: encerra sessao

Home e corridas:
- GET /: lista corridas (admin ve todas, usuario ve apenas ativas)
- GET /race/create (admin): cria corrida
- POST /race/create (admin): salva corrida e redireciona para cadastro de questoes
- GET /race/{raceId}/details (admin): detalhes e questoes
- GET /race/{raceId}/play: inicia/continua corrida
- POST /race/{raceId}/play: envia resposta

Perguntas:
- GET /race/{raceId}/questions/create (admin): formulario de pergunta
- POST /race/{raceId}/questions/create (admin): salva pergunta e mantem a tela

Resultados:
- GET /result/{resultId}: tela final do resultado
- GET /result/ranking: ranking com filtros (raceId, period=all|24h|7d|30d)
- GET /result/history: historico do jogador logado

Categorias e admin:
- GET /categories (admin): listar/criar categorias
- POST /categories (admin): salvar categoria
- GET /admin (admin): painel com metricas e top resultados

## Usabilidade (fluxos)
Jogador:
1. Fazer login pelo nome.
2. Escolher uma corrida ativa na home.
3. Responder as questoes ate o fim ou ate o tempo acabar.
4. Ver resultado final, ranking e historico.

Admin:
1. Fazer login como admin (nome: admin).
2. Criar categorias e corridas.
3. Ao criar corrida, cadastrar questoes e alternativas.
4. A corrida fica ativa apos a primeira questao.
5. Acompanhar metricas no painel admin.

## Dados iniciais
Ao iniciar o projeto, o sistema cria:
- Usuario admin (nome: admin).
- Categorias: Logica e Conhecimento.
- Corridas e perguntas exemplo.

## Execucao rapida
- mvn spring-boot:run
- acessar: http://localhost:8080
