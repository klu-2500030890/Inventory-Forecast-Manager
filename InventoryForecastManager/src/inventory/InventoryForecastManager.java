package inventory;

import java.io.*;
import java.util.*;

public class InventoryForecastManager {

    static final int THRESHOLD = 150;

    public static void main(String[] args) {
        System.out.println(System.getProperty("user.dir"));

        try {
            Map<String, List<Sale>> data =
                    CSVReaderUtil.readSales("sales_history.csv");

            writeForecast("forecast.csv", data);
            System.out.println("Forecast generated successfully.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void writeForecast(String fileName,
                              Map<String, List<Sale>> data)
            throws IOException, InsufficientDataException {

        BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
        bw.write("item,forecast,alert\n");

        for (String item : data.keySet()) {
            double forecast = ForecastService.predict(data.get(item));
            String alert = forecast < THRESHOLD ? "LOW STOCK" : "OK";

            bw.write(item + "," + (int) forecast + "," + alert + "\n");
        }

        bw.close();
    }
}
