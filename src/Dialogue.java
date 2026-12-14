public class Dialogue {
    private final String id;
    private final String question;
    private final String answer;

    public Dialogue(String id, String question, String answer) {
        this.id = id;
        this.question = question;
        this.answer = answer;
    }

    public String getId() { return id; }
    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }

    // 파일 이름과 질문, 답변의 규칙을 확인한다.
    public boolean isValid() {
        return id != null && id.matches("[a-z][a-z0-9-]*")
                && !id.equals("index")
                && question != null && !question.isBlank()
                && answer != null && !answer.isBlank();
    }

    public boolean hasId(String id) {
        return this.id.equals(id);
    }
}
