# Velsis Tech Challenge

Projeto desenvolvido em Java utilizando Spring Boot, Maven e MySQL.

## Estrutura de Diretórios

- `docker-compose.yml` — Orquestração de containers Docker (MySQL).
- `Dockerfile` — Build da aplicação em container.
- `pom.xml` — Gerenciamento de dependências Maven.
- `src/main/java/br/com/velsis/tech_challenge/` — Código-fonte principal.
- `src/main/resources/` — Arquivos de configuração e templates.
- `mysql-init.sql` — Script de inicialização do banco de dados.
- `application.yml` — Configurações da aplicação.
- `templates/` — Templates HTML para interface web.

## Dependências

Principais dependências utilizadas:

- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Thymeleaf
- Spring Boot Starter Validation
- MySQL Driver
- Springdoc OpenAPI (Swagger)
- Lombok

## Como Executar o Projeto

### 1. Baixar o projeto
é necessário extrair o projeto em um diretório local.

### 2. Abra em uma idea de sua preferência (IntelliJ, Eclipse, VSCode).
Lembre-se de ter o Maven instalado e configurado.

### 3. Build e Execute a aplicação via docker-compose
No terminal da IDE, navegue até o diretório raiz do projeto e execute:

```bash
docker compose up --build
```
### 4. Acesse a aplicação
Abra o navegador e acesse `http://localhost:8080/swagger-ui/index.html` para ver a aplicação e testar as rotas do back-end.

### 5. Acessando o Front da aplicação
Abra o navegador e acesse `http://localhost:8080/users/ui` para ver a interface

OBS: não consegui terminar o front da aplicação, mas o back está todo funcional.
