import java.util.ArrayList;

abstract class CoreEntity {
    int id;

    CoreEntity(int id) {
        this.id = id;
    }
}

interface DataRepo<T extends CoreEntity> {
    void save(T obj);
    T find(int id);
    void update(T obj);
    void delete(int id);
}

class SimpleMemoryRepo<T extends CoreEntity> implements DataRepo<T> {

    ArrayList<T> list = new ArrayList<>();

    public void save(T obj) {
        list.add(obj);
        System.out.println("Saved ID: " + obj.id);
    }

    @Override
    public T find(int id) {
        for (T item : list) {
            if (item.id == id) {
                return item;
            }
        }
        return null;
    }

    public void update(T obj) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id == obj.id) {
                list.set(i, obj);
                System.out.println("Updated ID: " + obj.id);
                return;
            }
        }
    }


    public void delete(int id) {
        list.removeIf(item -> item.id == id);
        System.out.println("Deleted ID: " + id);
    }
}

class CustomerEntity extends CoreEntity {
    String name;

    CustomerEntity(int id, String name) {
        super(id);
        this.name = name;
    }
}

public class InMemory {
    public static void main(String[] args) {

        SimpleMemoryRepo<CustomerEntity> repo = new SimpleMemoryRepo<>();

        CustomerEntity c1 = new CustomerEntity(1, "Pavan");

        repo.save(c1);

        CustomerEntity found = repo.find(1);
        System.out.println("Found: " + found.name);

        c1.name = "Pavan Updated";
        repo.update(c1);

        repo.delete(1);
    }
}

