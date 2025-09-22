FROM openjdk:17-jre-slim AS runtime
WORKDIR /app
COPY *.jar app.jar  # 复制Maven生成的JAR包
COPY conf/ ./conf  # 复制配置文件（需提前放入target目录）
COPY lib/ ./lib  # 复制依赖文件
EXPOSE 8080
ENTRYPOINT ["java", "-cp", "lib/*", "-Dconfig.dir=/app/conf", "-jar", "/app/app.jar"]
