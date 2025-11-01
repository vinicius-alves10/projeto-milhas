# Milhas Backend (Spring Boot)

Estrutura mínima para o projeto de Gerenciamento de Milhas (backend).

## Como rodar (local)

1. Tenha Java 21 (LTS) e Maven instalados.
2. Tenha PostgreSQL rodando e crie o banco `milhas` ou ajuste `application.properties`.
3. Ajuste `spring.datasource.*` em `src/main/resources/application.properties`.
4. Rodar:
   ```bash
   mvn spring-boot:run
   ```
5. Endpoints:
   - POST /api/auth/register  -> cadastrar usuário
   - POST /api/auth/login     -> login (retorna token JWT)
   - GET  /api/users/me       -> informações do usuário (Bearer token)
   - GET  /api/programs       -> listar programas de pontos
   - POST /api/programs       -> criar programa de pontos

