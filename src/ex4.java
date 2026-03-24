import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Elements;
import java.io.IOException;
import java.util.List;
public class ex4 {
    public static void main(String[] args) {
        try {
            Document doc = Jsoup.connect("http://fat.urfu.ru/index.html").get();
            Elements newsParent = doc.select(
                    "body > table > tbody > tr > td > div > table > " +
                            "tbody > tr:nth-child(3) > td:nth-child(3) > table > tbody > " +
                            "tr:nth-child(1)"
            );
            if (newsParent.size() == 0) return;
            List<Node> nodes = newsParent.get(0).childNodes();
            for (int i = 1; i < 20; i++) {
                if (i % 2 != 0 && i < nodes.size()) {
                    Element element = (Element) nodes.get(i);
                    Elements title = element.getElementsByClass("blocktitle");
                    Elements date = element.getElementsByClass("blockdate");
                    if (!title.isEmpty()) {
                        System.out.println("Тема : " + title.get(0).childNodes().get(0));
                    }
                    if (!date.isEmpty()) {
                        System.out.println("Дата : " + date.get(0).childNodes().get(0));
                    }
                    System.out.println();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
