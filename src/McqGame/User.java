package McqGame;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;
import java.util.Scanner;

public class User {
    protected String username;
    protected String firstName;
    protected String lastName;
    protected String role;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }


    public void change_Username(String fname, String lname, String username) {
        String[] fileData;
        File file = new File("users.txt");
        try {
            int rows = 0;
            Scanner jin = new Scanner(file);
            while (jin.hasNextLine()) {
                String a = jin.nextLine();
                rows++;

            }

            jin.close();
            fileData = new String[rows];
            jin = new Scanner(file);
            int i = 0;
            while (jin.hasNextLine()) {
                fileData[i] = jin.nextLine();
                i++;

            }

            for (int j = 0; j < i; j++) {

                if (Objects.equals(fileData[j], username)) {


                    if (Objects.equals(fileData[j + 2], firstName)) {
                        fileData[j + 2] = fname;

                        if (Objects.equals(fileData[j + 3], lastName)) {
                            fileData[j + 3] = lname;
                            this.firstName = fname;
                            this.lastName = lname;
                            break;
                        }

                    }
                }
            }









            jin.close();
            FileWriter fileWriter = new FileWriter(file);
            for (int j = 0; j < rows; j++) {
                if (j == rows - 1) {
                    fileWriter.write(fileData[j]);
                } else {
                    fileWriter.write(fileData[j] + '\n');
                }
            }
            fileWriter.close();

        } catch (FileNotFoundException e) {
        } catch (IOException e) {

        }

    }

    public void switch_Acc() {
        new Account_SwitchFrame();
    }
}