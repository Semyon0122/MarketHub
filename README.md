## Backend Маркетплейса MarketHub
___
MarketHub - сервис на Java 23 + Gradle + Spring Boot + PostgreSQL + Docker для упаковки.  
Имеется возможность аутентификации с помощью JWT-токена. Также реализовано:  
выставление товара на продажу, корзина пользователя, лента товаров и оставление  
отзывов о товаре.

### Быстрый старт:
1. Склонировать репозиторий
```bash
git clone git@github.com:Semyon0122/MarketHub.git
cd MarketHub
```
2. Скопировать пример переменных окружения
```bash
cp .env.example .env
```
3. Поднять контейнеры
```bash
docker compose up --build
```
Либо фоном
```
docker compose up --build -d
```
4. Открыть **http://localhost:8080** в браузере, либо Postman.

### Описание возможностей
Регистрация/Вход: **http://localhost:8080/auth/sign-up** / **http://localhost:8080/auth/sign-in**  
Лента товаров: **http://localhost:8080/feed**  
Корзина пользователя (только для авторизированных пользователей): **http://localhost:8080/cart**