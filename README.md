# Bajaj Finserv Health | Qualifier 1 | JAVA

A Spring Boot automation that:
1. Generates a webhook and JWT on startup
2. Picks the SQL question (odd/even last two digits of `regNo`)
3. Submits the **final SQL query** using the JWT Authorization header

## Prereqs
- JDK 17+
- Maven 3.8+
- Internet access (to call BFH APIs)

## Configure
Edit `src/main/resources/application.yml`:
```yaml
bfh:
  name: "Your Name"
  regNo: "REG12347"   # set your real regNo
  email: "you@example.com"
```

## Run
```bash
mvn -q -DskipTests spring-boot:run
```
or build a JAR:
```bash
mvn -q -DskipTests clean package
java -jar target/bfh-java-qualifier-0.0.1-SNAPSHOT.jar
```

## Where to put your SQL
Open `src/main/java/com/example/bfh/service/SqlSolver.java` and replace the `solveSql(...)` TODO return value with your **final SQL** (as a single-line string). The app will automatically submit that query to the webhook returned by the first API, or fallback to the fixed `/hiring/testWebhook/JAVA` endpoint if webhook is absent.

## Notes
- The Authorization header will be set to `"Bearer <accessToken>"` unless the token already starts with `Bearer`.
- Logs will show which question URL was picked based on `regNo`.
- No controller endpoints are exposed; the whole flow runs on startup.
