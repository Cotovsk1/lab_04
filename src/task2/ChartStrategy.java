package task2;

/**
 * The Strategy interface defines the common contract for all chart display algorithms.
 *
 * In the Strategy design pattern, this interface:
 * <ul>
 *   <li>Declares the method common to all supported algorithms</li>
 *   <li>Allows the Context to call the algorithm through this interface</li>
 *   <li>Enables interchangeable algorithm implementations</li>
 * </ul>
 *
 * Alternative names: Strategy, AbstractStrategy
 */
public interface ChartStrategy {
    /**
     * Displays the chart for the given data table.
     *
     * This method represents the algorithm interface that all concrete
     * strategies must implement. The Context delegates the display logic
     * to this method.
     *
     * Alternative method names: algorithmInterface(), execute()
     *
     * @param table the data table to be displayed as a chart
     */
    void displayChart(DataTable table);
}