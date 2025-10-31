import java.io.*;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.*;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class Main {

    public static void main(String[] args) {
        String csvFile = "../data/employees.csv";
        String outputFile = "../EmployeeReport.pdf";

        try {
            generatePDF(csvFile, outputFile);
            System.out.println("✅ PDF generated successfully: " + outputFile);
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public static void generatePDF(String csvPath, String pdfPath) throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            PDPageContentStream content = new PDPageContentStream(document, page);
            PDFont titleFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
            PDFont normalFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA);

            content.beginText();
            content.setFont(titleFont, 14);
            content.newLineAtOffset(50, 750);
            content.showText("Employee Report");
            content.endText();

            float yPosition = 720;

            try (BufferedReader br = new BufferedReader(new FileReader(csvPath))) {
                String line;
                br.readLine(); // Skip header

                while ((line = br.readLine()) != null) {
                    String[] data = line.split(",");
                    String text = String.format("ID: %s | Name: %s | Dept: %s | Salary: %s",
                            data[0], data[1], data[2], data[3]);

                    content.beginText();
                    content.setFont(normalFont, 12);
                    content.newLineAtOffset(50, yPosition);
                    content.showText(text);
                    content.endText();

                    yPosition -= 20;
                }
            }

            content.close();
            document.save(pdfPath);
        }
    }
}