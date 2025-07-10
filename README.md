# Kinopoisk API

REST API для управления базой фильмов на основе Spring Boot 3. Демонстрирует работу с двумя подходами к взаимодействию с PostgreSQL: **Spring Data JPA** и **Spring JDBC Template**.

## Стек технологий

- **Java 17**
- **Spring Boot 3.2** (Web, Data JPA, JDBC, Validation, Actuator)
- **PostgreSQL 15**
- **Lombok**
- **Docker / Docker Compose**
- **Prometheus / Micrometer** (метрики)

## Архитектура

```
controller/    REST-эндпоинты (/api/movies/jpa/*, /api/movies/jdbc/*)
service/       бизнес-логика, маппинг Entity ↔ DTO
repository/    MovieJpaRepository (Spring Data) + MovieJdbcRepository (JdbcTemplate)
entity/        Movie (JPA-сущность)
dto/           MovieCreateDto, MovieResponseDto
exception/     MovieNotFoundException + GlobalExceptionHandler
```

## Эндпоинты

### JPA
| Метод | URL | Описание |
|-------|-----|----------|
| GET | `/api/movies/jpa/{id}` | Получить фильм по ID |
| POST | `/api/movies/jpa` | Создать фильм |
| PUT | `/api/movies/jpa/{id}` | Обновить фильм |
| DELETE | `/api/movies/jpa/{id}` | Удалить фильм |
| GET | `/api/movies/jpa/search?title=` | Поиск по названию |
| GET | `/api/movies/jpa/genre/{genre}` | Фильмы по жанру |
| GET | `/api/movies/jpa/top-rated?minRating=7.0` | Топ по рейтингу |

### JDBC
| Метод | URL | Описание |
|-------|-----|----------|
| GET | `/api/movies/jdbc` | Все фильмы |
| GET | `/api/movies/jdbc/{id}` | Фильм по ID |
| POST | `/api/movies/jdbc` | Создать фильм |
| PUT | `/api/movies/jdbc/{id}` | Обновить фильм |
| DELETE | `/api/movies/jdbc/{id}` | Удалить фильм |
| GET | `/api/movies/jdbc/director/{director}` | Фильмы по режиссёру |
| GET | `/api/movies/jdbc/year-range?from=&to=` | Фильмы по диапазону лет |
| GET | `/api/movies/jdbc/top-rated?limit=10` | Топ N фильмов |

## Запуск

### Через Docker Compose

1. 
   ```bash
   cp .env.example .env
   ```

2. 
   ```bash
   docker-compose up --build
   ```

API будет доступен на `http://localhost:8080`.

### Локально (без Docker)

Старт PostgreSQL, затем:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/kinopoisk
export DB_USERNAME=postgres
export DB_PASSWORD=your_password

mvn spring-boot:run
```

## Переменные окружения

| Переменная | Описание | Значение по умолчанию |
|------------|----------|-----------------------|
| `DB_URL` | JDBC URL базы данных | `jdbc:postgresql://localhost:5432/kinopoisk` |
| `DB_USERNAME` | Пользователь БД | `postgres` |
| `DB_PASSWORD` | Пароль БД | `postgres` |

## Пример запроса

```bash
curl -X POST http://localhost:8080/api/movies/jpa \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Интерстеллар",
    "description": "Путешествие сквозь червоточину",
    "releaseYear": 2014,
    "genre": "Sci-Fi",
    "director": "Кристофер Нолан",
    "rating": 8.6
  }'
```

## Мониторинг

Приложение настроено для сбора метрик через **Spring Boot Actuator** и **Micrometer → Prometheus**.

### Actuator эндпоинты (`/actuator`)

| Эндпоинт | Описание |
|----------|----------|
| `/actuator/health` | Состояние приложения и БД |
| `/actuator/metrics` | Список всех доступных метрик |
| `/actuator/prometheus` | Метрики в формате Prometheus scrape |

### Что собирается

- **HTTP-запросы** — количество, латентность, статус-коды (`http.server.requests`)
- **HikariCP** — активные соединения, размер пула, ожидание (`hikari.connections.*`) — пул называется `kinopoisk-pool`
- **JVM** — heap, GC, потоки
- **Система** — CPU, uptime

Все метрики помечены глобальным тегом `application=kinopoisk-api` для фильтрации в Grafana.

### Пример Prometheus scrape config

```yaml
scrape_configs:
  - job_name: kinopoisk-api
    metrics_path: /actuator/prometheus
    static_configs:
      - targets: ['localhost:8080']
```
