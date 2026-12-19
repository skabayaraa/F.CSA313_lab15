# Лаб 15 — Git workflow, PR review, CI

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

**Оюутны код ба нэр:** B232270145, Э.Энхсаруул

### Орчин

`results/versions.txt` (starter болон PR #1-ийн эхний build):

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

`results/versions-linux.txt` (PR #1-ийн review засвар, PR #2-ын бүх локал лог энэ Linux орчинд гарсан):

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment (build 17.0.21.1+2-1-24.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.21.1+2-1-24.04.1-Ubuntu, mixed mode, sharing)
Apache Maven 3.9.11 (3e54c93a704957b63ee3494413a2b544fd3d825b)
Maven home: /opt/maven
Java version: 17.0.21.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en_US, platform encoding: ANSI_X3.4-1968
OS name: "linux", version: "6.18.44-fc-v3140", arch: "amd64", family: "unix"
```

Хэлбэр: **ганцаарчилсан** (хамтрагчгүй) — Хэсэг 3-ын ганцаарчилсан хувилбар + AI review. GitHub: [`skabayaraa`](https://github.com/skabayaraa)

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

---

# Тайлан

## Хэсэг 1: Хамгаалагдсан main

`main` дээр **`protect-main`** нэртэй branch ruleset (Settings → Rules → Rulesets) идэвхтэй:

| Тохиргоо | Утга |
|----------|------|
| Enforcement | **Active** |
| Target | Default branch (`main`) |
| Bypass list | Хоосон |
| Require a pull request before merging | Асаалттай, Required approvals = **0** (ганцаараа хийсэн тул — GitHub автор өөрийн PR-ыг approve хийлгэдэггүй) |
| Require status checks to pass | Асаалттай, шаардлагатай check: **`build`** (GitHub Actions) |
| Require branches to be up to date before merging | Асаалттай |
| Block force pushes | Асаалттай |
| Restrict deletions | Асаалттай |

Шалгалт: `main` дээр шууд commit хийж push хийхэд GitHub татгалзсан (`results/direct-push-rejected.txt`):

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
```

Дараа нь локал commit-ыг `git reset --hard origin/main`-ээр буцаасан. Тиймээс `main`-д орсон бүх өөрчлөлт (results/, README) зөвхөн PR-аар орсон.

## Хэсэг 2-3: PR #1 — multiply, divide ба review

PR #1: https://github.com/skabayaraa/F.CSA313_lab15/pull/1 (squash merge, ногоон CI)

- `multiply` ба `divide` (`b == 0` → `IllegalArgumentException`) нэмж, 13 шинэ тест бичсэн (`assertThrows` орсон).
- Тайлбар нь Юу / Яагаад / Хэрхэн тестэлсэн гэсэн гурван хэсэгтэй.
- Review: ганцаарчилсан хувилбарын дагуу diff-ийг AI туслахад `review-checklist.md`-ийн 6 чиглэлээр review хийлгэж (`review-ai.md`), олдвор бүрийг тухайн мөрөн дээр inline сэтгэгдэл болгон тавьж, бүгдэд нь хариулсан. Хүлээн зөвшөөрсөн олдворуудыг commit `test: cover overflow edge cases and group truncation asserts (review #1-#3)`-аар зассан.

### Review-ийн олдворууд

| # | Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|--------|----------------------|---------------|
| 1 | `multiply(Integer.MAX_VALUE, 2)` overflow болж `-2` буцаана, тест алга (`Calculator.java:28`) | 1. Зөв байдал | **Зассан** — зан төлөвийг хадгалж (add/subtract-тай нийцтэй), `multiplyOverflowWrapsAround` тест нэмсэн |
| 2 | `divide(Integer.MIN_VALUE, -1)` overflow, Javadoc ба тест алга (`Calculator.java:43`) | 1. Зөв байдал | **Зассан** — Javadoc-д тайлбар, `divideMinValueByMinusOneOverflows` тест нэмсэн |
| 3 | Нэг тестэд хоёр `assertEquals`, эхнийх унавал хоёр дахь нь ажиллахгүй (`CalculatorTest.java:78`) | 2. Тестүүд | **Зассан** — `assertAll` ашигласан |
| 4 | `divideZeroByZeroThrows` нь `divideByZeroThrows`-той давхардсан уу? (`CalculatorTest.java:103`) | 2. Тестүүд | **Няцаасан** — 0/0 нь тусдаа хязгаарын тохиолдол, зардал бага |
| 5 | `ArithmeticException` ашиглах нь уламжлалт биш үү? (`Calculator.java:41`) | 5. Дизайн | **Няцаасан** (худал дохио) — даалгавар `IllegalArgumentException` шаардсан |
| 6 | Javadoc монгол, нэр англи — холимог (`Calculator.java:22`) | 3. Уншигдах байдал | **Няцаасан** (худал дохио) — курсын стандарт, starter ч ийм |
| 7 | PR-д код ба `results/` логууд холилдсон | 6. Процесс | **Няцаасан** — `main` хамгаалагдсан тул results зөвхөн PR-аар орно, кодын хэсэг ~100 мөр |

Аюулгүй байдлын (4) чиглэлээр олдвор гараагүй. AI-ийн 7 олдвороос 2 нь (≈29%) бодит худал дохио байсан — Лекц 15-ын ~25%-тай ойролцоо.

PR #2-т мөн нэг inline асуулт тавьж (`percentOf` нь `b == 0` үед 0 буцаах нь алдааг нуух уу?), даалгаврын өгсөн зан төлөв ба тестээр баримтжуулсан тул тусдаа PR-д үлдээнэ гэж хариулсан.

## Хэсэг 4: PR #2 — улаан CI-ийг зориуд үзэх

PR #2: https://github.com/skabayaraa/F.CSA313_lab15/pull/2 (squash merge)

| Commit | CI (`build`) | Локал лог |
|--------|--------------|-----------|
| `feat: percent (deliberately bad)` | ❌ failure — Checkstyle | `results/pr2-1-checkstyle.txt` |
| `style: fix checkstyle violations in percentOf` | ❌ failure — JaCoCo | `results/pr2-2-coverage.txt` |
| `test: cover percentOf including the zero-divisor branch` | ✅ success | `results/pr2-3-green.txt` |

**1-р commit — Checkstyle (6 зөрчил):**

```text
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[49,19] (naming) MethodName: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[50,9] (blocks) NeedBraces: 'if' construct must use '{}'s.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[51,17] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[51,17] (whitespace) WhitespaceAround: '*' is not preceded with whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[51,23] (whitespace) WhitespaceAround: '/' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[51,23] (whitespace) WhitespaceAround: '/' is not preceded with whitespace.
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-checkstyle-plugin:3.3.1:check (checkstyle-check) on project lab15-review-ci: You have 6 Checkstyle violations.
```

**2-р commit — JaCoCo (хэв маяг зассан, тест нэмээгүй; 17 тест бүгд давсан):**

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 17, Failures: 0, Errors: 0, Skipped: 0
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
[INFO] BUILD FAILURE
```

**3-р commit — ногоон** (`percentOf`-д `b == 0` салааг оролцуулсан 3 тест):

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 20, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

**Яагаад эхний логт JaCoCo гараагүй вэ?** Maven-ий default lifecycle үе шатуудыг дарааллаар нь ажиллуулдаг: `validate → initialize → … → compile → … → test → package → verify`. Checkstyle-ийн `check` goal нь хамгийн эхний `validate` үе шатанд холбогдсон тул зөрчил гармагц build тэр дор зогсдог. JaCoCo-гийн `prepare-agent` (`initialize`), Surefire-ийн тестүүд (`test`), JaCoCo-гийн `report`/`check` (`verify`) бүгд үүнээс хойших үе шатанд байдаг тул огт ажиллаагүй — логт тестийн болон JaCoCo-гийн мөр нэг ч алга (CI-ийн логт ч мөн адил). Хэв маягийг засахад хаалганууд нэг нэгээрээ нээгдэж, гурав дахь хаалга (хамралт) ил гарсан.

## Дүгнэлт

Review нь CI-ийн барьж чадахгүй зүйлсийг олсон: `divide(Integer.MIN_VALUE, -1)`-ийн overflow ба `multiply`-ийн overflow бол хамралт 100%, бүх тест ногоон байхад ч мэдэгдэхгүй үлдэх хязгаарын утгын цоорхой байсан — CI зөвхөн бидний бичсэн тестийг л ажиллуулдаг. Харин CI хүний амархан алгасдаг механик зүйлсийг тасралтгүй, алдаагүй барьсан: `*`, `/` орчмын зай, `{}`-гүй `if`, нэршил гэх мэт 6 зөрчлийг нэг ч алгасалгүй заасан, мөн тестгүй 3 мөрийг 0.70 гэсэн тоогоор илрүүлсэн. AI review хурдан эхний шүүлтүүр болсон ч олдворын ~29% нь худал дохио байсан тул олдвор бүрийг шүүж, үндэслэлтэй хүлээн авах/няцаах нь хүний ажил хэвээр байна. "Жижиг PR, түргэн эргэлт" зарчим батлагдсан: PR #2-ын өөрчлөлт хэдхэн мөр байсан тул улаан CI бүрийн шалтгааныг нэг харцаар олж, хэдхэн минутад засаж чадсан. Мөн хамгаалагдсан `main` нь "түр зуур шууд push хийчихье" гэх уруу таталтыг бүрмөсөн арилгаж, бүх өөрчлөлт (тайлан ч) ижил шалгалтаар орох баталгаа өгсөн. Commit бүрийн Checks түүх PR-д хадгалагддаг нь алдаа хэзээ, яагаад гарсныг дараа нь нотлох баримт болж байна. Энэ процессыг (хамгаалагдсан main + CI хаалга + checklist-тэй review) курсын төслүүддээ, ялангуяа багаар ажиллахдаа заавал хэрэглэнэ.

## Commit түүх (ажлын урсгал)

`main` хамгаалагдсан тул өөрчлөлт бүр feature branch → PR → CI → squash merge замаар орсон. `main` дээр PR бүр нэг squash commit болж харагдах ба PR доторх commit бүр (Checks-ийн хамт) feature branch-д хадгалагдаж байна — branch-уудыг устгаагүй. `git log --all --graph --oneline`:

```text
* docs: lab 15 report (#3)                                  <- main
| * docs: lab 15 report in README                           (docs/report)
|/
* feat: percentOf with tests (#2)                           <- main
| * test: cover percentOf including the zero-divisor branch (feature/percent)  ✅ build
| * style: fix checkstyle violations in percentOf                              ❌ build (JaCoCo)
| * feat: percent (deliberately bad)                                           ❌ build (Checkstyle)
|/
* feat: multiply and divide with tests (#1)                 <- main
| * docs: add tool versions of the Linux environment used for later logs       ✅ build
| * test: cover overflow edge cases and group truncation asserts (review #1-#3) ✅ build
| * docs: add log of rejected direct push to main                              ✅ build
| * docs: add student info and tool versions to README
| * feat: multiply and divide with tests
| * docs: add build results of the starter project          (feature/multiply-divide)
|/
* chore: starter project with CI gates                      <- main (анхны push)
```

PR #1-ийн эхний гурван commit-д Checks байхгүй нь CI зөвхөн `pull_request` ба `main` руу push хийхэд ажилладагтай холбоотой: эдгээр нь PR нээгдэхээс өмнө push хийгдсэн. PR нээгдсэнээс хойшхи commit бүр `build` шалгалттай.
