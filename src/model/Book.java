package model;

public class Book extends Document implements IBorrowable {
    private int maxBorrowDays;

    public Book(String id, String title, String author, int quantity) {
        super(id, title, author, quantity);
        this.maxBorrowDays = 7; // mặc định 7 ngày theo AC của User Story 3
    }

    public int getMaxBorrowDays() {
        return maxBorrowDays;
    }

    @Override
    public String displayInfo() {
        return "[Sách] " + title + " (ID: " + id + ") - Tác giả: " + author
                + " - Còn lại: " + quantity + " - Thời hạn mượn: " + maxBorrowDays + " ngày";
    }

    @Override
    public void borrow() {
        if (quantity <= 0) {
            throw new IllegalStateException("Không còn sách để mượn");
        }
        quantity--;
    }

    @Override
    public void returnItem() {
        quantity++;
    }
}
