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
    private String Username;
    private String Password;
    private String Confirmed_Password;
    private boolean flag;
    private final Path path = Paths.get("doc.txt");

    public secure(boolean flag) {
        this.flag = flag;
    }

    public boolean getFlag() {
        return this.flag;
    }

    public synchronized void login(String Username, String Password)
            throws AuthenticationException, AccountNotFoundException {
        if (this.flag) {
            return;
        }

        List<String> list;
        try {
            list = Files.readAllLines(path);
        } catch (IOException e) {
            throw new AccountNotFoundException("User has to signUp");
        }
        if (list.isEmpty()) {
            throw new AccountNotFoundException("User has to signUp");
        }

        for (String str : list) {
            String[] values = str.split(" , ", -1);
            if (values.length == 3
                    && values[1].equals(Username)
                    && values[2].equals(Password)) {
                this.flag = true;
                this.Username = Username;
                this.Password = Password;
                this.Confirmed_Password = Password;
                return;
            }
        }
        this.flag = false;
        throw new AuthenticationException("Username or password did not match");
    }

    public synchronized void SignUp(String Username, String Password, String ConfirmedPassword)
            throws AuthenticationException {
        if (this.flag) {
            return;
        }
        if (!Password.equals(ConfirmedPassword)) {
            throw new AuthenticationException("Password did not match");
        }

        this.Username = Username;
        this.Password = Password;
        this.Confirmed_Password = ConfirmedPassword;
        this.flag = true;

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {
            writer.write(this.flag + " , " + this.Username + " , " + this.Password);
            writer.newLine();
        } catch (IOException e) {
            this.flag = false;
            throw new AuthenticationException("Could not save signup: " + e.getMessage());
        }
    }

    public synchronized void ForgotPassword(String Username, String Password, String NewPassword,
            String ConfirmedPassword) throws AuthenticationException {
        if (!this.flag) {
            throw new AuthenticationException("User has to login or signUp");
        }
        if (!Password.equals(this.Password)) {
            throw new AuthenticationException("Password did not match");
        }
        if (!NewPassword.equals(ConfirmedPassword)) {
            throw new AuthenticationException("Passwords did not match");
        }

        try {
            List<String> lines = Files.readAllLines(path);
            boolean updated = false;
            for (int i = 0; i < lines.size(); i++) {
                String[] values = lines.get(i).split(" , ", -1);
                if (values.length == 3
                        && values[1].equals(Username)
                        && values[2].equals(Password)) {
                    lines.set(i, values[0] + " , " + values[1] + " , " + NewPassword);
                    updated = true;
                    break;
                }
            }
            if (!updated) {
                throw new AuthenticationException("Username or password did not match");
            }
            try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.TRUNCATE_EXISTING)) {
                for (String line : lines) {
                    writer.write(line);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            throw new AuthenticationException("Could not update password: " + e.getMessage());
        }

        this.Password = NewPassword;
        this.Confirmed_Password = ConfirmedPassword;
        this.flag = false;
    }

    public synchronized void signOut(String Username, String Password) {
        if (!this.flag) {
            System.err.println("User need to login or signUp to use this Service");
            return;
        }
        try {
            List<String> lines = Files.readAllLines(path);
            boolean updated = false;
            for (int i = 0; i < lines.size(); i++) {
                String[] values = lines.get(i).split(" , ", -1);
                if (values.length == 3
                        && values[1].equals(Username)
                        && values[2].equals(Password)) {
                    lines.set(i, "false , " + values[1] + " , " + values[2]);
                    updated = true;
                    break;
                }
            }
            if (!updated) {
                return;
            }
            try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.TRUNCATE_EXISTING)) {
                for (String line : lines) {
                    writer.write(line);
                    writer.newLine();
                }
            }
            this.flag = false;
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
