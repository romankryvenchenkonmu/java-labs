# Лабораторні роботи з програмування в середовищі Java

Один maven-проєкт: у кореневому `pom.xml` перелічено модулі, а кожна
лабораторна робота лежить у власній теці `labN` та розроблена в окремій
гілці `LR_N`, яку після завершення злито в `master`.

## Вимоги

- JDK 25
- IntelliJ IDEA (maven входить до її складу)

## Запуск

1. Відкрийте кореневий `pom.xml` проєкту в IntelliJ IDEA.
2. У `File → Project Structure → Project` виберіть SDK версії 25.
3. Запустіть потрібний клас із методом `main`.

| Робота | Тема | Тека | Клас для запуску |
|--------|------|------|------------------|
| 0 | Hello world | `lab0` | `ua.javalabs.lab0.HelloWorld` |
| 1 | Git | `lab1` | - |
| 2 | Матриця | `lab2` | `ua.javalabs.lab2.MatrixApp` |
| 3 | ООП, MVC | `lab3` | `ua.javalabs.lab3.Run` |
| 4 | JSON, JUnit | `lab4` | `ua.javalabs.lab4.Run` |
| 5 | JDBC | `lab5` | `ua.javalabs.lab5.Run` |

## База даних для лабораторної роботи 5

1. Запустіть сервер PostgreSQL.
2. Створіть базу даних `java_labs`.
3. Виконайте в ній скрипт `lab5/src/main/resources/database.sql`.
4. Скопіюйте `lab5/db.properties.example` у файл `lab5/db.properties`
   та впишіть свої параметри під'єднання.
5. Запустіть клас `ua.javalabs.lab5.Run` з робочою текою `lab5`.

## Тести

У вікні Maven виконайте ціль `test`.
