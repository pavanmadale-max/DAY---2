
abstract class BaseModel {
    int id;

    BaseModel(int id) {
        this.id = id;
    }
}

interface Repo<T extends BaseModel> {
    void save(T obj);
    T find(int id);
    void update(T obj);
    void delete(int id);
}

class UserModel extends BaseModel {
    String name;

    UserModel(int id, String name) {
        super(id);
        this.name = name;
    }
}

class UserRepo implements Repo<UserModel> {

    UserModel[] data = new UserModel[10];  // simple array

    public void save(UserModel user) {
        data[user.id] = user;       // store based on id
        System.out.println("Saved: " + user.name);
    }

    public UserModel find(int id) {
        return data[id];
    }

    public void update(UserModel user) {
        data[user.id] = user;
        System.out.println("Updated: " + user.name);
    }

    public void delete(int id) {
        data[id] = null;
        System.out.println("Deleted user with id: " + id);
    }
}

public class MainApp {
    public static void main(String[] args) {

        UserRepo repo = new UserRepo();

        UserModel u1 = new UserModel(1, "Pavan");

        repo.save(u1);

        UserModel found = repo.find(1);
        System.out.println("Found: " + found.name);

        u1.name = "Pavan Updated";
        repo.update(u1);

        repo.delete(1);
    }
}
