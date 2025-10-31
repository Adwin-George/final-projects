import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("📦 File Compressor & Decompressor");
        System.out.println("1. Compress a file");
        System.out.println("2. Decompress a file");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        if (choice == 1) {
            System.out.print("Enter full file path to compress: ");
            String filePath = sc.nextLine();
            Compressor.compressFile(filePath);
        } else if (choice == 2) {
            System.out.print("Enter full .zip file path to decompress: ");
            String zipPath = sc.nextLine();
            Decompressor.decompressFile(zipPath);
        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
