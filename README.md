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

