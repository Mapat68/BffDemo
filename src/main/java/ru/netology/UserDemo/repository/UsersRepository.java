package ru.netology.UserDemo.repository;

import org.springframework.stereotype.Repository;
import ru.netology.UserDemo.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UsersRepository {
    private final Map<Integer, User> userRepository = new ConcurrentHashMap<>();

    public UsersRepository() {
        repoInit();
    }

    public Optional<User> getUserById(int id) {
        return Optional.ofNullable(userRepository.get(id));
    }

    public List<User> getAllUsers(){
        return new ArrayList<>(userRepository.values());
    }

    private void repoInit() {
        User user1 = new User(1, "Иван", "Иванов", "г.Ташкент, ул.Ленина 11", "+79173498764", "ivan.iv@yandex.org");
        User user2 = new User(2, "Александр", "Елевский", "г.Ташкент, ул.Ленина 14", "+79173417349", "a.lefsky@mail.org");
        User user3 = new User(3, "Петр", "Туменов", "г.Абакан, ул.Ленина 4", "+79173417349", "a.tumenov@google.org");
        userRepository.put(1, user1);
        userRepository.put(2, user2);
        userRepository.put(3, user3);

    }
}
