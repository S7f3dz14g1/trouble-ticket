# Trouble Ticket API

## Uruchomienie w Dockerze

Aby uruchomić aplikację w Dockerze:

```bash
# uruchomienie aplikacji
docker-compose up
```
Token znajduje się docker-compose

##  Testowanie endpointów w bash (cURL)

Zakładamy, że masz token JWT lub Basic Auth, który należy podstawić w nagłówku `Authorization`.

###  Tworzenie ticketu
```bash
curl -X POST http://localhost:8080/api/v1/troubleTicket/ \
-H "Content-Type: application/json" \
-H "Authorization: Bearer <token>" \
-d '{"title":"Problem z logowaniem","description":"Nie mogę się zalogować"}'
```
### Pobranie ticketu po ID
```bash
curl -X GET http://localhost:8080/api/v1/troubleTicket/ \
-H "Authorization: Bearer <token>"
```

### Pobranie ticketu po ID
```bash
curl -X GET http://localhost:8080/api/v1/troubleTicket/1 \
-H "Authorization: Bearer <token>"
```
### Zamknięcie ticketu
```bash
curl -X PATCH http://localhost:8080/api/v1/troubleTicket/1/close \
-H "Content-Type: application/json" \
-H "Authorization: Bearer <token>" \
-d '{"status":"CLOSED"}'
```
### Dodanie notatki do ticketu
```bash
curl -X POST http://localhost:8080/api/v1/troubleTicket/1/note \
-H "Content-Type: application/json" \
-H "Authorization: Bearer <token>" \
-d '{"note":"Użytkownik zgłosił problem ponownie"}'
```



