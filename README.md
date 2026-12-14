# Portfolio Quest

Java 객체지향 프로그래밍을 이용한 RPG 대화형 포트폴리오 자동 생성기

## 1. 개선 대상 및 목적

기존 포트폴리오는 자기소개, 기술 스택, 연락처를 HTML에 직접 작성한 페이지였다. 새로운 소개 내용을 추가하려면 HTML을 수정해야 했다. 이번에는 소개 내용을 질문과 답변으로 나누고, Java 객체로 관리하여 NPC 대화 방식의 포트폴리오를 자동 생성하도록 개선했다. 기존 자기소개, 기술 목록, 연락처를 유지하고 이번 프로젝트의 설명을 추가했다.

- [개선 전 기존 HTML](https://github.com/chihikawa/chihikawa.github.io/blob/master/index.html)
- [기존 저장소 커밋 이력](https://github.com/chihikawa/chihikawa.github.io/commits/master/)
- [개선 후 생성된 HTML](docs/index.html)

기존 소스는 1차 과제 저장소의 커밋에 남아 있으며 수정하지 않았다. 기존 저장소의 master를 변경하면 위 링크도 변경될 수 있으므로 제출 전에 원본 커밋의 고정 링크를 추가하거나 원본 HTML을 별도 보관하는 것이 좋다.

## 2. 주요 객체와 협력

| 클래스 | 상태 | 주요 동작 |
| --- | --- | --- |
| Dialogue | ID, 질문, 답변 | `isValid()`로 유효성 검사, `hasId()`로 ID 비교 |
| Portfolio | 대화 객체 목록(ArrayList) | 등록, 중복 확인, 선택지 및 HTML 생성 |
| Main | 실행 진입점 | 대화 객체 생성 및 등록, 페이지 생성 요청 |

`Main`에서 `Dialogue` 객체를 만들고 `Portfolio.addDialogue()`를 호출한다. `Portfolio`는 `Dialogue.isValid()`와 기존 객체의 `hasId()`를 이용해 등록 가능 여부를 확인한다. 등록을 마친 뒤 `generatePages()`는 목록을 순회하며 공통 템플릿에 질문, 답변, 선택지를 넣어 HTML 파일을 생성한다. 방문자는 생성된 선택지 링크를 눌러 답변 화면으로 이동한다.

## 3. 객체지향 설계 및 규칙

- 캡슐화: 필드를 `private`으로 선언하고, 대화 목록을 외부에서 직접 수정하지 못하도록 했다. `Dialogue`의 필드는 `final`로 등록 이후 변경되지 않는다.
- 추상화 및 협력: 질문과 답변을 `Dialogue`로 표현하고, 여러 대화의 관리 및 페이지 생성을 `Portfolio`에 맡겼다.
- 규칙: 질문과 답변은 빈 값일 수 없으며 ID는 영문 소문자로 시작하고 소문자, 숫자, 하이픈만 포함할 수 있다. `index`는 시작 화면용이므로 금지한다. 중복 ID는 파일 덮어쓰기를 방지하기 위해 거부한다. 실패 시 `false`를 반환하며 기존 목록은 유지한다.

설계 결정 1: 대화 데이터를 HTML에서 분리했다. 새 질문은 `Main`에 `addDialogue()` 호출을 추가하고 다시 실행하면 모든 화면의 선택지와 답변 파일에 반영된다.

설계 결정 2: HTML 생성은 `Portfolio`에 함께 맡기고 화면 디자인은 별도 템플릿으로 분리했다. 생성 방식이 단순하고 별도 서버가 필요 없지만, 등록 및 생성 책임이 한 클래스에 모여 있다. 규모가 커지면 생성 클래스를 분리할 수 있다. 상속과 인터페이스는 서로 다른 유형의 대화가 필요하지 않아 사용하지 않았다.

## 4. 실행 및 게시 방법

JDK 21 기준이며 외부 라이브러리는 필요하지 않다.

1. IntelliJ IDEA에서 프로젝트 폴더를 Open하고 Project SDK를 Java 21로 지정한다.
2. `src` 폴더를 우클릭해 Mark Directory as → Sources Root로 지정한다. `Main.java`의 `main()`을 실행한다. 실행 설정의 Working directory는 프로젝트 최상위 폴더로 지정한다.
3. 생성된 `docs/index.html`을 브라우저에서 연다. `docs`의 다른 HTML 파일도 함께 유지한다.

또는 프로젝트 최상위 폴더의 터미널에서 다음을 실행한다.

```sh
javac -encoding UTF-8 -d out src/Dialogue.java src/Portfolio.java src/Main.java
java -cp out Main
```

새 Public GitHub 저장소에 프로젝트 파일을 업로드한 뒤 Settings → Pages → Deploy from a branch → main → /docs → Save를 선택한다. 배포 후 제공되는 URL에서 확인한다. GitHub Pages에서는 Java를 실행하지 않고 이미 생성된 HTML만 표시한다. 기존 사이트를 대체하지 않는다.

## 5. 동작 확인

JDK 21로 컴파일하고 아래 테스트 코드를 실행했다.

```sh
javac -encoding UTF-8 -d out src/Dialogue.java src/Portfolio.java src/Main.java test/PortfolioTest.java
java -cp out PortfolioTest
```

| 입력 또는 요청 | 예상 결과 | 실제 결과 |
| --- | --- | --- |
| about 질문과 답변 등록 | 목록 1개 | 통과 |
| 빈 질문 등록 | 거부, 목록 1개 유지 | 통과 |
| 빈 답변 등록 | 거부, 목록 유지 | 통과 |
| about ID 중복 등록 | 거부, 기존 답변 유지 | 통과 |
| `../outside` ID 등록 | 거부, 목록 유지 | 통과 |
| HTML 생성 | 시작 화면과 기존 답변 파일 생성 | 통과 |
| hobby 대화 추가 후 재생성 | 새 선택지와 답변 파일 생성, 목록 2개 | 통과 |
| 답변 파일 검사 | 시작 화면 링크 포함 | 통과 |

[Java 실행 결과](evidence/java-test.txt) (8개 통과) / [화면 검사 기록](evidence/browser-test.txt)

생성된 실제 포트폴리오의 HTML 5개에서 답변과 선택지 링크, 대상 파일 존재, 선택 표시를 검사했다. Chromium으로 시작 화면, 기술 답변 화면, 모바일 화면을 렌더링했다. 실행 환경의 제한으로 브라우저에서 직접 링크 클릭하는 테스트는 하지 못했으므로 제출 전 `docs/index.html`을 열고 각 선택지를 클릭하여 답변이 표시되는지, START로 복귀하는지 확인한다. 외부 링크 및 실제 GitHub Pages 게시 여부도 직접 확인해야 한다.

[시작 화면](evidence/home.png) · [기술 답변](evidence/skills.png) · [모바일](evidence/mobile.png)

## 6. 장점과 한계

같은 디자인으로 여러 질문을 추가할 수 있고 중복된 파일 이름을 예방할 수 있다. 반면 HTML을 수정하지 않고 내용을 바꾸려면 Java를 다시 실행해야 한다. 대화 삭제 시 이전 생성 파일이 남을 수 있으므로 해당 HTML을 삭제해야 한다. 브라우저에서 실시간 상태를 저장하거나 자유롭게 질문을 입력하는 게임은 아니다. 정적인 대화 선택 방식이다.

출처: 기존 개인 포트폴리오(위 링크). 외부 코드, 이미지 및 템플릿을 사용하지 않았으며, AI를 활용해 구현과 테스트 작성에 도움을 받았다. 픽셀 캐릭터는 HTML 내부 SVG로 구성했다.

+

GitHub Pages에 배포한 후 직접 웹페이지에 접속하여 네 개의 대화 선택지와 시작 화면 복귀 기능이 모두 정상적으로 작동하는 것을 확인했다.

배포 주소: https://chihikawa.github.io/2026_hufs_oop/
