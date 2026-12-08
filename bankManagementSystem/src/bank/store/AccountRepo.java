package bank.store;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import bank.model.CurrentAccount;

public class AccountRepo {
    List<CurrentAccount> CurrentAcc;
    Path path = Paths.get("data", "accounts.csv");

    public AccountRepo(List<CurrentAccount> CurrentAcc) {
        this.CurrentAcc = CurrentAcc;
        load();
    }

    public Optional<CurrentAccount> giveCurrentAccount(long customerId, String id, boolean flag) {
        for (CurrentAccount currentAccount : CurrentAcc) {
            if (currentAccount.CustomerId() == customerId && currentAccount.Id().equals(id) && flag == true) {
                return Optional.of(currentAccount);
            }
        }
        return Optional.empty();
    }

    public void removeCurrAcc(long customer_id) {
        for (CurrentAccount acc : CurrentAcc) {
            if (acc.CustomerId() == customer_id) {
                int idx = CurrentAcc.indexOf(acc);
                CurrentAcc.remove(idx);
            }
        }
    }

    public void addCurrAcc(CurrentAccount acc, boolean flag) {
        if (flag) {
            CurrentAcc.add(acc);
        }
    }

    public List<CurrentAccount> FindAllCurrAcc() {
        return CurrentAcc;
    }

    public void writeFile(CurrentAccount c, boolean flag) {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE)) {
            writer.write(flag + " , " + c.CustomerId() + " , " + c.Id());
            writer.newLine();

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void writeAllFile(boolean flag) {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE)) {
            for (CurrentAccount c : CurrentAcc) {
                if (flag) {
                    writer.write(flag + " , " + c.CustomerId() + " , " + c.Id());
                    writer.newLine();
                }
                ;
            }

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private void load() {
        try {
            if (!Files.exists(path)) {
                throw new FileNotFoundException("File is not found");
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
            CurrentAccount cAcc = new CurrentAccount(Long.parseLong(arr[0]), arr[1]);
            CurrentAcc.add(cAcc);
        }
    }
}
