import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    private final Scanner scanner = new Scanner(System.in);
    private final ArrayList<Article> articles = new ArrayList<>();
    private int lastId = 0;

    public void run() {
        System.out.println("== Java CLI Board ==");
        while (true) {
            System.out.print("명령어: ");
            String input = scanner.nextLine();

            Rq rq = new Rq(input);
            String action = rq.getAction();

            switch (action) {
                case "write":
                    writeArticle();
                    break;
                case "list":
                    listArticles();
                    break;
                case "detail":
                    showDetail(rq.getIntParam(1, -1));
                    break;
                case "update":
                    updateArticle(rq.getIntParam(1, -1));
                    break;
                case "delete":
                    deleteArticle(rq.getIntParam(1, -1));
                    break;
                case "exit":
                    System.out.println("프로그램을 종료합니다.");
                    return;
                default:
                    System.out.println("알 수 없는 명령어입니다.");
            }
        }
    }

    private void writeArticle() {
        System.out.print("제목: ");
        String title = scanner.nextLine();
        System.out.print("내용: ");
        String content = scanner.nextLine();

        Article article = new Article(++lastId, title, content, getCurrentDate());
        articles.add(article);

        System.out.println("=> 게시글이 등록되었습니다.");
    }

    private void listArticles() {
        System.out.println("번호 | 제목 | 등록일");
        System.out.println("--------------------");

        for (int i = articles.size() - 1; i >= 0; i--) {
            Article a = articles.get(i);
            System.out.printf("%d | %s | %s%n", a.id, a.title, a.regDate);
        }
    }

    private void showDetail(int id) {
        Article a = findById(id);
        if (a == null) {
            System.out.println("해당 게시글이 존재하지 않습니다.");
            return;
        }

        System.out.println("번호: " + a.id);
        System.out.println("제목: " + a.title);
        System.out.println("내용: " + a.content);
        System.out.println("등록일: " + a.regDate);
    }

    private void updateArticle(int id) {
        Article a = findById(id);
        if (a == null) {
            System.out.println("해당 게시글이 존재하지 않습니다.");
            return;
        }

        System.out.print("제목 (현재: " + a.title + "): ");
        a.title = scanner.nextLine();
        System.out.print("내용 (현재: " + a.content + "): ");
        a.content = scanner.nextLine();

        System.out.println("=> 게시글이 수정되었습니다.");
    }

    private void deleteArticle(int id) {
        Article a = findById(id);
        if (a == null) {
            System.out.println("해당 게시글이 존재하지 않습니다.");
            return;
        }

        articles.remove(a);
        System.out.println("=> 게시글이 삭제되었습니다.");
    }

    private Article findById(int id) {
        for (Article a : articles) {
            if (a.id == id) return a;
        }
        return null;
    }

    private String getCurrentDate() {
        return LocalDate.now().toString();
    }
}
