package task2;

/**
 * ConcreteStrategy - ще одна реалізація алгоритму.
 *
 * У ЗАГАЛЬНОМУ ВИГЛЯДІ: ConcreteStrategyB
 *
 * Кожна ConcreteStrategy може:
 * - Використовувати різні структури даних
 * - Мати різну складність алгоритму
 * - Бути оптимізованою для різних сценаріїв
 */
public class PieChartStrategy implements ChartStrategy {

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

        // АЛГОРИТМ: Відображення кругової діаграми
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
