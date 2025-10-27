package task2;

/**
 * ConcreteStrategy - реалізує конкретний алгоритм відображення.
 *
 * У ЗАГАЛЬНОМУ ВИГЛЯДІ цей клас називається:
 * - ConcreteStrategyA, ConcreteStrategyB, ConcreteStrategyC...
 * - Або з описовою назвою: FastAlgorithm, SlowAlgorithm, OptimalAlgorithm
 *
 * ПРИЗНАЧЕННЯ:
 * - Реалізує алгоритм, використовуючи інтерфейс Strategy
 */
public class BarChartStrategy implements ChartStrategy {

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

        // АЛГОРИТМ: Відображення стовпчастої діаграми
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
