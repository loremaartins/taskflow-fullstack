# TaskFlow Full Stack (Mobile + Web + API)

Aplicação completa de gerenciamento de demandas desenvolvida para demonstrar integração entre Back-end REST, Painel Web e Aplicativo Android Nativo.

## Tecnologias Utilizadas

- **Back-end:** Node.js, Express, MySQL, Autenticação JWT (`jsonwebtoken` + `bcryptjs`)
- **Painel Web:** HTML5, CSS3 e JavaScript puro (Fetch API)
- **Mobile Android:** Kotlin, Jetpack Compose, Arquitetura MVVM (`ViewModel`), Coroutines e Retrofit

## Estrutura do Projeto

- `/backend`: API RESTful com rotas de cadastro, login com token JWT e CRUD de tarefas.
- `/web`: Interface web responsiva em Vanilla JS consumindo a API.
- `/android`: Camada de rede (Retrofit), gerenciamento de estado (ViewModel + Coroutines) e telas em Jetpack Compose.

## Como Executar o Back-end

1. Execute o script `backend/database.sql` no seu servidor MySQL.
2. Renomeie `backend/.env.example` para `.env` e preencha suas credenciais.
3. Instale as dependências e inicie o servidor:
   ```bash
   cd backend
   npm install
   npm start
   ```
