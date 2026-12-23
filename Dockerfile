FROM eclipse-temurin:25-jdk AS build
WORKDIR /src
COPY gradlew build.gradle settings.gradle ./
COPY gradle gradle
COPY src src
RUN ./gradlew --no-daemon test installDist

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /src/build/install/btc-wallet-finder/lib lib
USER 65534:65534
ENTRYPOINT ["java", "-cp", "lib/*", "btc.wallet.finder.Application"]
