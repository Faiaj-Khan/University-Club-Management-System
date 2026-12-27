package model;

import java.io.Serializable;
import java.time.LocalDate;

/** Custom immutable Date class used for all date fields. */
public class Date implements Serializable, Comparable<Date> {
    private static final long serialVersionUID = 1L;
    private final int day, month, year;

    public Date(int day, int month, int year) {
        LocalDate.of(year, month, day); // rejects invalid dates
        this.day = day; this.month = month; this.year = year;
    }
    public static Date today() {
        LocalDate d = LocalDate.now();
        return new Date(d.getDayOfMonth(), d.getMonthValue(), d.getYear());
    }
    public int getDay() { return day; }
    public int getMonth() { return month; }
    public int getYear() { return year; }

    @Override public int compareTo(Date o) {
        return LocalDate.of(year, month, day).compareTo(LocalDate.of(o.year, o.month, o.day));
    }
    @Override public String toString() { return String.format("%02d-%02d-%04d", day, month, year); }
}
