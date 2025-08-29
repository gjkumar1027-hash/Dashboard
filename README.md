# CIB Client360 - Hackathon

## Run locally
1. Place your dataset as CSV at `src/main/resources/data/clients.csv` (already included).
2. mvn clean package
3. java -jar target/cib-client360-0.0.1-SNAPSHOT.jar
4. Open http://localhost:8080

## Features
- Vanilla JS frontend + Spring Boot backend (Java 8 compatible)
- Uses your dataset from clients.csv
- Risk scoring + audit-ready commentary

## Next steps
- Replace CommentGenerator with AI service / Drools
- Add external feeds (news, regulators)
- Add trend visualizations with Chart.js
