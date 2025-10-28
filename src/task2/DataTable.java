package task2;

/**
 * The Context class maintains a reference to a Strategy object.
 *
 * In the Strategy design pattern, the Context:
 * <ul>
 *   <li>Stores a reference to a Strategy object</li>
 *   <li>May define an interface for Strategy to access its data</li>
 *   <li>Delegates algorithm execution to the Strategy object</li>
 *   <li>Allows runtime strategy changes</li>
 * </ul>
 *
 * Context structure:
 * <ul>
 *   <li>strategy: Strategy - reference to current strategy</li>
 *   <li>setStrategy(Strategy s) - sets the strategy</li>
 *   <li>contextInterface() - delegates to strategy.algorithmInterface()</li>
 * </ul>
 *
 * General naming: Context
 */
public class DataTable {
    // Context data
    private String title;
    private java.util.Map<String, Double> data;

    // KEY FIELD: Reference to Strategy
    // General form: private Strategy strategy;
    private ChartStrategy chartStrategy;

    /**
     * Constructs a DataTable with the specified title.
     *
     * @param title the title of the data table
     */
    public DataTable(String title) {
        this.title = title;
        this.data = new java.util.LinkedHashMap<>();
    }

    /**
     * KEY METHOD: Sets or changes the strategy at runtime.
     *
     * General form: void setStrategy(Strategy strategy)
     *
     * Purpose: Allows dynamic behavior changes by switching strategies.
     * This is the core feature of the Strategy pattern - runtime flexibility!
     *
     * @param chartStrategy the new chart display strategy
     */
    public void setChartStrategy(ChartStrategy chartStrategy) {
        this.chartStrategy = chartStrategy;
        System.out.println("✓ Стратегію змінено на: " +
                chartStrategy.getClass().getSimpleName());
    }

    /**
     * KEY METHOD: Delegates execution to the Strategy object.
     *
     * General form: void contextInterface()
     *
     * Purpose: Delegates algorithm execution to the Strategy.
     * The Context does NOT know implementation details of the algorithm!
     * This demonstrates the Open/Closed Principle - open for extension,
     * closed for modification.
     */
    public void display() {
        if (chartStrategy == null) {
            System.out.println(" Стратегія відображення не встановлена!");
            return;
        }

        // DELEGATION: Context passes work to Strategy
        // General form: strategy.algorithmInterface()
        chartStrategy.displayChart(this);
    }

    /**
     * Adds data to the table.
     *
     * @param label the label for the data entry
     * @param value the value for the data entry
     */
    public void addData(String label, double value) {
        data.put(label, value);
    }

    /**
     * Returns the title of the data table.
     *
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns a copy of the data map.
     *
     * @return a map containing the data entries
     */
    public java.util.Map<String, Double> getData() {
        return new java.util.LinkedHashMap<>(data);
    }

    /**
     * Clears all data from the table.
     */
    public void clearData() {
        data.clear();
    }

    /**
     * Returns the number of data entries.
     *
     * @return the size of the data map
     */
    public int size() {
        return data.size();
    }
}