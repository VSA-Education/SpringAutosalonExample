package com.example.autosalon.controllers;

import com.example.autosalon.dto.CarRequestDTO;
import com.example.autosalon.models.Car;
import com.example.autosalon.services.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CarController {

    @Autowired
    CarService carService;

    @GetMapping("/cars")
    public List<Car> getCars(@RequestParam(name = "brand", required = false) String brand){
        return carService.getCars(brand);
    }

    @GetMapping("/cars/{id}")
    public Car getCar(@PathVariable(name = "id") Integer carID){
        return carService.findById(carID);
    }

    @PostMapping("/cars")
    public Car postCar(@RequestBody CarRequestDTO carRequestDTO){
        Car newCar = carRequestDTO.from();
        carService.addCar(newCar);
        return newCar;
    }

    @PutMapping("/cars/{id}")
    public Car putCar(@RequestBody CarRequestDTO carRequestDTO, @PathVariable(name = "id") Integer carID){
        Car findCar = carService.findById(carID);
        carRequestDTO.updateCar(findCar);
        return findCar;
    }

    @PatchMapping("/cars/{id}/price")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    //public ResponseEntity<String> ... - Если необходимо вернуть строку
    public void patchPrice(@RequestParam(name = "price", required = true) Double price,
                                           @PathVariable(name = "id") Integer carID){
        carService.updateCarPrice(carID, price);
        //return ResponseEntity.ok("Цена изменена");
    }

    @DeleteMapping("/cars/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCar(@PathVariable(name = "id") Integer carID){
        carService.removeCarById(carID);
    }
}
