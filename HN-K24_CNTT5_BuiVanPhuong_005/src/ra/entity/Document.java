package ra.entity;

import java.util.Scanner;

public class Document {
    private String documentId;
    private String documentName;
    private double fileSize;
    private int downloads;

    public Document() {}

    public Document(String documentId, String documentName, double fileSize, int downloads) {
        this.documentId = documentId;
        this.documentName = documentName;
        this.fileSize = fileSize;
        this.downloads = downloads;
    }

    public String getDocumentId() { return documentId; }
    public void setDocumentId(String documentId) { this.documentId = documentId; }

    public String getDocumentName() { return documentName; }
    public void setDocumentName(String documentName) { this.documentName = documentName; }

    public double getFileSize() { return fileSize; }
    public void setFileSize(double fileSize) { this.fileSize = fileSize; }

    public int getDownloads() { return downloads; }
    public void setDownloads(int downloads) { this.downloads = downloads; }

    public void inputData(Scanner scanner) {
        System.out.print("Nhập mã tài liệu: ");
        this.documentId = scanner.nextLine();

        System.out.print("Nhập tên tài liệu: ");
        this.documentName = scanner.nextLine();

        do {
            System.out.print("Nhập dung lượng : ");
            this.fileSize = Double.parseDouble(scanner.nextLine());
        } while (fileSize <= 0);

        do {
            System.out.print("Nhập lượt tải : ");
            this.downloads = Integer.parseInt(scanner.nextLine());
        } while (downloads < 0);
    }

    public void displayData() {
        System.out.printf("| %-10s | %-20s | %-10.2f MB | %-10d |\n",
                documentId, documentName, fileSize, downloads);
    }
}
