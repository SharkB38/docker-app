# Dockerized Spring Boot Project

## Описание

Spring Boot приложение с Docker, PostgreSQL и Redis:

- Multi-stage Docker build для минимального образа
- Healthcheck для контейнеров
- Переменные окружения через `.env`

## REST API

Приложение предоставляет эндпоинты для работы с пользователями:

| Метод | URL               | Описание                          |
|-------|-------------------|----------------------------------|
| GET   | `/api/users/{id}` | Получить пользователя по ID      |
| POST  | `/api/users`      | Создать нового пользователя      |
| DELETE| `/api/users/{id}` | Удалить пользователя по ID       |
| GET   | `/api/hello`      | Проверка состояния приложения    |

Пример запросов:

```bash
# Получить пользователя с id=1
curl http://localhost:8080/api/users/1

# Создать пользователя
curl -X POST http://localhost:8080/api/users \
     -H "Content-Type: application/json" \
     -d '{"name":"Alice"}'

# Удалить пользователя с id=1
curl -X DELETE http://localhost:8080/api/users/1
```

## Локальный запуск
```bash
docker-compose up
```
Контейнеры Postgres, Redis и app поднимаются автоматически

App ждёт healthy зависимостей через healthcheck

По умолчанию используется образ приложения с докер хаба, но можно собрать из исходников:

```bash
docker-compose -f docker-compose.build.yaml up --build
```