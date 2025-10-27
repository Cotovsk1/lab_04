package task2;

/**
 * Клас Client створює конкретний об'єкт Strategy та передає його Context.
 *
 * У ЗАГАЛЬНОМУ ВИГЛЯДІ цей клас називається: Client
 *
 * ОБОВ'ЯЗКИ Client:
 * - Створює об'єкти ConcreteStrategy
 * - Передає їх об'єкту Context
 * - Може змінювати стратегію під час виконання
 */
public class Main {

    public static void main(String[] args) {

        printDemoHeader();

        // ====================================================================
        // КРОК 1: Client створює Context
        // ====================================================================
        DataTable salesTable = new DataTable("Продажі за квартал");

        // Додаємо дані
        salesTable.addData("Січень", 125.5);
        salesTable.addData("Лютий", 189.3);
        salesTable.addData("Березень", 156.8);
        salesTable.addData("Квітень", 203.2);
        salesTable.addData("Травень", 178.9);

        System.out.println(" Створено Context: " + salesTable.getTitle());
        System.out.println(" Кількість записів: " + salesTable.size());

        // ====================================================================
        // КРОК 2: Client створює ConcreteStrategyA та встановлює її Context
        // ====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ДЕМОНСТРАЦІЯ 1: ConcreteStrategyA (BarChartStrategy)");
        System.out.println("=".repeat(60));

        ChartStrategy strategyA = new BarChartStrategy();
        salesTable.setChartStrategy(strategyA);
        salesTable.display();

        // ====================================================================
        // КРОК 3: Client змінює стратегію на ConcreteStrategyB
        // ====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ДЕМОНСТРАЦІЯ 2: ConcreteStrategyB (PieChartStrategy)");
        System.out.println("=".repeat(60));

        ChartStrategy strategyB = new PieChartStrategy();
        salesTable.setChartStrategy(strategyB);
        salesTable.display();

        // ====================================================================
        // КРОК 4: Client змінює стратегію на ConcreteStrategyC
        // ====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ДЕМОНСТРАЦІЯ 3: ConcreteStrategyC (LineChartStrategy)");
        System.out.println("=".repeat(60));

        ChartStrategy strategyC = new LineChartStrategy();
        salesTable.setChartStrategy(strategyC);
        salesTable.display();

        // ====================================================================
        // ДЕМОНСТРАЦІЯ 4: Динамічний вибір стратегії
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
        // ДЕМОНСТРАЦІЯ 5: Новий Context з іншими даними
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
        // ДЕМОНСТРАЦІЯ 6: Порівняння стратегій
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
                Thread.sleep(500); // Пауза для наочності
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        printFooter();
    }

    /**
     * ФАБРИЧНИЙ МЕТОД для створення стратегій
     * У великих проектах часто використовують Factory Pattern
     * для створення ConcreteStrategy об'єктів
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

    private static void printDemoHeader() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                                                          ║");
        System.out.println("║           ПРАКТИЧНА ДЕМОНСТРАЦІЯ ПАТЕРНУ                 ║");
        System.out.println("║           Візуалізація таблиць даних                     ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }

    private static void printFooter() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                  ДЕМОНСТРАЦІЮ ЗАВЕРШЕНО                  ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }
}
