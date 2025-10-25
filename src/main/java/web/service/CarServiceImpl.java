package web.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import web.controller.CarController;
import web.model.Car;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarServiceImpl implements CarService {

    private final List<Car> cars = Arrays.asList(
            new Car(5, "BMW X5", "Белый"),
            new Car(6, "Audi A6", "Черный"),
            new Car(3, "Ford Focus", "Красный"),
            new Car(9, "Honda Civic", "Синий"),
            new Car(1, "Lada Granta", "Серый")
    );



    @Override
    public List<Car> index(int count) {
        if (count >= cars.size() || count < 1) {
            return cars;
        }
        return cars.stream()
                .limit(count)
                .collect(Collectors.toList());
    }
}
