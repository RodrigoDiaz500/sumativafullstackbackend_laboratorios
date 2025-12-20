# Usamos una JDK ligera
FROM eclipse-temurin:17-jdk-alpine

# Argumento para copiar el JAR
ARG JAR_FILE=target/*.jar

# Copiamos el JAR construido al contenedor
COPY ${JAR_FILE} app.jar

# Comando para ejecutar el microservicio
ENTRYPOINT ["java","-jar","/app.jar"]
