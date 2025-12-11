package colllections;


import java.util.HashMap;
import java.util.Map;

class User {
    long id;
    String name;

    User(long id, String name) {
        this.id = id;
        this.name = name;
    }
}

class UserStore {

    Map<Long, User> users = new HashMap<>();

    void addUser(User user) {
        users.put(user.id, user);
        System.out.println("User added: " + user.name);
    }

    User getUser(long id) {
        return users.get(id);
    }

    void updateUser(User user) {
        users.put(user.id, user);
        System.out.println("User updated: " + user.name);
    }

    void deleteUser(long id) {
        users.remove(id);
        System.out.println("User deleted with ID: " + id);
    }
}

public class IdBasedlookup {
    public static void main(String[] args) {

        UserStore store = new UserStore();

        User u1 = new User(101L, "Pavan");
        store.addUser(u1);

        User found = store.getUser(101L);
        System.out.println("Found user: " + found.name);

        u1.name = "Pavan Updated";
        store.updateUser(u1);

        store.deleteUser(101L);
    }
}

