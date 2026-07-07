# URL Shortener - Running Steps

## 1) Run
```bash
cd "07-url-shortener"
mvn spring-boot:run
```

## 2) App
- Base URL: `http://localhost:8087`
- H2 console: `http://localhost:8087/h2-console`

## 3) Quick test
Create short URL:
```bash
Invoke-RestMethod -Method Post -Uri http://localhost:8087/api/shorten -Headers @{"Content-Type"='application/json'} -Body '{"originalUrl":"https://example.com"}'
```

