# Себет және кластердегі сессия

Java EE / Jakarta EE (Servlet 6, Tomcat 10.1) қосымшасы:

1. **1-кезең** — `HttpSession` негізінде себет (бір Tomcat).
2. **2-кезең** — сессияны **Redis**-те сақтау, екі Tomcat түйінінің алдына **nginx** (round-robin) қою.

## Құрылымы

```
src/main/java/kz/edu/cart/   Product, ProductCatalog, Cart, CartItem, Html, CatalogServlet, CartServlet
docker/ROOT.xml              Tomcat Context: RedissonSessionManager
docker/redisson.conf         Redis-ке қосылу
nginx/nginx.conf             балансировщик (sticky жоқ)
Dockerfile, docker-compose.yml
docs/                        REPORT.md, DEMO.md, PEER_REVIEW.md
```

## 1-кезең: бір Tomcat-та іске қосу

```bash
mvn clean package
# target/cart-cluster.war файлын Tomcat 10.x webapps/ ішіне көшіріңіз
# http://localhost:8080/cart-cluster/
```

> Tomcat 10+ керек (`jakarta.*` пакеттері). Tomcat 9-да жұмыс істемейді.

## 2-кезең: кластер (Docker Compose)

```bash
docker compose up --build
# http://localhost:8080/
```

Бетте «Жауап берген түйін» жолы бар: бетті жаңартқанда `tomcat1` ↔ `tomcat2`
ауысады, ал себет сол күйінде қалады.

### Тексеру

1. Каталогтан бірнеше тауарды себетке қосыңыз.
2. Бетті бірнеше рет жаңартыңыз — түйін ауысады, себет өзгермейді.
3. Түйінді тоқтатыңыз: `docker compose stop tomcat1` — себет `tomcat2`-де сақталады.
4. Redis-те сессияны көру: `docker compose exec redis redis-cli keys "*"`

## Негізгі ойлар

- Сессия атрибуттары `Serializable` болуы керек (`Cart`, `CartItem`).
- Атрибут ішіндегі объект өзгерсе, `session.setAttribute(...)` қайта шақырылады.
- `readMode="REDIS"` — әр сұрауда сессия Redis-тен оқылады, түйіндер арасында айырма болмайды.
- Sticky session қолданылмайды, сондықтан кез келген түйін кез келген сессияға қызмет ете алады.
