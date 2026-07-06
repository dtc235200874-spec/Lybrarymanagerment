package Service;

import model.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {
    private String filePath;

    public FileUtil(String filePath) {
        this.filePath = filePath;
    }

    public void saveToFile(List<? extends Document> catalog) {
        File file = new File(filePath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();   // tự tạo folder "data" nếu chưa có
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Document doc : catalog) {
                String type;
                if (doc.getClass().getSimpleName().equals("Book")) {
                    type = "BOOK";
                } else {
                    type = "REFERENCE";
                }
                String line = type + "," + doc.getId() + "," + doc.getTitle() + ","
                        + doc.getAuthor() + "," + doc.getQuantity();
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Lỗi khi lưu file: " + e.getMessage());
        }
    }

    public List<Document> loadFromFile() {
        List<Document> catalog = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()) {
            return catalog;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                String type = parts[0];
                String id = parts[1];
                String title = parts[2];
                String author = parts[3];
                int quantity = Integer.parseInt(parts[4]);

                if (type.equals("BOOK")) {
                    Book book = new Book(id, title, author, quantity);
                    catalog.add(book);
                } else {
                    ReferencesBook referenceBook = new ReferencesBook(id, title, author, quantity);
                    catalog.add(referenceBook);
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi khi đọc file: " + e.getMessage());
        }
        return catalog;
    }
}