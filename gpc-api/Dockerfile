# ---------- Etapa 1: compila o projeto ----------
FROM eclipse-temurin:25-jdk AS build
WORKDIR /app
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw -B -q dependency:go-offline
COPY src/ src/
RUN ./mvnw -B -q package -DskipTests

# ---------- Etapa 2: imagem final, só com o JRE ----------
FROM eclipse-temurin:25-jre
WORKDIR /app
RUN groupadd --system gpc && useradd --system --gid gpc --no-create-home gpc
COPY --from=build /app/target/*.jar app.jar
RUN chown gpc:gpc app.jar
USER gpc
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]
