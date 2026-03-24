import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
public class ExcelBooksParser {
    private static final String FILE_PATH = "example3.xlsx";
    public static void main(String[] args) {
        System.out.println("=== EXCEL ПАРСЕР КНИГ ===");
        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);
            int rowCount = 0;
            for (Row row : sheet) {
                if (row.getRowNum() == 0) {
                    continue;
                }
                Cell titleCell = row.getCell(0);
                Cell authorCell = row.getCell(1);
                Cell yearCell = row.getCell(2);
                if (titleCell == null && authorCell == null && yearCell == null) {
                    continue;
                }
                String title = getCellString(titleCell);
                String author = getCellString(authorCell);
                String year = getCellString(yearCell);
                System.out.println("Название: " + title);
                System.out.println("Автор: " + author);
                System.out.println("Год: " + year);
                System.out.println("-------------------------");
                rowCount++;
            }
            if (rowCount == 0) {
                System.out.println("В файле нет данных о книгах.");
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла Excel: " + e.getMessage());
        }
    }
    private static String getCellString(Cell cell) {
        if (cell == null) {
            return "";
        }        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> String.valueOf((int) cell.getNumericCellValue());
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            default -> "";
        };
    }
}

