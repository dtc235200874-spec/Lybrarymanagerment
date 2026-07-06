package model;

import java.time.LocalDate;

/**
 * BorrowRecord
 */
public class BorrowRecord {
    private String documentId;
    private String documentTitle;
    private String BorrowerName;
    private LocalDate BorrowDate;
    private LocalDate ReturnDate;
    public BorrowRecord() {
    }
    public BorrowRecord(String documentId, String documentTitle, String borrowerName, LocalDate borrowDate, LocalDate returnDate) {
        this.documentId = documentId;
        this.documentTitle = documentTitle;
        BorrowerName = borrowerName;
        BorrowDate = borrowDate;
        ReturnDate = returnDate;
    }
    public String getDocumentId() {
        return documentId;
    }
    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }
    public String getDocumentTitle() {
        return documentTitle;
    }
    public void setDocumentTitle(String documentTitle) {
        this.documentTitle = documentTitle;
    }
    public String getBorrowerName() {
        return BorrowerName;
    }
    public void setBorrowerName(String borrowerName) {
        BorrowerName = borrowerName;
    }
    public LocalDate getBorrowDate() {
        return BorrowDate;
    }
    public void setBorrowDate(LocalDate borrowDate) {
        BorrowDate = borrowDate;
    }
    public LocalDate getReturnDate() {
        return ReturnDate;
    }
    public void setReturnDate(LocalDate returnDate) {
        ReturnDate = returnDate;
    }
    public String displayInfo() {
        return "Người mượn: " + BorrowerName + ", Mã sách: " + documentId + ", Tên sách: " + documentTitle
                + ", Ngày mượn: " + BorrowDate + ", Ngày trả: " + ReturnDate;
    }
}