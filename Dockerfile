# ── Etapa 1: Build ──────────────────────────────────────────
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copia el pom primero para aprovechar el cache de capas
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copia el código fuente y compila
COPY src ./src
RUN mvn clean package -DskipTests -B

# ── Etapa 2: Runtime ─────────────────────────────────────────
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copia solo el JAR generado
COPY --from=build /app/target/*.jar app.jar

# Render usa el puerto 10000 por defecto, pero Spring escucha en 8080
# La variable PORT la inyecta Render automáticamente
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "-Dserver.port=${PORT:-8080}", "app.jar"]