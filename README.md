# Netology: Spring Boot Actuator + Prometheus + Grafana

## Требования
- Docker Desktop с запущенным Docker Engine.
- Docker Compose (команда `docker compose`).
- Для локальной разработки необязательно устанавливать Maven: приложение собирается внутри Docker.

## Запуск
Из корневой папки проекта выполните:

```bash
docker compose up --build -d
```

Первый запуск скачает образы и соберёт приложение, поэтому займёт больше времени.

## Проверка
- Приложение: http://localhost:8080/api/ok
- HTTP 404: http://localhost:8080/api/not-found
- HTTP 500: http://localhost:8080/api/error
- Кастомная метрика: http://localhost:8080/api/custom
- Actuator health: http://localhost:8080/actuator/health
- Метрики Prometheus: http://localhost:8080/actuator/prometheus
- Prometheus: http://localhost:9090
- Prometheus targets: http://localhost:9090/targets
- Prometheus alerts: http://localhost:9090/alerts
- Grafana: http://localhost:3000 (admin / admin)

Вызовите `/api/custom` несколько раз, затем найдите в Prometheus запрос `custom_requests_total`.
В Grafana откройте Dashboard **Netology - Spring Boot Monitoring**.

## Алерт
Правило `HighJvmHeapUsage` находится в `prometheus/alerts.yml`.
Оно срабатывает, если использование JVM Heap превышает 70% непрерывно 30 секунд.
Состояние правила проверяйте на http://localhost:9090/alerts.

## Остановка
```bash
docker compose down
```

Остановка с удалением сохранённых данных Prometheus и Grafana:
```bash
docker compose down -v
```

## Важно
Приложение удерживает в памяти 500 MiB массивов. JVM ограничена `-Xmx768m`.
Если Docker Desktop выделено слишком мало памяти, увеличьте лимит памяти Docker Desktop.
