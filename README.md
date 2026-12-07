# TaskFlow Full Stack (Mobile + Web + API)

Aplicação completa de gerenciamento de demandas desenvolvida para demonstrar arquitetura e integração ponta a ponta entre Back-end REST, Painel Web e Aplicativo Android Nativo.

🚀 **Acesse o Painel Web ao vivo:** https://github.io
💻 **Repositório no GitHub:** https://github.com

*(Nota: Como a API está hospedada em servidor gratuito no Render, a primeira requisição de cadastro ou login pode levar cerca de 30 segundos para iniciar o serviço).*

---

## Stack Tecnológica

* **Back-end:** Node.js, Express, banco de dados relacional SQL (PostgreSQL/Neon), autenticação com JWT (`jsonwebtoken`) e hash de senhas (`bcryptjs`).
* **Painel Web:** HTML5, CSS3 e JavaScript puro (Vanilla JS / Fetch API) sem uso de frameworks externos.
* **Mobile Android:** Kotlin, Jetpack Compose, arquitetura MVVM (`ViewModel`), programação assíncrona com Coroutines e consumo de API via Retrofit.

---

## Arquitetura do Projeto

* **`/backend`**: API RESTful contendo rotas de registro (`/register`), autenticação com geração de token (`/login`) e CRUD protegido por middleware JWT (`/tasks`), além do script de modelagem SQL (`database.sql`).
* **`/web`**: Interface web responsiva em JavaScript puro conectada à API em produção com persistência de sessão via `localStorage`.
* **`/android`**: Estrutura nativa em Kotlin dividida entre camada de rede (`ApiService.kt` com Retrofit), gerenciamento de estado (`TaskViewModel.kt` com Coroutines) e interface declarativa (`MainScreen.kt` com Jetpack Compose).
