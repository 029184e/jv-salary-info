package core.basesyntax;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SalaryInfo {
    public String getSalaryInfo(String[] names, String[] data, String dateFrom, String dateTo) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        LocalDate from = LocalDate.parse(dateFrom, formatter);
        LocalDate to = LocalDate.parse(dateTo, formatter);

        String result = "";

        result += "Report for period " + dateFrom + " - " + dateTo;

        for (String name : names) {
            int salary = 0;

            for (String record : data) {

                String[] parts = record.split(" ");
                LocalDate workDate = LocalDate.parse(parts[0], formatter);

                if (!workDate.isBefore(from) && !workDate.isAfter(to)) {
                    if (parts[1].equals(name)) {
                        int hours = Integer.parseInt(parts[2]);
                        int rate = Integer.parseInt(parts[3]);
                        salary += hours * rate;

                    }
                }
            }

            result += System.lineSeparator() + name + " - " + salary;
        }

        return result;
    }
}
