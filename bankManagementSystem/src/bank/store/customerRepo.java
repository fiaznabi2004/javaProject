package bank.store;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import bank.exception.AccountNotFoundException;
import bank.model.Customer;

public class customerRepo {
    private final Map<Long, Customer> map;
    Path path = Paths.get("data", "customer.csv");

    public customerRepo() {
        this.map = new HashMap<>();
        load();

    }

    public void setCustomer(Customer c) throws AccountNotFoundException {
        if (c.CustomerId() == 0) {
            throw new AccountNotFoundException("No customer Found");
        }
        map.put(c.CustomerId(), c);
    }

    public Customer FindById(long ID) throws AccountNotFoundException {
        if (map.get(ID) == null) {
            throw new AccountNotFoundException("Customer not Found");
        }
        return map.get(ID);
    }

    public boolean isCustomerPresent(long id) {
        return map.containsKey(id);
    }

    public void writeFile(Customer c) {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE)) {
            writer.write(c.name() + " , " + c.Id() + " , " + c.CustomerId());
            writer.newLine();

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void writeAllFile() {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE)) {
            for (Customer c : map.values()) {

                writer.write(c.name() + " , " + c.CustomerId() + " , " + c.age() + " , " + c.Id());
                writer.newLine();
            }

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private void load() {
        try {
            if (!Files.exists(path)) {
                throw new FileNotFoundException("File is not present");
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        List<String> list = null;
        try {
            list = Files.readAllLines(path);
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (list.size() == 0) {
            return;
        }

        for (String str : list) {
            String[] arr = str.split(" , ");
            Customer cust = new Customer(arr[0], Long.parseLong(arr[1]), Integer.parseInt(arr[2]), arr[3]);
            map.put(cust.CustomerId(), cust);
        }
    }
}

/*
 * HashMap is the default. If you just need key-value lookup and don't care
 * about order, use this.
 * LinkedHashMap is for when you need to iterate in the order items were added,
 * or for building an LRU cache (access-order mode with removeEldestEntry).
 * TreeMap is for when you need keys kept sorted, or range queries like
 * "all keys between 10 and 50", "the smallest key", or "the first key ≥ 25"
 * (firstKey(), floorKey(), ceilingKey(), subMap()).
 * 
 * Map, SortedMap, and NavigableMap are interfaces, so you can't create them
 * directly. Best practice is to declare the variable with the interface and
 * instantiate a concrete class:
 */