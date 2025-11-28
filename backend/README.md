# TCC Backend

Projeto backend em Spring Boot para o TCC de Engenharia de Software.

## O que inclui
- Autenticação JWT (registro/login simples)
- Entidades: User, Ticket, Payment, TicketUsage
- Endpoints para criação de tickets, geração de payload de QR, validação do QR
- HMAC para assinatura do payload QR
- Swagger/OpenAPI (springdoc)
- Dockerfile e docker-compose.yml
- SQL inicial (src/main/resources/db/init.sql)