package Service;

import Exeption.DuplicateIdException;
import model.Book;
import model.BorrowRecord;
import model.Document;
import model.ReferencesBook;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LibraryService {
    private HashMap<String, Document> catalog = new HashMap<>();
    private HashMap<String, List<BorrowRecord>> borrowRecords = new HashMap<>();
    private FileUtil fileManager;

    public LibraryService(String filePath) {
        this.fileManager = new FileUtil(filePath);
        List<Document> documents = fileManager.loadFromFile();
        this.catalog = new HashMap<>();
        for (Document doc : documents) {
            this.catalog.put(doc.getId(), doc);
        }
    }
    public void addDocument(String type, String id, String title, String author, int quantity) throws DuplicateIdException {

        if (findById(id) != null) {
            throw new DuplicateIdException("Mã sách '" + id + "' đã tồn tại!");
        }
        if (quantity <= 0) {
            System.out.println("Số lượng phải là số dương!");
            return;
        }

        Document doc;
        if (type.equalsIgnoreCase("BOOK")) {
            doc = new Book(id, title, author, quantity);
        } else {
            doc = new ReferencesBook(id, title, author, quantity);
        }

        catalog.put(id, doc);
        fileManager.saveToFile(getCatalog());
        System.out.println("Đã thêm: " + doc.displayInfo());
    }
    public void viewAll() {
        if (catalog.isEmpty()) {
            System.out.println("Danh mục trống.");
            return;
        }
        for (Document doc : catalog.values()) {
            System.out.println(doc.displayInfo());
        }
    }
    public Document findById(String id) {
        return catalog.get(id);
    }
    public boolean updateDocument(String id, String newTitle, int newQuantity) {
        Document doc = findById(id);
        if (doc == null) {
            System.out.println("Không tìm thấy sách với mã: " + id);
            return false;
        }
        doc.setTitle(newTitle);
        doc.setQuantity(newQuantity);
        fileManager.saveToFile(getCatalog());
        System.out.println("Đã cập nhật: " + doc.displayInfo());
        return true;
    }
    public boolean deleteDocument(String id) {
        Document doc = findById(id);
        if (doc == null) {
            System.out.println("Không tìm thấy sách với mã: " + id);
            return false;
        }
        catalog.remove(id);
        fileManager.saveToFile(getCatalog());
        System.out.println("Đã xóa sách: " + id);
        return true;
    }

    public List<Document> getCatalog() {
        return new ArrayList<>(catalog.values());
    }
    public void borrowDocument(String documentId, String borrowerName) {
        Document doc = findById(documentId);
        if (doc == null) {
            System.out.println("Không tìm thấy sách với mã: " + documentId);
            return;
        }
        if (doc instanceof ReferencesBook) {
            doc.displayInfo();
            return;
        }
        if (doc.getQuantity() <= 0) {
            System.out.println("Sách '" + doc.getTitle() + "' hiện không còn sẵn có để mượn.");
            return;
        }
        if (doc instanceof ReferencesBook) {
            doc.displayInfo();
        }
        doc.setQuantity(doc.getQuantity() - 1);
        BorrowRecord record = new BorrowRecord(documentId, doc.getTitle(), borrowerName, java.time.LocalDate.now(), java.time.LocalDate.now().plusDays(7));

        borrowRecords.computeIfAbsent(borrowerName, k -> new ArrayList<>()).add(record);
        fileManager.saveToFile(getCatalog());
        System.out.println("Đã mượn sách: " + record.displayInfo());
    }
    public void returnDocument(String documentId, String borrowerName) {
        List<BorrowRecord> records = borrowRecords.get(borrowerName);
        if (records == null || records.isEmpty()) {
            System.out.println("Không tìm thấy bản ghi mượn cho người mượn: " + borrowerName);
            return;
        }

        BorrowRecord recordToReturn = null;
        for (BorrowRecord record : records) {
            if (record.getDocumentId().equals(documentId) && record.getReturnDate() == null) {
                recordToReturn = record;
                break;
            }
        }

        if (recordToReturn == null) {
            System.out.println("Không tìm thấy bản ghi mượn cho sách với mã: " + documentId + " và người mượn: " + borrowerName);
            return;
        }

        recordToReturn.setReturnDate(java.time.LocalDate.now());
        Document doc = findById(documentId);
        if (doc != null) {
            doc.setQuantity(doc.getQuantity() + 1);
        }
        fileManager.saveToFile(getCatalog());
        System.out.println("Đã trả sách: " + recordToReturn.displayInfo());
    }
    public void viewBorrowRecords(String borrowerName) {
        List<BorrowRecord> records = borrowRecords.get(borrowerName);
        if (records == null || records.isEmpty()) {
            System.out.println("Không có bản ghi mượn cho người mượn: " + borrowerName);
            return;
        }
        System.out.println("---- Bản ghi mượn của " + borrowerName + " ----");
        for (BorrowRecord record : records) {
            System.out.println(record.displayInfo());
        }
    }
    public void viewAllBorrowRecords() {
        if (borrowRecords.isEmpty()) {
            System.out.println("Không có bản ghi mượn nào.");
            return;
        }
        System.out.println("---- Tất cả bản ghi mượn ----");
        for (String borrowerName : borrowRecords.keySet()) {
            System.out.println("Người mượn: " + borrowerName);
            List<BorrowRecord> records = borrowRecords.get(borrowerName);
            for (BorrowRecord record : records) {
                System.out.println(record.displayInfo());
            }
        }
    }
    public void searchByTitle(String title) {
        boolean found = false;
        for (Document doc : catalog.values()) {
            if (doc.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(doc.displayInfo());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sách với tiêu đề chứa: " + title);
        }
    }
    public void searchByAuthor(String author) {
        boolean found = false;
        for (Document doc : catalog.values()) {
            if (doc.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                System.out.println(doc.displayInfo());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sách với tác giả chứa: " + author);
        }
    }
}