package com.example.autosalon.services;

import com.example.autosalon.models.Car;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CarService {
    private ArrayList<Car> cars = new ArrayList<>(List.of(
            new Car("Lada", "Granta", 2014, 1500000.),
            new Car("Toyota", "Camry", 2020, 2800000.),
            new Car("Kia", "Rio", 2018, 1350000.),
            new Car("BMW", "X5", 2022, 8500000.),
            new Car("Hyundai", "Solaris", 2019, 1400000.)
    ));

    public Car findById(Integer id){
        return cars.stream().filter(car -> car.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Автомобиль с id="+id
                        +" не найден."));
    }

    public List<Car> getCars(String brand){
        return brand==null || brand.isBlank() ?
                cars :
        cars.stream()
                .filter(car -> car.getBrand().equals(brand))
                .toList();
    }

    public void addCar(Car car){
        cars.add(car);
    }

    public void updateCarPrice(Integer id, Double price){
        Car findCar = findById(id);
        findCar.setPrice(price);
    }

    public void removeCarById(Integer id){
        Car findCar = findById(id);
        cars.remove(findCar);
    }
}
