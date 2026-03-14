package McqGame;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;
import java.util.Scanner;

public class Admin extends User {


    public Admin(User user) {
        this.username = user.username;
        this.firstName = user.firstName;
        this.lastName = user.lastName;
        this.role = user.role;

    }

                                    // Below function is for counting the users
    int countUsers() {
        int count = 0;
        File file = new File("users.txt");
        Scanner jin = null;
        try {
            jin = new Scanner(file);
            while (jin.hasNextLine()) {
                String a = jin.nextLine();
                count++;
            }
            jin.close();
            count /= 5;
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        return count;


    }

    void addNewUser(String username, String password, String role) {
        try {
            FileWriter fw = new FileWriter("users.txt", true);
            fw.write("\n" + username + "\n");
            fw.write(password + "\n");
            fw.write("user\n");
            fw.write("user\n");
            fw.write(role);
            fw.close();

        } catch (IOException e) {

        }


    }

    boolean equals_to(String userr, String Role) {

        User user = new User();
        File file = new File("users.txt");

        try {
            Scanner jin = new Scanner(file);
            while (jin.hasNextLine()) {
                user.username = jin.nextLine();
                String password = jin.nextLine();
                user.firstName = jin.nextLine();
                user.lastName = jin.nextLine();
                user.role = jin.nextLine();
                if (Objects.equals(userr, user.username)) {
                    if (Objects.equals(role, user.role)) {
                        return false;
                    }
                }
            }
            jin.close();
        } catch (FileNotFoundException e) {
        }
        return true;
    }

    User[] ReadAllUsers() {
        User[] users = null;
        int total_users = 0;
        int dataSize = 0;

        File file = new File("users.txt");

        try {
            Scanner jin = new Scanner(file);
            while (jin.hasNextLine()) {
                String a = jin.nextLine();
                dataSize++;
            }
            jin.close();
            total_users = dataSize / 5;
            users = new User[total_users];

            for (int i = 0; i < total_users; i++) {
                users[i] = new User();
            }
            int count = 0;
            jin = new Scanner(file);
            while (jin.hasNextLine()) {

                users[count].username = jin.nextLine();
                String a = jin.nextLine();
                users[count].firstName = jin.nextLine();
                users[count].lastName = jin.nextLine();
                users[count].role = jin.nextLine();
                count++;
            }
            jin.close();


        } catch (FileNotFoundException e) {

        }
        return users;
    }


    String[] readAllQuestions() {
        String[] data = null;
        File file = new File("Questions.txt");
        int lines = 0;
        try {
            Scanner jin = new Scanner(file);
            while (jin.hasNextLine()) {
                String a = jin.nextLine();
                lines++;

            }
            jin.close();
            data = new String[lines];
            jin = new Scanner(file);
            for (int i = 0; i < lines; i++) {
                data[i] = jin.nextLine();
            }
            jin.close();

        } catch (FileNotFoundException e) {
        }
        return data;
    }

    void addQuestion(String[] question) {
        try {
            FileWriter fw = new FileWriter("Questions.txt", true);
            for (String a : question) {
                fw.write(a + "\n");
            }
            fw.close();
        } catch (IOException e) {
        }
    }

    boolean checkQuestionExistance(String type, String Question) {
        File file = new File("Questions.txt");
        try {
            Scanner jin = new Scanner(file);
            while (jin.hasNextLine()) {
                String a = jin.nextLine();
                String b = jin.nextLine();
                if (Objects.equals(type, a)) {
                    if (Objects.equals(Question, b)) {
                        return false;
                    }
                }
            }
            jin.close();
        } catch (FileNotFoundException e) {
        }
        return true;
    }

    public void writeQuestion(String questionText, String correctOption, String secOption, String thirdOption, String fourthOption) {
        try {
            FileWriter fw = new FileWriter("Questions.txt", true);
            fw.write("MCQ");
            fw.write("\n" + questionText);
            fw.write("\n" + correctOption);
            fw.write("\n" + secOption);
            fw.write("\n" + thirdOption);
            fw.write("\n" + fourthOption + "\n");
            fw.close();
        } catch (IOException e) {

        }

    }

    public void writeQuestion(String questionText, String correctOption) {
        try {
            FileWriter fw = new FileWriter("Questions.txt", true);
            fw.write("TF");
            fw.write("\n" + questionText);
            fw.write("\n" + correctOption + "\n");
            fw.close();
        } catch (IOException e) {
        }
    }

}