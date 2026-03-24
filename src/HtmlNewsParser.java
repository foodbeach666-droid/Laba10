import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.FileWriter;
import java.io.IOException;
public class HtmlNewsParser {
    private static final String URL = "http://fat.urfu.ru/index.html";
    private static final String OUTPUT_FILE = "news.txt";
    public static void main(String[] args) {
        Document doc = getDocumentWithRetry(URL, 3);
        if (doc == null) {
            System.out.println("Не удалось получить страницу после нескольких попыток.");
            return;
        }
        try {
            parseAndSaveNews(doc);
            System.out.println("Новости успешно сохранены в файл: " + OUTPUT_FILE);
        } catch (IOException e) {
            System.out.println("Ошибка при записи в файл: " + e.getMessage());
        }
    }
    private static Document getDocumentWithRetry(String url, int maxAttempts) {
        int attempt = 0;
        while (attempt < maxAttempts) {
            try {
                System.out.println("Подключение к сайту, попытка " + (attempt + 1));
                return Jsoup.connect(url)
                        .timeout(5000)
                        .get();
            } catch (IOException e) {
                System.out.println("Ошибка при получении HTML: " + e.getMessage());
                attempt++;
                if (attempt < maxAttempts) {
                    System.out.println("Пробуем переподключиться...");
                }
            }
        }
        return null;
    }
    private static void parseAndSaveNews(Document doc) throws IOException {
        Elements newsBlocks = doc.getElementsByClass("block");
        try (FileWriter writer = new FileWriter(OUTPUT_FILE)) {
            for (Element block : newsBlocks) {
                Elements newsItems = block.getElementsByClass("blocktitle");
                Elements dates = block.getElementsByClass("blockdate");
                for (int i = 0; i < newsItems.size(); i++) {
                    String title = newsItems.get(i).text();
                    String date = (i < dates.size()) ? dates.get(i).text() : "Дата не найдена";
                    System.out.println("Тема: " + title);
                    System.out.println("Дата: " + date);
                    System.out.println("-------------------------");
                    writer.write("Тема: " + title + System.lineSeparator());
                    writer.write("Дата: " + date + System.lineSeparator());
                    writer.write("-------------------------" + System.lineSeparator());
                }
            }
        }
    }
}

