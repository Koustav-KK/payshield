package org.koustav.payshield.repository;

import org.koustav.payshield.entity.User;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserRepository {

    private final Map<Long,User> users = new ConcurrentHashMap<>();

    private final AtomicLong nextId = new AtomicLong(1);

    public User save(User user)
    {
        user.setId(nextId.getAndIncrement());
        users.put(user.getId(), user);
        return user;
    }
}
