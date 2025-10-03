package co.com.banco.inmemory.shared.common.infra.config;

import co.com.banco.model.authentication.signup.model.User;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryUserStore {

    private final ConcurrentHashMap<String, User> users = new ConcurrentHashMap<>();

    public void save(User user) {
        users.put(user.getEmail().getValue(), user);
    }

    public User findByEmail(String email) {
        return users.get(email);
    }

    public boolean exists(String email) {
        return users.containsKey(email);
    }

    public Collection<User> findAll() {
        return users.values();
    }

}
