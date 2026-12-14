import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Portfolio {
    private final ArrayList<Dialogue> dialogues = new ArrayList<>();

    // 잘못된 대화나 중복 ID는 목록에 넣지 않는다.
    public boolean addDialogue(Dialogue dialogue) {
        if (dialogue == null || !dialogue.isValid()) {
            return false;
        }
        for (Dialogue item : dialogues) {
            if (item.hasId(dialogue.getId())) {
                return false;
            }
        }
        dialogues.add(dialogue);
        return true;
    }

    public int getCount() {
        return dialogues.size();
    }

    // 텍스트에 HTML 특수 문자가 있어도 그대로 표시한다.
    private String escape(String text) {
        return text.replace("&", "&amp;")
                .replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    private String makeChoices(String selectedId) {
        String html = "";
        for (Dialogue item : dialogues) {
            String selected = "";
            if (item.hasId(selectedId)) {
                selected = " class=\"selected\" aria-current=\"page\"";
            }
            html += "<a href=\"" + item.getId() + ".html\"" + selected + ">"
                    + escape(item.getQuestion()) + "</a>\n";
        }
        return html;
    }

    private void writePage(String template, Path folder, String id,
                           String question, String answer) throws IOException {
        String html = template.replace("{{QUESTION}}", escape(question))
                .replace("{{ANSWER}}", escape(answer))
                .replace("{{CHOICES}}", makeChoices(id))
                .replace("{{COUNT}}", String.valueOf(getCount()));
        Files.writeString(folder.resolve(id + ".html"), html);
    }

    // 첫 화면과 각 질문의 답변 화면을 같은 템플릿으로 생성한다.
    public void generatePages(Path templatePath, Path folder) throws IOException {
        String template = Files.readString(templatePath);
        Files.createDirectories(folder);
        writePage(template, folder, "index", "WELCOME",
                "안녕하세요! 저는 Chaeha입니다.\n아래에서 궁금한 것을 선택해 주세요.");
        for (Dialogue item : dialogues) {
            writePage(template, folder, item.getId(),
                    item.getQuestion(), item.getAnswer());
        }
    }
}
