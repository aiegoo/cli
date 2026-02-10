import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    private List<Article> articles;
    private Scanner scanner;
    private Rq rq;

    public App() {
        this.articles = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.rq = new Rq(scanner);
    }

    public void run() {
        System.out.println("== Simple Article Management System ==");
        
        while (true) {
            System.out.print("Command: ");
            String command = rq.getCommand();
            
            if (command.equals("exit")) {
                System.out.println("Goodbye!");
                break;
            } else if (command.equals("add")) {
                addArticle();
            } else if (command.equals("list")) {
                listArticles();
            } else {
                System.out.println("Unknown command: " + command);
            }
        }
        
        scanner.close();
    }

    private void addArticle() {
        System.out.print("Title: ");
        String title = rq.getString();
        
        System.out.print("Content: ");
        String content = rq.getString();
        
        Article article = new Article(articles.size() + 1, title, content);
        articles.add(article);
        
        System.out.println("Article #" + article.getId() + " created.");
    }

    private void listArticles() {
        if (articles.isEmpty()) {
            System.out.println("No articles found.");
            return;
        }
        
        System.out.println("== Article List ==");
        for (Article article : articles) {
            System.out.println(article);
        }
    }
}
