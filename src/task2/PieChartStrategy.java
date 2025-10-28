package task2;

/**
 * ConcreteStrategy implementation that displays data as a pie chart.
 *
 * In the Strategy design pattern, this class:
 * <ul>
 *   <li>Implements the Strategy interface</li>
 *   <li>Provides an alternative algorithm for displaying data</li>
 *   <li>Can be used interchangeably with other strategies</li>
 * </ul>
 *
 * This strategy visualizes data as percentage segments of a pie,
 * showing each entry's proportion of the total.
 *
 * Key features of ConcreteStrategy implementations:
 * <ul>
 *   <li>Can use different data structures</li>
 *   <li>May have different algorithmic complexity</li>
 *   <li>Can be optimized for different scenarios</li>
 * </ul>
 *
 * General naming: ConcreteStrategyB
 */
public class PieChartStrategy implements ChartStrategy {

    /**
     * Displays the data table as a pie chart with percentages.
     *
     * The algorithm:
     * <ol>
     *   <li>Calculates the total sum of all values</li>
     *   <li>For each entry, computes its percentage of the total</li>
     *   <li>Visualizes the percentage with symbols</li>
     *   <li>Displays both percentage and absolute value</li>
     * </ol>
     *
     * @param table the data table to display
     */
    @Override
    public void displayChart(DataTable table) {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║           КРУГОВА ДІАГРАМА (PIE CHART)       ║");
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.println("║  Таблиця: " + table.getTitle());
        System.out.println("╚════════════════════════════════════════════════╝\n");

        java.util.Map<String, Double> data = table.getData();

        if (data.isEmpty()) {
            System.out.println("    Немає даних для відображення\n");
            return;
        }

        // ALGORITHM: Pie chart with percentage visualization
        double total = data.values().stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        if (total == 0) {
            System.out.println("   Сума всіх значень дорівнює нулю\n");
            return;
        }

        System.out.println("  ╭─────────────────────────────────────────╮");
        for (java.util.Map.Entry<String, Double> entry : data.entrySet()) {
            String label = entry.getKey();
            double value = entry.getValue();
            double percentage = (value / total) * 100;
            int segments = (int) Math.round(percentage / 5);
            String pie = "●".repeat(Math.max(0, segments));

            System.out.printf("  │ %-15s %s %.1f%% (%.2f)\n",
                    label, pie, percentage, value);
        }
        System.out.println("  ╰─────────────────────────────────────────╯");
        System.out.printf("   Загальна сума: %.2f\n\n", total);
    }
}
