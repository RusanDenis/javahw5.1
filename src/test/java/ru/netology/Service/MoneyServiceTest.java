package ru.netology.Service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;


public class MoneyServiceTest {
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/bonus.csv")
    public void testVacationMonth(int income, int threhold, int expenses, int expected){
        MOneyService service = new MOneyService();
        int count = service.CulcMoney(income, expenses, threhold);
        Assertions.assertEquals(expected, count);

    }
}
