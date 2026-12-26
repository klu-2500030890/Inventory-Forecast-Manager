# Inventory-Forecast-Manager

![Java](https://img.shields.io/badge/Java-8%2B-ED8B00?logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Runtime%20Bug%20on%20HEAD-red)

Inventory-Forecast-Manager is a small pure-Java console utility designed to read monthly sales data from `sales_history.csv`, forecast next-month demand per item using an origin-constrained linear slope formula, and write `forecast.csv` with a `LOW STOCK` / `OK` status based on a fixed threshold (`150`).

> **Runtime Status:** Compiles cleanly, but **fails immediately at runtime on HEAD** with `NumberFormatException: For input string: "month"` because header-skipping was removed in `CSVReaderUtil.java:12`.

---

## Key Features

- `Sale.java`: Data model holding `month` and `sales`.
- `InsufficientDataException.java`: Custom checked exception thrown when an item has fewer than 2 records.
- `CSVReaderUtil.java`: Reads `sales_history.csv` into `Map<String, List<Sale>>` *(header-skip bug prevents execution)*.
- `ForecastService.java`: Predicts sales for `max(month) + 1` using `slope = Σ(x * y) / Σ(x²)`.
- `InventoryForecastManager.java`: Orchestrates CSV read, forecast calculation, and writing `forecast.csv` (`THRESHOLD = 150`).

---

## Technology Stack

- Pure Java (`java.io`, `java.util`), compatible with JDK 8+.
- Sample data: `sales_history.csv` (7 lines: header + 3 monthly rows each for `Pen` and `Notebook`).

---

## Architecture

```mermaid
flowchart LR
    CSV[("sales_history.csv")] --> Reader["CSVReaderUtil.readSales()"]
    Reader --> Map["Map<String, List<Sale>>"]
    Map --> Fwd["ForecastService.predict()"]
    Fwd --> Out[("forecast.csv (LOW STOCK / OK)")]
```

---

## Project Structure

```text
Inventory-Forecast-Manager/
├── InventoryForecastManager/
│   ├── InventoryForecastManager.iml
│   └── src/inventory/
│       ├── CSVReaderUtil.java
│       ├── ForecastService.java
│       ├── InsufficientDataException.java
│       ├── InventoryForecastManager.java
│       └── Sale.java
├── sales_history.csv
└── README.md
```

---

## Prerequisites & Setup

```bash
git clone https://github.com/tarunkartikeya/Inventory-Forecast-Manager.git
cd Inventory-Forecast-Manager
javac -d out InventoryForecastManager/src/inventory/*.java
java -cp out inventory.InventoryForecastManager
```

*(Must be run from the repository root where `sales_history.csv` sits.)*

---

## Environment Variables

None required.

---

## Testing and Validation

- **Automated Tests:** None.
- **Audit Execution Check (Windows, JDK 25.0.3):**
  - `javac` compilation exited with code **`0`**.
  - Running `java -cp out inventory.InventoryForecastManager` from the repo root reproduced the exact header-parse failure:

```text
Error: For input string: "month"
```

---

## Known Bugs and Limitations

1. **Header not skipped (`CSVReaderUtil.java:12`):** `String line = br.readLine();` was changed to `String line;`, causing `Integer.parseInt(parts[1])` to parse `"month"` and abort immediately.
2. **Origin-constrained slope (`ForecastService.java`):** Computes `slope = Σ(x*y) / Σ(x²)` (forcing intercept `0`) rather than standard OLS linear regression (`y = a + b*x`), and does not guard against `Σ(x²) == 0`.
3. **Resource management & validation:** Readers/writers do not use try-with-resources; `(int)` cast truncates decimals; no blank-line or column-count validation; `Sale` exposes mutable public fields.
4. **CWD sensitivity:** Expects `sales_history.csv` in the current working directory rather than accepting CLI arguments.

---

## Future Improvements

- Restore `br.readLine()` header skipping in `CSVReaderUtil.java:12` and adopt try-with-resources.
- Replace origin-constrained slope with standard OLS linear regression (intercept + slope) and rounding.
- Encapsulate `Sale` fields, accept input/output/threshold CLI flags, and add JUnit unit tests.

---

## Contributors

- **Bhavana Tarun Bala Anjani Kartikeya** (`tarunkartikeya` / `klu-2500030890`) — sole contributor in git history (2 commits).

---

## License

No `LICENSE` file is currently present in this repository. All rights reserved by the author until a license is added.
