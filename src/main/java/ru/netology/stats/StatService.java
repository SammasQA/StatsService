package ru.netology.stats;

public class StatService {
    //  Сумма  продаж
    public long calculateTotalSales(long[] sales) {
        long total = 0;
        for (long sale : sales) {
            total += sale;
        }
        return total;
    }

    // Средняя сумма продаж в месяц
    public long calculateAverageSale(long[] sales) {
        if (sales.length == 0) {
            return 0;
        }
        return calculateTotalSales(sales) / sales.length;
    }

    // Номер месяца с максимальными продажами
    public int findLastMonthWithMaxSales(long[] sales) {
        int maxMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }
        return maxMonth + 1;
    }

    //  Номер месяца с минимальными продажами
    public int findLastMonthWithMinSales(long[] sales) {
        int minMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }
        return minMonth + 1;
    }

    // Количество месяцев с продажами ниже среднего
    public int countMonthsBelowAverage(long[] sales) {
        long average = calculateAverageSale(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale < average) {
                count++;
            }
        }
        return count;
    }

    // Количество месяцев с продажами выше среднего
    public int countMonthsAboveAverage(long[] sales) {
        long average = calculateAverageSale(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale > average) {
                count++;
            }
        }
        return count;
    }
}