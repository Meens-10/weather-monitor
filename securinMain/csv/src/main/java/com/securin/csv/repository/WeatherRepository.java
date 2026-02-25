package com.securin.csv.repository;
import com.securin.csv.entity.Weather;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
public interface WeatherRepository extends JpaRepository<Weather , Long>{
      List<Weather> findByDate(LocalDate Date);
      List<Weather> findByDateBetween(LocalDate start , LocalDate end );
      
}
