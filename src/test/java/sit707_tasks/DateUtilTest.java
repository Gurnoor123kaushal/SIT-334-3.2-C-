package sit707_tasks;

import org.junit.Assert;
import org.junit.Test;

public class DateUtilTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "12345678";
        Assert.assertNotNull(studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Gurnoor Kaushal";
        Assert.assertNotNull(studentName);
    }

    @Test
    public void testMaxJanuary31ShouldIncrementToFebruary1() {
        DateUtil date = new DateUtil(31, 1, 2024);

        System.out.println("Before: " + date);
        date.increment();
        System.out.println("After: " + date);

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(2, date.getMonth());
    }

    @Test
    public void testMaxJanuary31ShouldDecrementToJanuary30() {
        DateUtil date = new DateUtil(31, 1, 2024);

        System.out.println("Before: " + date);
        date.decrement();
        System.out.println("After: " + date);

        Assert.assertEquals(30, date.getDay());
        Assert.assertEquals(1, date.getMonth());
    }

    @Test
    public void testNominalJanuary() {
        DateUtil date = new DateUtil(10, 1, 2024);
        date.increment();

        Assert.assertEquals(11, date.getDay());
    }

    @Test
    public void testMinJanuary1ShouldIncrementToJanuary2() {
        DateUtil date = new DateUtil(1, 1, 2024);
        date.increment();

        Assert.assertEquals(2, date.getDay());
        Assert.assertEquals(1, date.getMonth());
    }

    @Test
    public void testMinJanuary1ShouldDecrementToDecember31() {
        DateUtil date = new DateUtil(1, 1, 2024);
        date.decrement();

        Assert.assertEquals(31, date.getDay());
        Assert.assertEquals(12, date.getMonth());
        Assert.assertEquals(2023, date.getYear());
    }

    @Test
    public void testFeb28NonLeapShouldGoToMarch1() {
        DateUtil date = new DateUtil(28, 2, 2023);
        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(3, date.getMonth());
    }

    @Test
    public void testFeb29LeapYearShouldGoToMarch1() {
        DateUtil date = new DateUtil(29, 2, 2024);
        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(3, date.getMonth());
    }

    @Test
    public void testApril30ShouldGoToMay1() {
        DateUtil date = new DateUtil(30, 4, 2024);
        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(5, date.getMonth());
    }

    @Test
    public void testDecember31ShouldGoToNextYear() {
        DateUtil date = new DateUtil(31, 12, 2023);
        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(1, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }
}