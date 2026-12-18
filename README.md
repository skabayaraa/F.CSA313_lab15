# Лаб 15 — Git workflow, PR review, CI

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

**Оюутны код ба нэр:** B232270145, Э.Энхсаруул

### Орчин (`results/versions.txt`)

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.9 (8e8579a9e76f7d015ee5ec7bfcdc97d260186937)
Maven home: C:\Users\user\AppData\Local\Temp\claude\s\482607922289\scratchpad\maven-home\apache-maven-3.9.9
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: C:\Users\user\AppData\Local\Temp\claude\s\482607922289\scratchpad\jdk17\jdk-17.0.21.1+2
Default locale: en_US, platform encoding: Cp1252
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

Maven төсөл: энгийн тооны машин + гурван хаалгатай CI.

## CI-ийн хаалганууд (`mvn -B verify`)

1. **Checkstyle** — кодын хэв маяг (`checkstyle.xml`), зөрчил байвал шууд улаан
2. **Surefire** — нэгжийн тестүүд, нэг ч тест унавал улаан
3. **JaCoCo** — шугамын хамралт **80%-иас доош** бол улаан

## Локал ажиллуулах

```bash
mvn verify
```

## Ажлын урсгал

Шууд `main`-д push хийхгүй! Feature branch -> PR -> review -> CI ногоон -> merge.
Дэлгэрэнгүйг лабораторийн удирдамжаас харна уу.

## Review

PR бүрийг `review-checklist.md`-ээр шалгана.
