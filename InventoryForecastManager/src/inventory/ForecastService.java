package inventory;

import java.util.List;

public class ForecastService {

    public static double predict(List<Sale> sales)
            throws InsufficientDataException {

        if (sales.size() < 2) {
            throw new InsufficientDataException("Not enough sales data");
        }

        double sumXY = 0;
        double sumX2 = 0;
        int lastMonth = 0;

        for (Sale s : sales) {
            sumXY += s.month * s.sales;
            sumX2 += s.month * s.month;
            lastMonth = Math.max(lastMonth, s.month);
        }

        double slope = sumXY / sumX2;
        return slope * (lastMonth + 1);
    }
}
