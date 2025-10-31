import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Compressor {

    public static void compressFile(String filePath) {
        File file = new File(filePath);
        String zipFileName = file.getParent() + "/" + file.getName() + ".zip";

        try (
                FileOutputStream fos = new FileOutputStream(zipFileName);
                ZipOutputStream zos = new ZipOutputStream(fos);
                FileInputStream fis = new FileInputStream(file)) {
            ZipEntry zipEntry = new ZipEntry(file.getName());
            zos.putNextEntry(zipEntry);

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) >= 0) {
                zos.write(buffer, 0, length);
            }

            System.out.println("File compressed successfully: " + zipFileName);

        } catch (IOException e) {
            System.out.println("Error during compression: " + e.getMessage());
        }
    }
}
