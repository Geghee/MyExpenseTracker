package com.informatika.myexpensetrackergheya;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ExpenseDateUtil {

    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("d/M/yyyy", new Locale("id", "ID"));

    // Helper: Konversi String tanggal menjadi Calendar
    public static Calendar getDateCalendar(String dateString) {
        try {
            Date date = DATE_FORMAT.parse(dateString);
            if (date != null) {
                Calendar cal = Calendar.getInstance();
                cal.setTime(date);
                return cal;
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }

    // FILTER MINGGUAN
    public static List<Expense> filterByWeek(List<Expense> allExpenses) {
        List<Expense> filteredList = new ArrayList<>();
        Calendar currentCal = Calendar.getInstance();

        for (Expense expense : allExpenses) {
            Calendar expenseCal = getDateCalendar(expense.getDate());

            if (expenseCal != null) {
                boolean sameYear = expenseCal.get(Calendar.YEAR) == currentCal.get(Calendar.YEAR);
                boolean sameWeek = expenseCal.get(Calendar.WEEK_OF_YEAR) == currentCal.get(Calendar.WEEK_OF_YEAR);

                if (sameYear && sameWeek) {
                    filteredList.add(expense);
                }
            }
        }
        return filteredList;
    }

    // FILTER BULANAN
    public static List<Expense> filterByMonth(List<Expense> allExpenses) {
        List<Expense> filteredList = new ArrayList<>();
        Calendar currentCal = Calendar.getInstance();

        for (Expense expense : allExpenses) {
            Calendar expenseCal = getDateCalendar(expense.getDate());

            if (expenseCal != null) {
                boolean sameYear = expenseCal.get(Calendar.YEAR) == currentCal.get(Calendar.YEAR);
                boolean sameMonth = expenseCal.get(Calendar.MONTH) == currentCal.get(Calendar.MONTH);

                if (sameYear && sameMonth) {
                    filteredList.add(expense);
                }
            }
        }
        return filteredList;
    }
}