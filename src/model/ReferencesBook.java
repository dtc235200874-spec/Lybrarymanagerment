package model;

public class ReferencesBook extends Document {

    public ReferencesBook(String id, String title, String author, int quantity) {
        super(id, title, author, quantity);
    }

    @Override
    public String displayInfo() {
        return "[Tài liệu] " + title + " (ID: " + id + ") - Tác giả: " + author+ " - Chỉ đọc tại thư viện, không được mượn về";
    }
    
}
