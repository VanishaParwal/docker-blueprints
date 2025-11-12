# ----- STAGE 1: The "Builder" -----
# We need the full JDK (Java Development Kit) to build
FROM eclipse-temurin:17-jdk-alpine AS builder

WORKDIR /app
# 1. Copy the "blueprint" files for Maven
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
# Download dependencies
RUN ./mvnw dependency:go-offline

# 2. Copy the source code and build the .jar file
COPY src ./src
RUN ./mvnw package -DskipTests

# ----- STAGE 2: The "Production" Apartment -----
# We *only* need the JRE (Java Runtime) to run
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# 1. THE "MULTI-STAGE" TRICK
# Copy just the final .jar file from the builder
COPY --from=builder /app/target/*.jar app.jar

# 2. THE "SECURITY" TRICK
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

# 3. Run the app
CMD ["java", "-jar", "app.jar"]