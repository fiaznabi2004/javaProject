package bank.store;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bank.model.TransactionType;
import bank.model.Transfer;

public class transferRepo {
    Map<Long, Transfer> map;
    Path path = Paths.get("data", "transfer.csv");

    public transferRepo() {
        this.map = new HashMap<>();
        try {
            load();
        } catch (IOException e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public void RecordTransaction(Transfer t) {
        map.put(t.transferId(), t);
    }

    public void removeRecordTransaction(long Id) {
        map.remove(Id);
    }

    public Transfer findTransactionbById(long Id) {
        return map.get(Id);
    }

    public void writeFile(Transfer c) {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE)) {
            writer.write(c.transferId() + " , " + c.fromAcc_CustomerId() + " , " + c.toAcc_CustomerId()
                    + " , " + c.type()
                    + " , " + c.Amount()
                    + " , " + c.balanceAfter() + " , " + c.time());
            writer.newLine();

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private void load() throws IOException{
        if (!Files.exists(path)) {
            throw new NoSuchFileException("File dont exist");
        }
        List<String> repo = Files.readAllLines(path);
        if (repo.size() == 0) {
            return;
        }
        for (String str : repo) {
            String[] propertyArr = str.split(" , ");
            Transfer t = new Transfer(Long.parseLong(propertyArr[0]), Long.parseLong(propertyArr[1]),
                    Long.parseLong(propertyArr[2]), Instant.parse(propertyArr[3]), Integer.parseInt(propertyArr[4]),
                    TransactionType.valueOf(propertyArr[5]), Integer.parseInt(propertyArr[6]));
            map.put(t.transferId(), t);
        }
    }//Instant.parse(propertyArr[3])  This works if the writer saved it with instant.toString().

    public void writeAllFile() {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE)) {
            for (Transfer c : map.values()) {

                writer.write(c.transferId() + " , " + c.fromAcc_CustomerId() + " , "
                        + c.toAcc_CustomerId() + " , " + c.type()
                        + " , " + c.Amount()
                        + " , " + c.balanceAfter() + " , " + c.time());
                writer.newLine();
            }

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

}

// learn multithreading and concurrency and fix the transaction
//connect all the dots along with studying the Executioner thread and worker thread along with thread pool 