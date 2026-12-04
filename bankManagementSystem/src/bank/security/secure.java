package bank.security;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

import javax.security.auth.login.AccountNotFoundException;

import bank.exception.AuthenticationException;

public class secure {
    private int Idx;
    private String Username;
    private String Password;
    private String Confirmed_Password;
    private boolean flag;
    Path path = Paths.get("doc.txt");

    public secure(int Idx) {
        this.Idx = Idx;
        this.flag = false;
    }

    public synchronized void login(String Username, String Password, int Idx)
            throws AuthenticationException, AccountNotFoundException {
        if (!(this.Username.equals(Username))) {
            throw new AuthenticationException("Username Didnt match");
        }
        if (!(this.Password.equals(Password))) {
            throw new AuthenticationException("Password didnt match");
        }
        List<String> list = null;
        try {
            list = Files.readAllLines(path);
            if (list.size() == 0) {
                throw new AccountNotFoundException("No account found");
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        for (String str : list) {
            String[] str1 = str.split(" , ");
            if (str1[0].equals(String.valueOf(Idx))) {
                this.flag = true;
                return;
            }
        }
        this.flag = false;
    }

    public synchronized void SignUp(String Username, String Password, String Confirmed_Password) throws AuthenticationException {
        if (!(Password.equals(Confirmed_Password))) {
            throw new AuthenticationException("Password didnt match");
        }
        this.Username = Username;
        this.Password = Password;
        this.Confirmed_Password = Confirmed_Password;
        this.flag = true;

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {
            String Message = this.Idx + " , " + this.Username + " , " + this.Password;
            writer.write(Message);
            writer.newLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public synchronized void ForgotPassword(String Password, String NewPassword, String Confirmed_Password, int Idx)
            throws AuthenticationException {
        if (!(this.Password.equals(Password))) {
            throw new AuthenticationException("Password didnt match");
        }
        this.Password = NewPassword;
        this.Confirmed_Password = Confirmed_Password;
        this.flag = false;
        String newStr = null;
        List<String> list = null;
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {

            list = Files.readAllLines(path);
            for (String str : list) {
                String[] str1 = str.split(" , ");
                if (str1[2].equals(this.Password)) {
                    newStr = str;
                    int idx = list.indexOf(str);
                    list.set(idx, newStr);
                }
            }

            for (String str : list) {
                writer.write(str);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
