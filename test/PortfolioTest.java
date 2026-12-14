import java.nio.file.Files;
import java.nio.file.Path;

public class PortfolioTest {
    public static void main(String[] args) throws Exception {
        Portfolio portfolio = new Portfolio();
        boolean added = portfolio.addDialogue(new Dialogue("about", "자기소개", "학생입니다."));
        check("정상 등록", added && portfolio.getCount() == 1);

        boolean empty = portfolio.addDialogue(new Dialogue("empty", " ", "답변"));
        check("빈 질문 거부 및 상태 유지", !empty && portfolio.getCount() == 1);
        boolean noAnswer = portfolio.addDialogue(new Dialogue("blank", "질문", ""));
        check("빈 답변 거부", !noAnswer && portfolio.getCount() == 1);
        boolean duplicate = portfolio.addDialogue(new Dialogue("about", "다른 질문", "다른 답변"));
        check("중복 ID 거부 및 상태 유지", !duplicate && portfolio.getCount() == 1);
        boolean badId = portfolio.addDialogue(new Dialogue("../outside", "질문", "답변"));
        check("잘못된 ID 거부", !badId && portfolio.getCount() == 1);

        Path output = Files.createTempDirectory("portfolio-test-");
        portfolio.generatePages(Path.of("template/page.html"), output);
        String about = Files.readString(output.resolve("about.html"));
        check("HTML 생성 및 기존 답변 유지", about.contains("학생입니다.")
                && !about.contains("다른 답변") && Files.exists(output.resolve("index.html")));

        portfolio.addDialogue(new Dialogue("hobby", "취미", "책 읽기 & 게임"));
        portfolio.generatePages(Path.of("template/page.html"), output);
        String home = Files.readString(output.resolve("index.html"));
        String hobby = Files.readString(output.resolve("hobby.html"));
        check("새 대화 추가 및 재생성", portfolio.getCount() == 2
                && home.contains("hobby.html") && home.contains("2 TOPICS")
                && hobby.contains("책 읽기 &amp; 게임"));
        check("초기 화면으로 돌아가는 링크", hobby.contains("href=\"index.html\""));
        System.out.println("8개 테스트 통과");
    }

    private static void check(String name, boolean passed) {
        if (!passed) {
            throw new AssertionError(name);
        }
        System.out.println("PASS: " + name);
    }
}
