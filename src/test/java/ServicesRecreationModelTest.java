import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ServicesRecreationModelTest {
    @Test
    void Test1() {
        ServicesRecreationModel service = new ServicesRecreationModel();
        // подготавливаем данные:
        int income = 10_000;
        int expenses = 3_000;
        int threshold = 20_000;
        int expected = 3;
        int actual = service.calculate(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);


    }

    @Test
    void Test2() {
        ServicesRecreationModel service = new ServicesRecreationModel();
        // подготавливаем данные:
        int income = 100_000;
        int expenses = 60_000;
        int threshold = 150_000;
        int expected = 2;
        int actual = service.calculate(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);


    }
}
