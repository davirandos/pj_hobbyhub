# pj_hobbyhub

### Sobre o projeto

O HobbyHub é um projeto de CRUD desenvolvido para colocar à prova os conhecimentos que venho adquirindo. Seu objetivo é funcionar como um gerenciador de hobbies, no qual o usuário pode adicionar as atividades de que gosta, definir a frequência com que as pratica, incluir uma capa personalizada e adicionar uma descrição.

Uma de suas principais funcionalidades é a personalização, que está presente em praticamente todos os componentes do HobbyHub. Cada usuário também possui um perfil próprio, no qual pode adicionar uma foto de perfil e uma biografia.

#### Stack utilizada:

- **Backend**: Java 21, Spring Boot 3
- **Banco de Dados e Infraestrutura**: MySQL, Docker e Flyway
- **Frontend**: React, Next.js
- **Práticas de Desenvolvimento**: Test-Driven Development (TDD), commits atômicos, Conventional Commits e arquitetura em camadas.

### Funcionalidades

- **Gerenciamento de hobbies**: cadastro, consulta, edição e exclusão;
- **Personalização**: capas, cores, imagens e outros elementos;
- **Perfil do usuário**: nome, foto de perfil e biografia;
- **Frequência**: possibilidade de definir a frequência com que cada hobby é praticado. Futuramente, a ideia é expandir essa funcionalidade para transformá-la em um habit tracker.

#### Arquitetura e decisões técnicas

A maioria das decisões técnicas foi tomada com o objetivo de demonstrar e colocar em prática os conhecimentos que venho adquirindo sobre essas tecnologias e metodologias.

- Uso da **arquitetura em camadas**: Controller (HTTP) → Service (regras de negócio) → Repository (acesso ao banco de dados).
- A API recebe e retorna DTOs, nunca expondo diretamente as entidades, evitando, por exemplo, a exposição de campos sensíveis, como o hash da senha.
- Os pacotes são organizados por funcionalidades: `auth`, `profile` e `hobby`.
- **Autenticação**: utilização do Spring Security com sessões armazenadas em cookies `HttpOnly`, proteção CSRF e senhas criptografadas com BCrypt.
- Cada tarefa possui uma branch curta, commits seguindo o padrão **Conventional Commits** (`feat:`, `fix:`, `docs:`) e um Pull Request (PR). Um **commit atômico** representa uma alteração lógica, independente e que pode ser compreendida e revertida isoladamente.

## API
### POST /api/hobbies
- Cria um hobby

Requisição:
```json
{ "name": "Violão", "frequency": "WEEKLY", "description": "Treinar acordes" }
```

Respostas:
- `201 Created`: hobby criado, com o cabeçalho `Location`.
- `400 Bad Request`: `name` em branco ou acima de 100 caracteres, `frequency` ausente ou `descricao` acima de 500.
- `frequency` aceita: `DAILY`, `WEEKLY`, `MONTHLY`, `OCCASIONALLY`.