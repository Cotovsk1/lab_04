package task2;

/**
 * ConcreteStrategy implementation that displays data as a bar chart.
 *
 * In the Strategy design pattern, this class:
 * <ul>
 *   <li>Implements the Strategy interface</li>
 *   <li>Provides a specific algorithm for displaying data</li>
 *   <li>Is interchangeable with other ConcreteStrategy implementations</li>
 * </ul>
 *
 * This strategy visualizes data as horizontal bars where the length
 * of each bar corresponds to the data value.
 *
 * General naming: ConcreteStrategyA, ConcreteStrategyB, or descriptive names
 * like FastAlgorithm, OptimalAlgorithm
 */
public class BarChartStrategy implements ChartStrategy {

    /**
     * Displays the data table as a bar chart.
     *
     * The algorithm:
     * <ol>
     *   <li>Finds the maximum value to scale the bars</li>
     *   <li>For each data entry, draws a bar proportional to its value</li>
     *   <li>Displays the value alongside the bar</li>
     * </ol>
     *
     * @param table the data table to display
     */
    @Override
    public void displayChart(DataTable table) {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║         СТОВПЧАСТА ДІАГРАМА (BAR CHART)      ║");
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.println("║  Таблиця: " + table.getTitle());
        System.out.println("╚════════════════════════════════════════════════╝\n");

        java.util.Map<String, Double> data = table.getData();

        if (data.isEmpty()) {
            System.out.println("  ⚠ Немає даних для відображення\n");
            return;
        }

        // ALGORITHM: Bar chart visualization
        double maxValue = data.values().stream()
                .mapToDouble(Double::doubleValue)
                .max()
                .orElse(1.0);

        for (java.util.Map.Entry<String, Double> entry : data.entrySet()) {
            String label = entry.getKey();
            double value = entry.getValue();
            int barLength = (int) ((value / maxValue) * 40);
            String bar = "█".repeat(Math.max(0, barLength));

            System.out.printf("  %-15s │ %s %.2f\n", label, bar, value);
        }
        System.out.println();
    }
}
