# Демонстрация сценарийі (5–7 мин)

1. (0:30) Тапсырма мен архитектураны таныстыру (сызба).
2. (1:00) Код: `Cart`, `CartServlet`, `docker/ROOT.xml`.
3. (1:00) `docker compose up --build`, браузерде http://localhost:8080/.
4. (1:30) Тауар қосу; бетті жаңарту — «Жауап берген түйін» ауысады, себет сол күйінде.
5. (1:00) `docker compose stop tomcat1` — себет `tomcat2`-де тұр.
6. (0:30) `docker compose exec redis redis-cli keys "*"` — сессия Redis-те.
7. (1:00) Қорытынды: sticky session-мен салыстыру, шектеулер (Redis — жалғыз нүкте).
