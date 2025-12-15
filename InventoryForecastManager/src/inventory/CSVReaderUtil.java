package inventory;

import java.io.*;
import java.util.*;

public class CSVReaderUtil {

    public static Map<String, List<Sale>> readSales(String fileName) throws IOException {

        Map<String, List<Sale>> data = new HashMap<>();
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        String line = br.readLine(); // skip header

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");

            String item = parts[0];
            int month = Integer.parseInt(parts[1]);
            int sales = Integer.parseInt(parts[2]);

            data.putIfAbsent(item, new ArrayList<>());
            data.get(item).add(new Sale(month, sales));
        }

        br.close();
        return data;
    }
}
