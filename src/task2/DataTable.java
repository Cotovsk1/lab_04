package task2;

/**
 * Клас Context зберігає посилання на об'єкт Strategy.
 *
 * У ЗАГАЛЬНОМУ ВИГЛЯДІ цей клас завжди називається: Context
 *
 * ОСНОВНІ ОБОВ'ЯЗКИ Context:
 * 1. Зберігає посилання на об'єкт Strategy
 * 2. Може визначати інтерфейс для доступу Strategy до своїх даних
 * 3. Делегує виконання алгоритму об'єкту Strategy
 *
 * СТРУКТУРА Context:
 * - strategy: Strategy - посилання на поточну стратегію
 * - setStrategy(Strategy s) - встановлення стратегії
 * - contextInterface() - метод, який викликає strategy.algorithmInterface()
 */
public class DataTable {
    // Дані контексту
    private String title;
    private java.util.Map<String, Double> data;

    // КЛЮЧОВЕ ПОЛЕ: Посилання на Strategy
    // У загальному вигляді: private Strategy strategy;
    private ChartStrategy chartStrategy;

    /**
     * Конструктор Context
     */
    public DataTable(String title) {
        this.title = title;
        this.data = new java.util.LinkedHashMap<>();
    }

    /**
     * КЛЮЧОВИЙ МЕТОД: setStrategy()
     * У загальному вигляді: void setStrategy(Strategy strategy)
     *
     * ПРИЗНАЧЕННЯ: Встановлення або зміна стратегії під час виконання
     * Це дозволяє динамічно змінювати поведінку об'єкта!
     */
    public void setChartStrategy(ChartStrategy chartStrategy) {
        this.chartStrategy = chartStrategy;
        System.out.println("✓ Стратегію змінено на: " +
                chartStrategy.getClass().getSimpleName());
    }

    /**
     * КЛЮЧОВИЙ МЕТОД: contextInterface() або executeStrategy()
     * У загальному вигляді: void contextInterface()
     *
     * ПРИЗНАЧЕННЯ: Делегує виконання об'єкту Strategy
     * Context НЕ знає деталей реалізації алгоритму!
     */
    public void display() {
        if (chartStrategy == null) {
            System.out.println(" Стратегія відображення не встановлена!");
            return;
        }

        // ДЕЛЕГУВАННЯ: Context передає роботу Strategy
        // У загальному вигляді: strategy.algorithmInterface()
        chartStrategy.displayChart(this);
    }

    // Методи для роботи з даними
    public void addData(String label, double value) {
        data.put(label, value);
    }

    public String getTitle() {
        return title;
    }

    public java.util.Map<String, Double> getData() {
        return new java.util.LinkedHashMap<>(data);
    }

    public void clearData() {
        data.clear();
    }

    public int size() {
        return data.size();
    }
}