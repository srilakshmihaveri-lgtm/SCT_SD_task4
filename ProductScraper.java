package task4;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.FileWriter;
import java.io.IOException;

public class ProductScraper {

    public static void main(String[] args) {
        // A demo e-commerce site designed for scraping practice
        String url = "https://webscraper.io/test-sites/e-commerce/allinone/computers/laptops";
        String csvFile = "products.csv";

        try {
            // 1. Connect and get the HTML document
            Document doc = Jsoup.connect(url).get();

            // 2. Select all product "cards" or containers
            Elements products = doc.select(".thumbnail");

            // 3. Create a CSV writer
            FileWriter writer = new FileWriter(csvFile);
            writer.append("Name,Price,Rating,Description\n");

            System.out.println("Scraping started...");

            for (Element product : products) {
                String name = product.select(".title").attr("title").replace(",", "");
                String price = product.select(".price").text().replace(",", "");
                String description = product.select(".description").text().replace(",", "");
                // Ratings are often hidden in class names or specific attributes
                String rating = product.select("p[data-rating]").attr("data-rating");

                // 4. Save to CSV
                writer.append(name + "," + price + "," + rating + "," + description + "\n");
            }

            writer.flush();
            writer.close();
            System.out.println("Scraping complete! Data saved to " + csvFile);

        } catch (IOException e) {
            System.out.println("Error connecting to the website: " + e.getMessage());
        }
    }
}