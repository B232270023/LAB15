# Лаб 15 — Git workflow, PR review ба CI

- **Овог нэр:** Отгондорж Шинэбаяр
- **Оюутны код:** B232270023
- **Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест, 2026
- **Гүйцэтгэлийн хэлбэр:** Ганцаарчилсан, AI тусламжтай review

## Ажлын орчин

`results/versions.txt` файлын гаралт:

```text
java version "23.0.1" 2024-10-15
Java(TM) SE Runtime Environment (build 23.0.1+11-39)
Java HotSpot(TM) 64-Bit Server VM (build 23.0.1+11-39, mixed mode, sharing)
Apache Maven 3.9.9 (8e8579a9e76f7d015ee5ec7bfcdc97d260186937)
Maven home: C:\Program Files\apache-maven-3.9.9-bin\apache-maven-3.9.9
Java version: 23.0.1, vendor: Oracle Corporation, runtime: C:\Program Files\Java\jdk-23
Default locale: en_US, platform encoding: UTF-8
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

Локал JDK 23-аар `maven.compiler.release=17` тохиргоотой кодыг хөрвүүлсэн. GitHub Actions нь Ubuntu runner дээр Temurin JDK 17 ашиглан `mvn -B verify` ажиллуулдаг.

## Хэсэг 1 — GitHub репо ба main хамгаалалт

Starter төслийг `main` branch-д оруулж, анхны [GitHub Actions build](https://github.com/B232270023/LAB15/actions/runs/50242184091)-ийг амжилттай дуусгав. [Локал лог](results/mvn-verify-start.txt)-т Checkstyle 0 зөрчил, 4 тест амжилттай болон JaCoCo шалгалт хангагдсаныг харж болно.

[Protect main ruleset](https://github.com/B232270023/LAB15/rules?ref=refs%2Fheads%2Fmain) дараах тохиргоотой.

| Тохиргоо | Утга |
| --- | --- |
| Target branch | `main` |
| Enforcement | Active |
| Require a pull request before merging | Enabled |
| Required approvals | 0 (ганцаарчилсан) |
| Required status checks | `build` |
| Require branches to be up to date | Enabled |
| Block force pushes | Enabled |
| Bypass list | Хоосон |

Main branch дээр түр commit хийж push туршихад GitHub хамгаалалт дараах мөрүүдээр татгалзав. Бүрэн нотолгоо [results/direct-push-rejected.txt](results/direct-push-rejected.txt)-д байна.

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
```

Туршилтын локал commit-ийг буцааж, цаашдын бүх өөрчлөлтийг Pull Request-аар оруулсан.

## Хэсэг 2–3 — PR #1: multiply, divide ба code review

