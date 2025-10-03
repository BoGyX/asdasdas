package ru.kors.spring_security_example.services;

import lombok.AllArgsConstructor;
import net.datafaker.Faker;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;  // ✅ добавить импорт
import ru.kors.spring_security_example.models.Application;
import ru.kors.spring_security_example.repository.UserRepository;
import ru.kors.spring_security_example.models.MyUser;

import java.util.List;
import java.util.stream.IntStream;

@Service
@AllArgsConstructor
public class AppService {
    private List<Application> applications;
    private UserRepository repository;
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void loadAppInDB() {
        Faker faker = new Faker();
        applications = IntStream.rangeClosed(1, 100)
                .mapToObj(i -> Application.builder()
                        .id(i)
                        .brand(faker.vehicle().make())
                        .model(faker.vehicle().model())
                        .price(String.valueOf(faker.number().numberBetween(500000, 5000000)))
                        .build()
                )
                .toList();

    }

    public List<Application> allApplication() {
        return applications;
    }

    public Application applicationById(int id) {
        return applications.stream()
                .filter(app -> app.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void addUser(MyUser user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
       repository.save(user);
    }
}
