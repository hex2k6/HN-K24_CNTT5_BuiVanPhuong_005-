package ra.presentation;

import ra.entity.Document;
import ra.business.DocumentBusiness;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DocumentBusiness db = DocumentBusiness.getInstance();

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm mới tài liệu");
            System.out.println("3. Cập nhật tài liệu");
            System.out.println("4. Xóa tài liệu");
            System.out.println("5. Tìm kiếm tài liệu");
            System.out.println("6. Lọc tài liệu");
            System.out.println("7. Sắp xếp tài liệu");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    db.displayAll();
                    break;
                case 2:
                    System.out.print("Bạn muốn thêm bao nhiêu tài liệu?\n");
                    int n = Integer.parseInt(scanner.nextLine());
                    for (int i = 0; i < n; i++) {
                        Document doc = new Document();
                        doc.inputData(scanner);
                        db.addDocument(doc);
                    }
                    break;
                case 3:
                    System.out.print("Nhập mã tài liệu cần cập nhật: ");
                    String id = scanner.nextLine();
                    Document newDoc = new Document();
                    newDoc.inputData(scanner);
                    db.updateDocument(id, newDoc);
                    break;
                case 4:
                    System.out.print("Nhập mã tài liệu cần xóa: ");
                    db.deleteDocument(scanner.nextLine());
                    break;
                case 5:
                    System.out.print("Nhập từ khóa tìm kiếm: ");
                    db.searchByName(scanner.nextLine());
                    break;
                case 6:
                    db.filterPopular();
                    break;
                case 7:
                    db.sortByDownloadsDesc();
                    break;
                case 8:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
