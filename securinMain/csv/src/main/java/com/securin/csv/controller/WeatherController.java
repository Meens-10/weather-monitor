package com.securin.csv.controller;

import com.securin.csv.entity.Weather;
import com.securin.csv.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDate;
import java.util.List;
@RestController
@RequestMapping("/weather")
public class WeatherController {
    
    @Autowired
    private WeatherService service;

    @PostMapping("/upload")
    public String uploadCSV(@RequestParam("file") MultipartFile file) {
        service.saveCSV(file);
        return "CSV uploaded and data saved successfully";
    }
    
    @GetMapping("/date")
    public List<Weather> getByDate(@RequestParam String date) {
        return service.getByDate(LocalDate.parse(date));
    }

    @GetMapping("/month")
    public List<Weather> getByMonth(@RequestParam int year,
                                    @RequestParam int month) {
        return service.getByMonth(year, month);
    }
   
}