package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CSVReader {

    public static Map<String, String> readTestData() {
        Map<String, String> dataMap = new HashMap<>();
        String csvFile = "src/test/resources/datos_busqueda.csv";
        String line = "";
        String cvsSplitBy = ",";

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            String headerLine = br.readLine();
            String dataLine = br.readLine();

            if (headerLine != null && dataLine != null) {
                String[] headers = headerLine.split(cvsSplitBy);
                String[] values = dataLine.split(cvsSplitBy);

                for (int i = 0; i < headers.length; i++) {
                    if (i < values.length) {
                        dataMap.put(headers[i].trim(), values[i].trim());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo el archivo CSV: " + e.getMessage());
        }
        return dataMap;
    }
}
