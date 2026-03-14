package McqGame;

import java.util.Objects;
import java.util.Scanner;

public class TF_Questions extends Questions {
    String correctAnswer;
    String WrongAnswer;


    char typeofQuestion() {
        return 't';
    }


    Scanner readQuestion(Scanner jin) {


        questionText = jin.nextLine();
        correctAnswer = jin.nextLine();

        if (Objects.equals(correctAnswer, "true")) {
            WrongAnswer = "false";
        }
        if (Objects.equals(correctAnswer, "false")) {
            WrongAnswer = "true";
        }


        return jin;
    }


    String[] getOptions() {
        String[] options = new String[2];
        options[0] = correctAnswer;
        options[1] = WrongAnswer;
        String temp;
        temp = options[0];
        options[0] = options[1];
        options[1] = temp;
        return options;
    }

    String getCorrectAnswer() {
        return correctAnswer;
    }

}
