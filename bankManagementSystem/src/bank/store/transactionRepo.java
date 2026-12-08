package bank.store;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bank.model.Transaction;
import bank.model.TransactionType;

public class transactionRepo {
    private final Map<Long, Transaction> map;
    Path path = Paths.get("data", "transaction.csv");

    public transactionRepo(Map<Long, Transaction> map) {
        this.map = map;
        try {
            load();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public void addRecordTransaction(Transaction t) {
        map.put(t.CustomerId(), t);
    }

    public void removeRecordTransaction(long ID) {
        map.remove(ID);
    }

    public Transaction findById(long ID) {
        return map.get(ID);
    }

    public void writeFile(Transaction c) {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE)) {
            writer.write(c.CustomerId() + " , " + c.id() + " , " + c.type() + " , " + c.Amount()
                    + " , " + c.balanceAfter() + " , " + c.timestamp());
            writer.newLine();

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void writeAllFile() {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE)) {
            for (Transaction c : map.values()) {

                writer.write(c.CustomerId() + " , " + c.id() + " , " + c.Amount()
                        + " , " + c.balanceAfter() + " , " + c.timestamp() + " , " + c.type());
                writer.newLine();
            }

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private void load() throws FileNotFoundException {
        List<String> list = null;
        if (!Files.exists(path)) {
            throw new FileNotFoundException("We cant find the file");
        }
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
            Transaction t = new Transaction(Long.parseLong(arr[0]), arr[1], Integer.parseInt(arr[2]),
                    Integer.parseInt(arr[3]), Instant.parse(arr[4]), TransactionType.valueOf(arr[5]));
            map.put(t.CustomerId(), t);
        }
    }
}

