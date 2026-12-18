package com.example.autosalon.dto;

import com.example.autosalon.models.Car;

public record CarRequestDTO(
        String brand,
        String model,
        Integer year,
        Double price
) {

public static Car from(CarRequestDTO carRequestDTO){
    return new Car(carRequestDTO.brand(), carRequestDTO.model(), carRequestDTO.year(), carRequestDTO.price());
}

public Car from(){
    return from(this);
}

public static CarRequestDTO to(Car car){
    return new CarRequestDTO(car.getBrand(), car.getModel(), car.getYear(), car.getPrice());
}

public void updateCar(Car car){
    car.setBrand(this.brand);
    car.setModel(this.model);
    car.setPrice(this.price);
    car.setYear(this.year);
}

}
