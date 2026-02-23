import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class ServicesRecreationModelTest {
    @ParameterizedTest
    // @CsvSource({"10000, 3000, 20000, 3","100000, 60000,150000,2"})
    @CsvFileSource(files = "src/test/resources/income.expenses.threshold.csv")
    void TestParameterized(int income, int expenses, int threshold, int expected) {
        ServicesRecreationModel service = new ServicesRecreationModel();
        // подготавливаем данные:

        int actual = service.calculate(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);


    }

}

