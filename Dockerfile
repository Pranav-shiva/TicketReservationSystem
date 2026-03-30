FROM eclipse-temurin:17

WORKDIR /app

# Copy all source code
COPY src/main/java /app

# Compile all Java files
RUN javac vit/devops/macse639/ticketreservationsystem/*.java

# Run main class
CMD ["java", "vit.devops.macse639.ticketreservationsystem.Main"]