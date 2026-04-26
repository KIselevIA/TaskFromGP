По умолчанию используется порт 8092.

Документация API доступна по адресу:

Код
http://localhost:8092/swagger-ui.html
В проекте есть тесты, которые покрывают основные сервисные операции и работают на встроенной базе H2.

По умолчанию используется база данных H2 (in‑memory).
Чтобы переключиться на другую базу (например, PostgreSQL или MySQL), достаточно изменить параметры подключения в файле application.yml:

Для PostgreSQL:

Код
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/gp
    username: postgres
    password: password
Для MySQL:

Код
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/gp
    username: root
    password: password
Liquibase автоматически применит миграции при старте приложения, поэтому смена базы данных не требует дополнительных действий.