[PR #1 — feat: multiply and divide with tests](https://github.com/B232270023/LAB15/pull/1) нь `feature/multiply-divide` branch-аас `main` руу squash merge хийгдсэн. `multiply` ба `divide` метод, эерэг болон сөрөг тоо, тэг, бүхэл тоон хуваалтын таслалт, `assertThrows`-оор тэг хуваагчийн exception шалгах тестүүдийг нэмсэн.

Анхны локал болон [PR-ийн CI](https://github.com/B232270023/LAB15/actions/runs/50243236273) 10 тесттэй ногоон болсон. PR-ийг 14:50:33-д нээж, нэг цагийн завсарлагын дараа 15:51:19 болон 15:52:33-д AI review болон AI тусламжтай author review-г inline хэлбэрээр бүртгэсэн. Оюутан AI-ийн А1, А3 саналыг хэрэгжүүлэх, А2 саналыг үндэслэлтэй няцаах шийдвэр өгсөн. AI-ийн бүрэн гаралт [review-ai.md](review-ai.md)-д байна.

| Review-ийн олдвор | Checklist-ийн чиглэл | Авторын хариу |
| --- | --- | --- |
| [А1. Divide-ийн Javadoc таслалт, exception-ийг тайлбарлаагүй](https://github.com/B232270023/LAB15/pull/1#discussion_r4974445877) | Readability | Зөвшөөрсөн. Javadoc-д таслалт болон `@throws` нэмсэн. |
| [А2. Integer.MAX_VALUE * 2 үед overflow үүснэ](https://github.com/B232270023/LAB15/pull/1#discussion_r4974445883) | Correctness | Няцаасан. Удирдамж тусгай overflow бодлого шаардаагүй бөгөөд add/subtract-тай нийцүүлэн Java int-ийн семантикийг хадгалсан. |
| [А3. Сөрөг хуваагч болон тэг хүртвэрийн тест дутуу](https://github.com/B232270023/LAB15/pull/1#discussion_r4974445913) | Tests | Зөвшөөрсөн. `divideNegativeDivisor`, `divideZeroDividend` нэмсэн. |
| [Хоёр сөрөг тооны үржвэрийг шалгаагүй](https://github.com/B232270023/LAB15/pull/1#discussion_r4974459380) | Tests, Correctness | Зөвшөөрсөн. `multiplyTwoNegatives` тест нэмсэн. |
| [Exception-ийн мессежийн баталгаажуулалт дутуу](https://github.com/B232270023/LAB15/pull/1#discussion_r4974459384) | Tests | Зөвшөөрсөн. `assertThrows`-оор авсан exception-ийн `getMessage()`-ийг шалгасан. |

Олдвор бүрт GitHub дээр inline хариулт бичиж, `eb4e57e` commit-д дөрвөн засвар оруулсан. [Эцсийн CI](https://github.com/B232270023/LAB15/actions/runs/50251868885) ногоон, [локал verify](results/mvn-verify-pr1.txt)-д 13 тест амжилттай байна.

## Хэсэг 4 — PR #2: CI-ийн улаан ба ногоон түүх

[PR #2 — feat: percentOf and CI gate demonstration](https://github.com/B232270023/LAB15/pull/2) нь `feature/percent` branch-аас `main` руу merge хийгдсэн. Commit бүрийн GitHub Actions түүх болон локал логийн үр дүнг холбож үзүүлэв.

| Commit | CI үр дүн | Локал нотолгоо |
| --- | --- | --- |
| `b08e9a4` — зориуд муу percent | [Улаан: Checkstyle](https://github.com/B232270023/LAB15/actions/runs/50253174070) | [pr2-1-checkstyle.txt](results/pr2-1-checkstyle.txt) |
| `9cf71ac` — хэв маягийг зассан | [Улаан: JaCoCo](https://github.com/B232270023/LAB15/actions/runs/50254407999) | [pr2-2-coverage.txt](results/pr2-2-coverage.txt) |
| `072d550` — percentOf-ийн 3 тест | [Ногоон: бүх хаалга](https://github.com/B232270023/LAB15/actions/runs/50255676792) | [pr2-3-green.txt](results/pr2-3-green.txt) |

### 1-р commit — Checkstyle улаан

Зориуд `Percent_Of` нэр, хаалтгүй `if`, зайгүй `*` ба `/` оператор бүхий код нэмэв.

```text
[ERROR] src\main\java\mn\edu\must\sqat\Calculator.java:[37,19] (naming) MethodName: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'.
[ERROR] src\main\java\mn\edu\must\sqat\Calculator.java:[38,9] (blocks) NeedBraces: 'if' construct must use '{}'s.
[ERROR] src\main\java\mn\edu\must\sqat\Calculator.java:[39,17] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
[ERROR] src\main\java\mn\edu\must\sqat\Calculator.java:[39,17] (whitespace) WhitespaceAround: '*' is not preceded with whitespace.
[ERROR] src\main\java\mn\edu\must\sqat\Calculator.java:[39,23] (whitespace) WhitespaceAround: '/' is not followed by whitespace.
[ERROR] src\main\java\mn\edu\must\sqat\Calculator.java:[39,23] (whitespace) WhitespaceAround: '/' is not preceded with whitespace.
[INFO] BUILD FAILURE
```

Нийт 6 Checkstyle зөрчил гарсан. `build` check улаан болсон үед GitHub merge төлөвийг `blocked` гэж харуулсан.

Checkstyle нь Maven lifecycle-ийн `validate` үе шатанд ажилладаг. Build энэ үед тасалдсан учраас `test` үеийн Surefire болон `verify` үеийн JaCoCo ажиллах хүртэл хүрээгүй. Иймээс эхний логт JaCoCo-ийн coverage мөр байхгүй.

### 2-р commit — JaCoCo улаан

Методын нэрийг `percentOf` болгон өөрчилж, `if`-д `{}` хаалт, операторын хоёр талд зай нэмсэн. Шинэ тест хараахан нэмээгүй тул локал логт дараах үр дүн гарсан.

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
[INFO] BUILD FAILURE
```

Хамралт 70% байсан тул JaCoCo-ийн 80%-ийн босго хангагдаагүй. GitHub Actions дахин улаан болж merge блоклогдсон.

### 3-р commit — Ногоон

25%-ийн энгийн үр дүн, 1/3-ийн бутархай хувь болон тэг хуваарийн салааны тестүүдийг нэмсэн.

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 16, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

JaCoCo тайланд `Calculator`-ийн 10 мөрөөс 10, 4 салаанаас 4 хамрагдсан буюу 100% line/branch coverage гарсан. [PR #2 review](https://github.com/B232270023/LAB15/pull/2#pullrequestreview-6407072434)-ийн дараа гурван commit-ийн түүхийг хадгалан merge хийсэн.

## Дүгнэлт

Кодын review-ээр CI-ийн ногоон үр дүнтэй байсан ч API-ийн тайлбар дутуу, нэмэлт хязгаарын тестүүд шаардлагатай байгааг илрүүлсэн. AI тусламжтай review-ийн санал тус бүрт шаардлага болон одоо байгаа үйлдлүүдийн нийцлийг харгалзан шийдвэр гаргасан. Checkstyle нь хүний гараар шалгахад амархан орхигдож болох хэв маягийн зургаан зөрчлийг тогтвортой илрүүлсэн. JaCoCo нь бүх 13 тест амжилттай байсан ч тестгүй шинэ методын мөрүүдийг тооцож 70%-ийн хамралтаар build-ийг унагасан. Main branch-ийн хамгаалалт эдгээр улаан build-ийг merge хийхээс сэргийлж байгааг баталгаажуулсан. Жижиг кодын өөрчлөлтийг үе шаттай commit хийснээр аль хаалга ямар шалтгаанаар унасныг шууд ялгаж, засварыг хурдан шалгах боломжтой болсон. Цаашид курсын төслүүдэд feature branch, PR review, автомат тест, хамралтын босготой CI-г ашиглах нь чанарын алдааг эрт илрүүлэхэд тустай.
