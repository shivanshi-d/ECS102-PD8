/*
 * Name: Shivanshi Dutt
 * Lab: Real-Time Financial Monitor (live data version)
 *
 * Questions
 * 1. We can find the highest, lowest, and average price of a never-ending stream
 *    without an array because we only keep running totals. Each new price is
 *    compared to the current high and low, and added to priceSum while totalTicks
 *    counts how many prices we have seen. The average is priceSum / totalTicks,
 *    so we never need to store old prices.
 *
 * 2. If lowestPrice starts at 0 with no first-tick case, Low will always print
 *    $0.00, because no real price is ever lower than 0, so the lowest price is
 *    never updated.
 *
 * 3. If the runner never gets the next price at the bottom of the loop, the same
 *    price is processed over and over (or the loop never moves forward), so the
 *    dashboard never shows new data.
 *
 * 4. They are instance variables because their values must be remembered between
 *    calls to processTick. Local variables would be created fresh and erased every
 *    time the method runs, so the high, low, and totals would be lost.
 *
 * 5. No. The median requires sorting all of the prices and finding the middle one,
 *    which means you would need to store every price, not just a few tracking
 *    variables.
 */
public class MarketMonitor
{
    private double currentPrice;
    private double tickChange;
    private double highestPrice;
    private double lowestPrice;
    private int totalTicks;
    private double priceSum;

    public MarketMonitor()
    {
        currentPrice = 0;
        tickChange = 0;
        highestPrice = 0;
        lowestPrice = 0;
        totalTicks = 0;
        priceSum = 0;
    }

    public void processTick(double price)
    {
        // tick change: 0 on the first tick, otherwise new price minus old price
        if (totalTicks == 0)
        {
            tickChange = 0;
        }
        else
        {
            tickChange = price - currentPrice;
        }
        currentPrice = price;

        // count and running total
        totalTicks++;
        priceSum += currentPrice;

        // high and low (first tick sets both)
        if (totalTicks == 1)
        {
            highestPrice = currentPrice;
            lowestPrice = currentPrice;
        }
        else if (currentPrice > highestPrice)
        {
            highestPrice = currentPrice;
        }
        else if (currentPrice < lowestPrice)
        {
            lowestPrice = currentPrice;
        }
    }

    public double getCurrentPrice()
    {
        return currentPrice;
    }

    public double getHighestPrice()
    {
        return highestPrice;
    }

    public double getLowestPrice()
    {
        return lowestPrice;
    }

    public int getTotalTicks()
    {
        return totalTicks;
    }

    public double getAveragePrice()
    {
        if (totalTicks == 0)
        {
            return 0.0;
        }
        return priceSum / totalTicks;
    }

    public String toString()
    {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}
