import Exeption.DuplicateIdException;
import Service.LibraryService;

public class Main {
    public static void main(String[] args) {
        LibraryService service = new LibraryService("data/books.txt");

        try {
            service.addDocument("BOOK", "S001", "Toán 10", "Nguyễn Văn A", 3);
            service.addDocument("REFERENCE", "T001", "Từ điển Anh-Việt", "NXB Giáo dục", 1);
        } catch (DuplicateIdException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("---- Danh sách hiện tại ----");
        service.viewAll();
    }
}