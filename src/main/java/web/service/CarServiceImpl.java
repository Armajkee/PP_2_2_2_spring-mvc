package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final List<Car> cars = new ArrayList<>();

    public CarServiceImpl() {
        cars.add(new Car("BMW", 5, "Black"));
        cars.add(new Car("Audi", 3, "White"));
        cars.add(new Car("Mercedes", 7, "Silver"));
        cars.add(new Car("Toyota", 1, "Red"));
        cars.add(new Car("Honda", 2, "Blue"));
    }

    @Override
    public List<Car> getCars(int count) {
        if (count >= cars.size()) {
            return cars;
        }
        return cars.subList(0, count);
    }
}