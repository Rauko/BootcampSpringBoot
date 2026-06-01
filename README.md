# Домашнє завдання - Spring Boot & AOP

## Task 1 - Spring Boot MVC проєкт

REST-застосунок для керування книгами.

### Що реалізовано

- Entity: `Book` з полями `id`, `title`, `author`, `publicationYear`.
- Repository шар: in-memory `List`, без реальної бази даних.
- Service шар з бізнес-логікою.
- REST controller з endpoint'ами:
  - `GET /books` - повертає всі книги.
  - `GET /books/{id}` - повертає одну книгу або `404`, якщо її не знайдено.
  - `POST /books` - створює нову книгу.
- Глобальна обробка помилок через `@RestControllerAdvice`.
- Значення з `application.properties` інжектиться через `@Value`.


## Task 2 - Spring Boot компонент на вибір

Обраний компонент: **Spring Boot Actuator**.

Actuator потрібен для перевірки стану застосунку та перегляду службової інформації без написання окремої діагностичної логіки. Для цього проєкту він корисний тим, що дозволяє швидко перевірити, чи застосунок запущений і доступний.

### Що реалізовано

- Додано dependency `spring-boot-starter-actuator`.
- У `application.properties` відкрито endpoints `health` та `info`.
- Додано інформацію про застосунок для endpoint `GET /actuator/info`.
