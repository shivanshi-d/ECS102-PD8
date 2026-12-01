public class MonitorRunner {
    public static void main(String[] args) throws Exception {
        // Live mode: a new price every 2 seconds. Stop with Ctrl+C or the stop button.
        PriceFeed feed = new PriceFeed("AAPL");

        // TODO 8: create the monitor
        MarketMonitor monitor = new MarketMonitor();

        // TODO 9: read until the stream ends (a live stream never ends)
        String line = feed.readLine();
        while (line != null) {
            monitor.processTick(line);
            System.out.println(monitor);
            line = feed.readLine();
        }
    }
}