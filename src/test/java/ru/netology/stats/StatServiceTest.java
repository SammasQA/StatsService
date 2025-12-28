package ru.netology.stats;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StatServiceTest {
    private final StatService service = new StatService();
    private final long[] testSales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    void shouldCalculateTotalSales() {
        long expected = 180;
        long actual = service.calculateTotalSales(testSales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateAverageSale() {
        long expected = 15;
        long actual = service.calculateAverageSale(testSales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldFindLastMonthWithMaxSales() {
        int expected = 8; // Последний месяц с продажами 20 - август (8-й месяц)
        int actual = service.findLastMonthWithMaxSales(testSales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldFindLastMonthWithMinSales() {
        int expected = 9; // Последний месяц с продажами 7 - сентябрь (9-й месяц)
        int actual = service.findLastMonthWithMinSales(testSales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsBelowAverage() {
        int expected = 5; // Месяцы ниже среднего (15): 8,13,7,14,14
        int actual = service.countMonthsBelowAverage(testSales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsAboveAverage() {
        int expected = 5; // Месяцы выше среднего (15): 17,20,19,20,18
        int actual = service.countMonthsAboveAverage(testSales);
        assertEquals(expected, actual);
    }
}
