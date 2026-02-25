package com.securin.csv.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;
@Entity
@Data
@Table(name = "WEATHER")
public class Weather {
    @Id
    private Long id;

    @Column(name = "WEATHER_DATE")
    private LocalDate date;

    private Double temperature;
    private Double humidity;
    private Double pressure;

    @Column(name = "WEATHER_CONDITION")
    private String weatherCondition;

 public Long getId() {
	return id;
 }
 public void setId(Long id) {
	this.id = id;
 }
 public LocalDate getDate() {
	return date;
 }
 public void setDate(LocalDate date) {
	this.date = date;
 }
 public Double getTemperature() {
	return temperature;
 }
 public void setTemperature(Double temperature) {
	this.temperature = temperature;
 }
 public Double getHumidity() {
	return humidity;
 }
 public void setHumidity(Double humidity) {
	this.humidity = humidity;
 }
 public Double getPressure() {
	return pressure;
 }
 public void setPressure(Double pressure) {
	this.pressure = pressure;
 }
 public String getWeatherCondition() {
	return weatherCondition;
 }
 public void setWeatherCondition(String weatherCondition) {
	this.weatherCondition = weatherCondition;
 }
 
 
 
}
