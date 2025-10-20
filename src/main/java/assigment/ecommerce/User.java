package assigment.ecommerce;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class User {
    private static final AtomicInteger ID_COUNTER = new AtomicInteger(100);

    private final int id;
    private String name;
    private String email;
    private String password;
    protected String role;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public User(String name, String email, String password) {
        this.id = ID_COUNTER.getAndIncrement();
        this.name = name;
        this.email = email;
        this.password = password;
    }
}