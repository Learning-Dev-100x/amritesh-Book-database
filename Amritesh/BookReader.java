import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class BookReader {
    public static List<Book> readFromCsv(String path) throws Exception {
        File file = new File(path);
        if (!file.exists()) {
            throw new IllegalArgumentException("File not found: " + path);
        }
        List<Book> books = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                if (isHeader && looksLikeHeader(line)) {
                    isHeader = false;
                    continue;
                }
                isHeader = false;
                String[] cols = splitCsv(line);
                String title = get(cols, 0);
                String author = get(cols, 1);
                int year = parseIntSafe(get(cols, 2));
                String isbn = get(cols, 3);
                String genre = get(cols, 4);
                books.add(new Book(title, author, year, isbn, genre));
            }
        }
        return books;
    }

    private static String[] splitCsv(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                fields.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        fields.add(current.toString());
        return fields.toArray(new String[0]);
    }

    private static String get(String[] arr, int idx) {
        if (idx < arr.length) return arr[idx].trim();
        return "";
    }

    private static int parseIntSafe(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return 0;
        }
    }

    private static boolean looksLikeHeader(String line) {
        String lower = line.toLowerCase();
        return lower.contains("title") && lower.contains("author");
    }
}


