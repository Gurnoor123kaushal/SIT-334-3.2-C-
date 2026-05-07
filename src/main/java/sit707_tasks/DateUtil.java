package sit707_tasks;

public class DateUtil {

    private static String[] MONTHS = {
        "January", "February", "March", "April", "May", "June", 
        "July", "August", "September", "October", "November", "December"
    };

    private int day, month, year;

    public DateUtil(int day, int month, int year) {

        if (day < 1 || day > 31) {
            throw new RuntimeException("Invalid day");
        }

        if (month < 1 || month > 12) {
            throw new RuntimeException("Invalid month");
        }

        if (year < 1700 || year > 2024) {
            throw new RuntimeException("Invalid year");
        }

        if (day > monthDuration(month, year)) {
            throw new RuntimeException("Invalid day for this month");
        }

        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public void increment() {
        if (day < monthDuration(month, year)) {
            day++;
        } else if (month < 12) {
            day = 1;
            month++;
        } else {
            day = 1;
            month = 1;
            year++;
        }
    }

    // decrement date
    public void decrement() {
        if (day > 1) {
            day--;
        } else if (month > 1) {
            month--;
            day = monthDuration(month, year);
        } else {
            month = 12;
            year--;
            day = monthDuration(month, year);
        }
    }

    // month duration
    public static int monthDuration(int month, int year) {

        // simple leap year check (beginner level)
        if (month == 2) {
            if (year % 4 == 0) {
                return 29;
            } else {
                return 28;
            }
        }

        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        }

        return 31;
    }

    public String toString() {
        return day + " " + MONTHS[month - 1] + " " + year;
    }
}