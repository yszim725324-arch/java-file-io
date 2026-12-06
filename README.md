# Java File I/O CI 실습

Java_CICD_File_IO.pdf 기준 Level1~2. Java25/Gradle9.9.2/JUnit6.0.2/Jackson2.20.1/JaCoCo0.8.14.
각 level 폴더는 독립적인 Gradle 프로젝트입니다. PDF의 클래스·파일 구조를 유지하고 한 저장소에5개 폴더로 모았습니다.

| 폴더 | PDF | 내용 |
|---|---|---|
| level-01-text | 14~21 | TextStore UTF-8 한글 round-trip, 없는파일 |
| level-02-csv | 22~30 | Student record, CsvStore 헤더/필드/줄번호/cause |
| level-03-json | 31~38 | JsonStore, Jackson 엄격한 역직렬화, round-trip |
| level-04-exceptions | 39~44 | 숫자/열/헤더/누락필드/점수 범위/빈파일 예외 |
| level-05-isolated-ci | 45~55 | 읽기전용 fixture → TempDir 복사, OS matrix, 보고서 |

## 실행
JDK25 JAVA_HOME 설정 후 원하는 level에서:
```powershell
cd level-05-isolated-ci
.\gradlew.bat clean build
.\gradlew.bat run
```
Linux/macOS는 `./gradlew`. 저장소 CI는 모든 level을 각각 빌드하며 L5부터 Ubuntu/Windows를 모두 검사합니다.
텍스트→CSV→JSON 이전 레벨 코드는 다음 레벨의 독립 프로젝트에 포함하여 회귀검증합니다.
모든 파일 테스트는 @TempDir를 사용하며 생성 data/와 build/는 커밋하지 않습니다.
CSV는 수업과 같이 쉼표/따옴표/개행을 포함하는 필드를 지원하지 않습니다.
학생 데이터는 수업의 가상 예제입니다. fixture 원본은 테스트가 수정하지 않습니다.

## 실패 재현
각 레벨에서 저장문자열 변경/점수파싱0/JSON빈목록/점수검증생략/fixture점수변경을
실제 빌드로 검출한 뒤 원상복구했습니다. 실패·수정 커밋을 각각 푸시해 CI 기록을 남겼습니다.
실제 실행 링크와 테스트 수는 VALIDATION.md에 기록합니다.
