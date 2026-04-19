package org.example;

import java.util.ArrayList;
import java.util.List;

public final class CsvParser {


    public static List<List<String>> parseCsv(String csv) {
        if (csv == null) {
            throw new IllegalArgumentException("csv must be non-null");
        }

        List<List<String>> rows = new ArrayList<>();
        List<String> row = new ArrayList<>();
        StringBuilder field = new StringBuilder();

        boolean inQuotes = false;

        for (int i = 0; i < csv.length(); i++) {
            char c = csv.charAt(i);

            if (inQuotes) {
                if (c == '"') {

                    if (i + 1 < csv.length() && csv.charAt(i + 1) == '"') {
                        field.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {

                    field.append(c);
                }
            } else {
                switch (c) {
                    case '"' -> {

                        inQuotes = true;
                    }
                    case ',' -> {

                        row.add(field.toString());
                        field.setLength(0);
                    }
                    case '\n' -> {

                        row.add(field.toString());
                        field.setLength(0);


                        if (!isRowCompletelyEmpty(row)) {
                            rows.add(row);
                        }

                        row = new ArrayList<>();
                    }
                    case '\r' -> {

                        if (i + 1 < csv.length() && csv.charAt(i + 1) == '\n') {
                            i++;
                        }

                        row.add(field.toString());
                        field.setLength(0);

                        if (!isRowCompletelyEmpty(row)) {
                            rows.add(row);
                        }

                        row = new ArrayList<>();
                    }
                    default -> field.append(c);
                }
            }
        }


        if (inQuotes) {
            throw new IllegalArgumentException("Invalid CSV: unclosed quoted field");
        }


        row.add(field.toString());


        if (!isRowCompletelyEmpty(row)) {
            rows.add(row);
        }

        return rows;
    }

    private static boolean isRowCompletelyEmpty(List<String> row) {

        for (String cell : row) {
            if (cell != null && !cell.isEmpty()) return false;
        }
        return true;
    }

    private CsvParser() {}
}