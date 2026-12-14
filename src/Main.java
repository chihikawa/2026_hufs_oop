import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        Portfolio portfolio = new Portfolio();
        portfolio.addDialogue(new Dialogue("about", "자기소개를 해 주세요.",
                "한국외국어대학교 컴퓨터공학과에 재학 중입니다.\n웹 개발을 중심으로 공부하고 있습니다."));
        portfolio.addDialogue(new Dialogue("skills", "어떤 기술을 공부했나요?",
                "Backend : Java, Spring Boot, Spring MVC, MySQL, JSP\n"
                + "Frontend : React, HTML, CSS, JavaScript\n"
                + "Tools : Git, GitHub"));
        portfolio.addDialogue(new Dialogue("project", "이 페이지는 어떻게 만들었나요?",
                "Java로 대화 데이터를 관리하고 HTML을 자동 생성하는 프로젝트입니다.\n"
                + "객체지향 프로그래밍을 적용해 기존 포트폴리오를 RPG 대화창처럼 개선했습니다."));
        portfolio.addDialogue(new Dialogue("contact", "어떻게 연락할 수 있나요?",
                "GitHub 또는 학교 이메일로 연락할 수 있습니다.\n아래 연락처 링크를 이용해 주세요."));

        portfolio.generatePages(Path.of("template/page.html"), Path.of("docs"));
        System.out.println("대화 " + portfolio.getCount() + "개 등록 완료");
        System.out.println("docs/index.html 생성 완료");
    }
}
