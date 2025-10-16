import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


class MoneyTest {

    @Test
    void MoneyConstructTest() {
        Money dough = new Money();
        assertEquals(0, dough.getMajor());
        assertEquals(0, dough.getMinor());

    }

    @Test
    void addCentsSmallTest() {
        Money dough = new Money(5,45);
        dough.addCents(23);
        assertEquals(5,dough.getMajor());
        assertEquals(68,dough.getMinor());

    }

    @Test
    void addCentsBigTest() {
        Money dough = new Money(5,45);
        dough.addCents(8888);
        assertEquals(94,dough.getMajor());
        assertEquals(33,dough.getMinor());

    }

    @Test
    void addDollarsSmallTest() {
        Money dough = new Money(23,23);
        dough.addDollars(23);
        assertEquals(46, dough.getMajor());
        assertEquals(23, dough.getMinor());

    }

    @Test
    void addDollarsBigTest() {
        Money dough = new Money(23,23);
        dough.addDollars(8888);
        assertEquals(8911, dough.getMajor());
        assertEquals(23, dough.getMinor());

    }

    @Test
    void addMoneyTest() {
        Money dough = new Money(49,99);
        Money cash = new Money(9,49);
        dough.addMoney(cash);
        assertEquals(59, dough.getMajor());
        assertEquals(48, dough.getMinor());

    }

    @Test
    // tests with a non float conversion rate
    void convertTest1() {
        Money dough = new Money(11,99);
        Money cash = dough.convert(1428, "KRW");
        assertEquals("KRW", cash.getUnits());
        assertEquals(17121, cash.getMajor());
        assertEquals(72, cash.getMinor());

    }

    @Test
    // tests with a float conversion rate
    void convertTest2() {
        Money dough = new Money(59,51);
        Money cash = dough.convert(1.54f, "AUD");
        assertEquals("AUD", cash.getUnits());
        assertEquals(91, cash.getMajor());
        assertEquals(43, cash.getMinor());

    }
}