package ra.business;

import ra.entity.Document;
import java.util.*;
import java.util.stream.Collectors;

public class DocumentBusiness {
    private static DocumentBusiness instance;
    private List<Document> documents;

    private DocumentBusiness() {
        documents = new ArrayList<>();
    }

    public static DocumentBusiness getInstance() {
        if (instance == null) {
            instance = new DocumentBusiness();
        }
        return instance;
    }

    // Hiển thị danh sách
    public void displayAll() {
        if (documents.isEmpty()) {
            System.out.println("Danh sách rỗng");
        } else {
            documents.forEach(Document::displayData);
        }
    }

    // Thêm tài liệu
    public void addDocument(Document doc) {
        Optional<Document> existing = documents.stream()
                .filter(d -> d.getDocumentId().equals(doc.getDocumentId()))
                .findFirst();
        if (existing.isPresent()) {
            System.out.println("Mã tài liệu đã tồn tại");
        } else {
            documents.add(doc);
            System.out.println("Thêm thành công");
        }
    }

    // Cập nhật
    public void updateDocument(String id, Document newDoc) {
        Optional<Document> docOpt = documents.stream()
                .filter(d -> d.getDocumentId().equals(id))
                .findFirst();
        if (docOpt.isPresent()) {
            Document doc = docOpt.get();
            doc.setDocumentName(newDoc.getDocumentName());
            doc.setFileSize(newDoc.getFileSize());
            doc.setDownloads(newDoc.getDownloads());
            System.out.println("Cập nhật thành công");
        } else {
            System.out.println("Không tìm thấy tài liệu");
        }
    }

    // Tìm theo tên
    public void searchByName(String keyword) {
        List<Document> result = documents.stream()
                .filter(d -> d.getDocumentName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
        if (result.isEmpty()) {
            System.out.println("Không tìm thấy");
        } else {
            result.forEach(Document::displayData);
        }
    }

    // Xóa
    public void deleteDocument(String id) {
        boolean removed = documents.removeIf(d -> d.getDocumentId().equals(id));
        if (removed) {
            System.out.println("Xóa thành công");
        } else {
            System.out.println("Không tồn tại");
        }
    }

    // Sắp xếp giảm dần theo lượt tải
    public void sortByDownloadsDesc() {
        documents.stream()
                .sorted((d1, d2) -> Integer.compare(d2.getDownloads(), d1.getDownloads()))
                .forEach(Document::displayData);
    }

    // Lọc tài liệu có >=1000 lượt tải
    public void filterPopular() {
        List<Document> result = documents.stream()
                .filter(d -> d.getDownloads() >= 1000)
                .collect(Collectors.toList());
        if (result.isEmpty()) {
            System.out.println("Không có tài liệu phổ biến");
        } else {
            result.forEach(Document::displayData);
        }
    }
}

