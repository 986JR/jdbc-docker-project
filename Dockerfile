FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY src /app/src
COPY lib /app/lib
COPY wait-for-mysql.sh /app/wait-for-mysql.sh

RUN chmod +x /app/wait-for-mysql.sh

RUN javac -cp "lib/mysql-connector-j-9.6.0.jar" src/*.java

CMD ["sh", "/app/wait-for-mysql.sh"]