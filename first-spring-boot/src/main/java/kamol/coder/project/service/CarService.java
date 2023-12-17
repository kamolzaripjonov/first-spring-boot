package kamol.coder.project.service;

import kamol.coder.project.entity.Car;
import kamol.coder.project.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {
    private final CarRepository carRepository;

    public List<Car> getAll() {
        return carRepository.findAll();
    }

    public Car getById(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));
    }

    public Car create(Car car) {
        return carRepository.save(car);
    }

    public Car update(Long id, Car updatedCar) {
        Car car = getById(id);
        car.setModel(updatedCar.getModel());
        car.setBrand(updatedCar.getBrand());
        car.setYear(updatedCar.getYear());
        car.setPrice(updatedCar.getPrice());
        return carRepository.save(car);
    }

    public void delete(Long id) {
        carRepository.deleteById(id);
    }
}
