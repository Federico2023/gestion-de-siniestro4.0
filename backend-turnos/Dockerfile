# Usamos JDK 17
FROM openjdk:17-jdk-slim

# Instalar Maven
RUN apt-get update && apt-get install -y maven

# Crear directorio de la app
WORKDIR /app

# Copiar todo el proyecto
COPY . .

# Build de la app sin tests
RUN mvn clean package -DskipTests

# Puerto que va a usar la app
ENV PORT=10000

# Comando para ejecutar la app
CMD ["java", "-jar", "target/backend-turnos-0.0.1-SNAPSHOT.jar"]
