package task2;

/**
 * ConcreteStrategy - третя реалізація алгоритму.
 *
 * У ЗАГАЛЬНОМУ ВИГЛЯДІ: ConcreteStrategyC
 *
 * ВАЖЛИВО: Всі ConcreteStrategy є взаємозамінними!
 * Context може використовувати будь-яку з них без змін у коді.
 */
public class LineChartStrategy implements ChartStrategy {

    @Override
    public void displayChart(DataTable table) {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║          ЛІНІЙНА ДІАГРАМА (LINE CHART)       ║");
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.println("║  Таблиця: " + table.getTitle());
        System.out.println("╚════════════════════════════════════════════════╝\n");

        java.util.Map<String, Double> data = table.getData();

        if (data.isEmpty()) {
            System.out.println("   Немає даних для відображення\n");
            return;
        }

        // АЛГОРИТМ: Відображення лінійної діаграми
        double maxValue = data.values().stream()
                .mapToDouble(Double::doubleValue)
                .max()
                .orElse(1.0);
        double minValue = data.values().stream()
                .mapToDouble(Double::doubleValue)
                .min()
                .orElse(0.0);

        int levels = 10;

        for (int level = levels; level >= 0; level--) {
            double threshold = minValue + (maxValue - minValue) * level / levels;

            if (level == levels) {
                System.out.printf("  %.1f │", maxValue);
            } else if (level == 0) {
                System.out.printf("  %.1f │", minValue);
            } else {
                System.out.print("       │");
            }

            for (java.util.Map.Entry<String, Double> entry : data.entrySet()) {
                double value = entry.getValue();

                if (Math.abs(value - threshold) < (maxValue - minValue) / (levels * 2)) {
                    System.out.print("  ●──");
                } else if (value > threshold) {
                    System.out.print("  │  ");
                } else {
                    System.out.print("     ");
                }
            }
            System.out.println();
        }

        System.out.print("       └");
        for (int i = 0; i < data.size(); i++) {
            System.out.print("─────");
        }
        System.out.println();

        System.out.print("        ");
        for (String label : data.keySet()) {
            System.out.printf(" %-4s", label.substring(0, Math.min(4, label.length())));
        }
        System.out.println("\n");
    }
}