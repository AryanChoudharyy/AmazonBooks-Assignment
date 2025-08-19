import java.io.*;
import java.util.*;

public class DatasetReader {
    public static List<Book> readBooks(String fileName) {
        List<Book> books = new ArrayList<>();
        String line = "";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1); 
                
                if (data.length == 7) {
                    String title = data[0].replace("\"", "");
                    String author = data[1];
                    double userRating = Double.parseDouble(data[2]);
                    int reviews = Integer.parseInt(data[3]);
                    int price = Integer.parseInt(data[4]);
                    int year = Integer.parseInt(data[5]);
                    String genre = data[6];
                    
                    books.add(new Book(title, author, userRating, reviews, price, year, genre));
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return books;
    }
}
