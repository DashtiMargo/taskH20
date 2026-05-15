Back-end приложение для магазина компьютеров и комплектующих.

## Технологии

- Java 17
- Spring Boot 3.1.5
- Spring Data JPA
- H2 Database (in-memory)
- Lombok
- Maven

## Функциональность

- Добавление товара (настольные компьютеры, ноутбуки, мониторы, жесткие диски)
- Редактирование товара
- Просмотр всех товаров по типу
- Просмотр товара по ID

## Требования

- JDK 17
- Maven 3.8+

## Сборка и запуск

### Через Maven

```bash
# Клонировать репозиторий
git clone https://github.com/yourusername/computer-store.git
cd computer-store

# Собрать проект
mvn clean package

# Запустить приложение
java -jar target/computer-store-1.0.0.jar