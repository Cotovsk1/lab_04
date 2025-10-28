package task2;

/**
 * The Client class creates concrete Strategy objects and passes them to the Context.
 *
 * In the Strategy design pattern, the Client:
 * <ul>
 *   <li>Creates ConcreteStrategy objects</li>
 *   <li>Passes them to the Context object</li>
 *   <li>May change strategies at runtime</li>
 *   <li>Knows which strategies are available</li>
 * </ul>
 *
 * This demonstration shows:
 * <ol>
 *   <li>Creating different concrete strategies</li>
 *   <li>Runtime strategy switching</li>
 *   <li>Using the same context with different strategies</li>
 *   <li>Dynamic strategy selection based on conditions</li>
 * </ol>
 *
 * General naming: Client
 */
public class Main {

    /**
     * Demonstrates the Strategy design pattern with data visualization.
     *
     * This method shows:
     * <ul>
     *   <li>Creating a Context (DataTable)</li>
     *   <li>Creating different ConcreteStrategy objects</li>
     *   <li>Switching strategies at runtime</li>
     *   <li>Using strategies with different data sets</li>
     *   <li>Dynamic strategy selection</li>
     * </ul>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        printDemoHeader();

        // ====================================================================
        // STEP 1: Client creates Context
        // ====================================================================
        DataTable salesTable = new DataTable("Продажі за квартал");

        // Add data
        salesTable.addData("Січень", 125.5);
        salesTable.addData("Лютий", 189.3);
        salesTable.addData("Березень", 156.8);
        salesTable.addData("Квітень", 203.2);
        salesTable.addData("Травень", 178.9);

        System.out.println(" Створено Context: " + salesTable.getTitle());
        System.out.println(" Кількість записів: " + salesTable.size());

        // ====================================================================
        // STEP 2: Client creates ConcreteStrategyA and sets it in Context
        // ====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ДЕМОНСТРАЦІЯ 1: ConcreteStrategyA (BarChartStrategy)");
        System.out.println("=".repeat(60));

        ChartStrategy strategyA = new BarChartStrategy();
        salesTable.setChartStrategy(strategyA);
        salesTable.display();

        // ====================================================================
        // STEP 3: Client changes strategy to ConcreteStrategyB
        // ====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ДЕМОНСТРАЦІЯ 2: ConcreteStrategyB (PieChartStrategy)");
        System.out.println("=".repeat(60));

        ChartStrategy strategyB = new PieChartStrategy();
        salesTable.setChartStrategy(strategyB);
        salesTable.display();

        // ====================================================================
        // STEP 4: Client changes strategy to ConcreteStrategyC
        // ====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ДЕМОНСТРАЦІЯ 3: ConcreteStrategyC (LineChartStrategy)");
        System.out.println("=".repeat(60));

        ChartStrategy strategyC = new LineChartStrategy();
        salesTable.setChartStrategy(strategyC);
        salesTable.display();

        // ====================================================================
        // DEMONSTRATION 4: Dynamic strategy selection
        // ====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ДЕМОНСТРАЦІЯ 4: Динамічний вибір стратегії");
        System.out.println("=".repeat(60));

        String[] strategyNames = {"bar", "pie", "line"};
        String userChoice = strategyNames[(int)(Math.random() * 3)];

        System.out.println(" Випадковий вибір: " + userChoice);
        ChartStrategy selectedStrategy = createStrategy(userChoice);

        salesTable.setChartStrategy(selectedStrategy);
        salesTable.display();

        // ====================================================================
        // DEMONSTRATION 5: New Context with different data
        // ====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ДЕМОНСТРАЦІЯ 5: Новий Context з іншими даними");
        System.out.println("=".repeat(60));

        DataTable budgetTable = new DataTable("Бюджет відділів");
        budgetTable.addData("IT", 85000.0);
        budgetTable.addData("HR", 42000.0);
        budgetTable.addData("Sales", 67000.0);
        budgetTable.addData("Marketing", 53000.0);

        System.out.println("\n Новий Context: " + budgetTable.getTitle());
        budgetTable.setChartStrategy(new PieChartStrategy());
        budgetTable.display();

        System.out.println("➕ Додаємо нові дані...");
        budgetTable.addData("Support", 38000.0);
        budgetTable.display();

        // ====================================================================
        // DEMONSTRATION 6: Comparing all strategies
        // ====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ДЕМОНСТРАЦІЯ 6: Порівняння всіх стратегій для одних даних");
        System.out.println("=".repeat(60));

        DataTable compareTable = new DataTable("Оцінки студентів");
        compareTable.addData("Математика", 85.0);
        compareTable.addData("Фізика", 92.0);
        compareTable.addData("Програмування", 95.0);
        compareTable.addData("Англійська", 78.0);

        ChartStrategy[] allStrategies = {
                new BarChartStrategy(),
                new PieChartStrategy(),
                new LineChartStrategy()
        };

        for (ChartStrategy strategy : allStrategies) {
            compareTable.setChartStrategy(strategy);
            compareTable.display();
            try {
                Thread.sleep(500); // Pause for readability
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        printFooter();
    }

    /**
     * Factory method for creating strategies.
     *
     * In large projects, the Factory Pattern is often used
     * to create ConcreteStrategy objects. This separates
     * strategy creation logic from the client code.
     *
     * @param name the name of the strategy to create ("bar", "pie", or "line")
     * @return the created strategy instance
     */
    private static ChartStrategy createStrategy(String name) {
        switch (name.toLowerCase()) {
            case "bar":
                return new BarChartStrategy();
            case "pie":
                return new PieChartStrategy();
            case "line":
                return new LineChartStrategy();
            default:
                return new BarChartStrategy();
        }
    }

    /**
     * Prints the demonstration header.
     */
    private static void printDemoHeader() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                                                          ║");
        System.out.println("║           ПРАКТИЧНА ДЕМОНСТРАЦІЯ ПАТЕРНУ                 ║");
        System.out.println("║           Візуалізація таблиць даних                     ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }

    /**
     * Prints the demonstration footer.
     */
    private static void printFooter() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                  ДЕМОНСТРАЦІЮ ЗАВЕРШЕНО                  ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }
}
