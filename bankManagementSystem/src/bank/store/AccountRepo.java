package bank.store;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Optional;

import bank.model.CurrentAccount;
import bank.model.SavingsAccount;

public class AccountRepo {
    List<CurrentAccount> CurrentAcc;
    List<SavingsAccount> SavingAcc;
    Path path = Paths.get("data", "accounts.csv");

    public AccountRepo(List<CurrentAccount> CurrentAcc, List<SavingsAccount> SavingAcc) {
        this.CurrentAcc = CurrentAcc;
        this.SavingAcc = SavingAcc;
        load();
    }

    public Optional<CurrentAccount> giveCurrentAccount(long customerId) {
        for (CurrentAccount currentAccount : CurrentAcc) {
            if (currentAccount.CustomerId() == customerId) {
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

    public List<CurrentAccount> FindAllCurrAcc() {
        return CurrentAcc;
    }

    public List<SavingsAccount> FindAllSavingAcc() {
        return SavingAcc;
    }

    public void removeSavingAcc(long customer_id) {
        for (SavingsAccount acc : SavingAcc) {
            if (acc.CustomerId() == customer_id) {
                int idx = SavingAcc.indexOf(acc);
                SavingAcc.remove(idx);
            }
        }
    }

    public Optional<SavingsAccount> giveSavingAccount(long customerId) {
        for (SavingsAccount savingAccount : SavingAcc) {
            if (savingAccount.CustomerId() == customerId) {
                return Optional.of(savingAccount);
            }
        }
        return Optional.empty();
    }

    public void writeFile(CurrentAccount c) {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE)) {
            writer.write(c.CustomerId() + " , " + c.Id());
            writer.newLine();

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void writeAllFile() {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE)) {
            for (CurrentAccount c : CurrentAcc) {

                writer.write(c.CustomerId() + " , " + c.Id());
                writer.newLine();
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
