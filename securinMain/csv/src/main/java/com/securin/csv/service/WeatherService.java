package com.securin.csv.service;

import com.securin.csv.entity.Weather;

import com.securin.csv.repository.WeatherRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class WeatherService {


    private final WeatherRepository weatherrepository;

    public WeatherService(WeatherRepository weatherrepository) {
        this.weatherrepository = weatherrepository;
    }

    public void saveCSV(MultipartFile file) {

        try (BufferedReader br =
                     new BufferedReader(new InputStreamReader(file.getInputStream()))) {

            String line = br.readLine(); // skip header
            long id = 1;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                try {

                    Weather w = new Weather();
                    w.setId(id++);

                    // 🔹 Date parsing
                    String rawDate = data[0].split("-")[0];
                    DateTimeFormatter formatter =
                            DateTimeFormatter.ofPattern("yyyyMMdd");
                    w.setDate(LocalDate.parse(rawDate, formatter));

                    // 🔹 SAFE numeric parsing
                    w.setTemperature(parseDoubleSafe(data[1]));
                    w.setHumidity(parseDoubleSafe(data[3]));
                    w.setPressure(parseDoubleSafe(data[6]));

                    // 🔹 Condition text (last column usually)
                    w.setWeatherCondition(data[data.length - 1]);

                    weatherrepository.save(w);

                } catch (Exception rowError) {
                    // skip bad row
                    System.out.println("Skipped row: " + line);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private Double parseDoubleSafe(String value) {
        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return 0.0;
        }
    }
	public List<Weather> getByDate(LocalDate date) {
        return weatherrepository.findByDate(date);
    }

    public List<Weather> getByMonth(int year, int month) {

        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        return weatherrepository.findByDateBetween(start, end);
    }
}