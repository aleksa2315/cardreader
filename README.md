# RFID Render Service

Jednostavan Spring Boot REST servis za RFID proveru pristupa.

## Request
`POST /api/access/check`

```json
{
  "cardId": "123456"
}
```

## Response
```json
{
  "cardId": "123456",
  "allowed": 1
}
```

## Lokalno pokretanje
```bash
mvn clean package
java -jar target/rfid-render-service.jar
```

## Docker lokalno
```bash
docker build -t rfid-render-service .
docker run -p 10000:10000 -e PORT=10000 rfid-render-service
```
