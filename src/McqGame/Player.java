package McqGame;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;
import java.util.Scanner;

public class Player extends User {

    protected Quiz[] quizzes;
    protected int numberOfQuizzes = 0;

    public Player(User user) {
        this.username = user.username;
        this.firstName = user.firstName;
        this.lastName = user.lastName;
        this.role = user.role;

    }

    protected int CountQuestions() {
        int count = 0;
        File file = new File("Questions.txt");
        try {
            Scanner jin = new Scanner(file);
            while (jin.hasNextLine()) {
                String a = jin.nextLine();
                if (Objects.equals(a, "TF") || Objects.equals(a, "MCQ")) {
                    count++;
                }
            }
            jin.close();
        } catch (FileNotFoundException e) {

        }
        return count;
    }


    protected Quiz[] addQuiz() {
        numberOfQuizzes++;
        Quiz[] quiz = new Quiz[numberOfQuizzes];
        if (numberOfQuizzes > 1) {
            for (int i = 0; i < numberOfQuizzes - 1; i++) {
                quiz[i] = quizzes[i];
            }
        }
        quiz[numberOfQuizzes - 1] = new Quiz();
        return quiz;
    }


    protected int calculateHighScore() {
        int max = 0;
        if (numberOfQuizzes > 0) {


            for (int i = 0; i < numberOfQuizzes; i++) {
                if (max < quizzes[i].obtainedMarks) {


                    max = quizzes[i].obtainedMarks;
                }
            }
        }

        return max;
    }

    protected int calculateLowestScore() {
        int min = quizzes[0].obtainedMarks;
        if (numberOfQuizzes > 0) {


            for (int i = 0; i < numberOfQuizzes; i++) {
                if (min > quizzes[i].obtainedMarks) {


                    min = quizzes[i].obtainedMarks;
                }
            }
        }

        return min;
    }

    protected float calculateAvgScore() {
        float avgScore = 0;
        if (numberOfQuizzes > 0) {


            for (int i = 0; i < numberOfQuizzes; i++) {
                avgScore += quizzes[i].obtainedMarks;
            }
        }
        avgScore /= (numberOfQuizzes * 1.0);


        return avgScore;
    }

    protected int calculateNumOfTF() {
        int count = 0;
        for (int i = 0; i < numberOfQuizzes; i++) {
            for (int j = 0; j < 5; j++) {
                if (quizzes[i].quizQuestions[j].typeofQuestion() == 't') {
                    count++;
                }
            }
        }
        return count;
    }

    protected int calculateNumOfMCQ() {
        int count = 0;
        for (int i = 0; i < numberOfQuizzes; i++) {
            for (int j = 0; j < 5; j++) {
                if (quizzes[i].quizQuestions[j].typeofQuestion() == 'm') {
                    count++;
                }
            }
        }
        return count;
    }

    protected float totalTFaverage() {
        int totalTFobtained = 0;
        for (int i = 0; i < numberOfQuizzes; i++) {
            for (int j = 0; j < 5; j++) {
                if (quizzes[i].quizQuestions[j].typeofQuestion() == 't') {
                    if (Objects.equals(quizzes[i].quizQuestions[j].getCorrectAnswer(), quizzes[i].quizQuestions[j].playerAnswer.pAnswer)) {
                        totalTFobtained += 2;
                    }
                }
            }
        }
        if (totalTFobtained > 0) {
            totalTFobtained /= calculateNumOfTF();
            totalTFobtained /= 2;
        }

        return totalTFobtained;
    }

    protected float totalMCQaverage() {
        int totalMCQobtained = 0;
        for (int i = 0; i < numberOfQuizzes; i++) {
            for (int j = 0; j < 5; j++) {
                if (quizzes[i].quizQuestions[j].typeofQuestion() == 'm') {
                    if (Objects.equals(quizzes[i].quizQuestions[j].getCorrectAnswer(), quizzes[i].quizQuestions[j].playerAnswer.pAnswer)) {
                        totalMCQobtained += 2;
                    }
                }
            }
        }
        if (totalMCQobtained > 0) {
            totalMCQobtained /= calculateNumOfTF();
            totalMCQobtained /= 2;
        }

        return totalMCQobtained;
    }

    protected void reWriteQuestions() {
        String[] fileData;
        int rows = 0;
        File file = new File("Questions.txt");
        try {

            Scanner jin = new Scanner(file);
            while (jin.hasNextLine()) {
                String a = jin.nextLine();
                rows++;

            }
            jin.close();
            fileData = new String[rows];
            jin = new Scanner(file);
            for (int i = 0; i < rows; i++) {
                fileData[i] = jin.nextLine();
            }
            jin.close();
            FileWriter fw = new FileWriter("Questions.txt");
            for (int i = rows - 1; i >= 0; i--) {
                if (Objects.equals(fileData[i], "MCQ")) {
                    fw.write(fileData[i] + "\n");
                    fw.write(fileData[i + 1] + "\n");
                    fw.write(fileData[i + 2] + "\n");
                    fw.write(fileData[i + 3] + "\n");
                    fw.write(fileData[i + 4] + "\n");
                    fw.write(fileData[i + 5] + "\n");

                }
                if (Objects.equals(fileData[i], "TF")) {
                    fw.write(fileData[i] + "\n");
                    fw.write(fileData[i + 1] + "\n");
                    fw.write(fileData[i + 2] + "\n");
                }
            }


            fw.close();


        } catch (FileNotFoundException e) {
        } catch (IOException e) {
        }
    }


}
