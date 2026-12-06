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

    public secure(boolean flag) {
        this.flag = flag;
    }

    public boolean getFlag(){
        return this.flag;
    }
    public synchronized void login(String Username, String Password)
            throws AuthenticationException, AccountNotFoundException {
        if (this.flag = true) {
            return;
        }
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
                throw new AccountNotFoundException("User has to signUp");
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        for (String str : list) {
            String[] str1 = str.split(" , ");
            if (str1[1].equals(String.valueOf(Username)) && (str1[2].equals(String.valueOf(Password)))) {
                this.flag = true;
                return;
            }
        }
        this.flag = false;
    }

    public synchronized void SignUp(String Username, String Password, String Confirmed_Password)
            throws AuthenticationException {
        if (this.flag) {
            return;
        }
        if (!(Password.equals(Confirmed_Password))) {
            throw new AuthenticationException("Password didnt match");
        }
        this.Username = Username;
        this.Password = Password;
        this.Confirmed_Password = Confirmed_Password;
        this.flag = true;

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {
            String Message = this.flag + " , " + this.Username + " , " + this.Password;
            writer.write(Message);
            writer.newLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public synchronized void ForgotPassword(String Username, String Password, String NewPassword,
            String Confirmed_Password)
            throws AuthenticationException {
        boolean flag1 = false;
        if (this.flag == false) {
            System.out.println("User has to login or SignUp");
            return;
        }
        if (!(this.Password.equals(Password))) {
            throw new AuthenticationException("Password didnt match");
        }
        if (Password != NewPassword) {
            throw new AuthenticationException("Passwords didnt match");
        }
        String newStr = null;
        List<String> list = null;
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {

            list = Files.readAllLines(path);
            for (String str : list) {
                String[] str1 = str.split(" , ");
                if ((str1[1].equals(Username)) && (str1[2].equals(Password))) {
                    newStr = str;
                    int idx = list.indexOf(str);
                    list.set(idx, newStr);
                    this.Password = NewPassword;
                    this.Confirmed_Password = Confirmed_Password;
                    flag1 = true;
                }
            }
            if (flag1) {
                Files.write(path, new byte[0]);
                for (String str : list) {
                    writer.write(str);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        this.flag = false;
    }

    public synchronized void signOut(String Username, String Password) {
        if (this.flag == false) {
            System.err.println("User need to login or signUp to use this Service");
            return;
        }
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            boolean flag1 = false;
            List<String> lines = Files.readAllLines(path);
            for (String str : lines) {
                String[] str1 = str.split(" , ");
                if ((str1[1].equals(Username) && (str1[2].equals(Password)))) {
                    str1[0] = "false";
                    String str2 = String.join(" , ", str1[0], str1[1], str1[2]);
                    int idx = str.indexOf(str);
                    lines.set(idx, str2);
                    flag1 = true;
                    break;
                }
            }
            if (flag1) {
                Files.write(path, new byte[0]); // it truncates the contents to zero bytes each time.
                                                // new byte[0] creates an empty byte array, an array that holds zero
                                                // bytes.
                for (String str : lines) {
                    writer.write(str);
                    writer.newLine();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
