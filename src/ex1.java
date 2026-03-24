import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
public class ex1 {
    public static void main(String[] args) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();
            Element rootElement = doc.createElement("library");
            doc.appendChild(rootElement);
            Element book1 = doc.createElement("book");
            rootElement.appendChild(book1);
            Element title1 = doc.createElement("title");
            title1.setTextContent("Война и мир");
            book1.appendChild(title1);
            Element author1 = doc.createElement("author");
            author1.setTextContent("Лев Толстой");
            book1.appendChild(author1);
            Element year1 = doc.createElement("year");
            year1.setTextContent("1869");
            book1.appendChild(year1);
            Element book2 = doc.createElement("book");
            rootElement.appendChild(book2);
            Element title2 = doc.createElement("title");
            title2.setTextContent("Мастер и Маргарита");
            book2.appendChild(title2);
            Element author2 = doc.createElement("author");
            author2.setTextContent("Михаил Булгаков");
            book2.appendChild(author2);
            Element year2 = doc.createElement("year");
            year2.setTextContent("1967");
            book2.appendChild(year2);
            doc.setXmlStandalone(true);
            doc.normalizeDocument();
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.STANDALONE, "yes");
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            File outputFile = new File("library.xml");
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(outputFile);
            transformer.transform(source, result);
            System.out.println("XML-файл успешно создан!");
            System.out.println("Путь: " + outputFile.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}