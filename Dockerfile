# 1. React 프론트엔드 빌드
FROM node:22-alpine AS frontend-builder
WORKDIR /frontend
COPY frontend/package*.json ./
RUN npm install
COPY frontend/ ./
RUN npm run build

# 2. Spring Boot 빌드 (React 빌드 결과물을 static 폴더에 포함)
FROM eclipse-temurin:21-jdk AS backend-builder
WORKDIR /backend
COPY backend/ ./
COPY --from=frontend-builder /frontend/dist/ ./src/main/resources/static/
RUN chmod +x gradlew && ./gradlew bootJar -x test --no-daemon \
    && cp $(ls build/libs/*.jar | grep -v 'plain\.jar') app.jar

# 3. 최종 실행 이미지 (Render 무료 티어 512MB RAM에 맞춰 힙 메모리 제한)
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=backend-builder /backend/app.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-Xmx300m", "-jar", "app.jar"]