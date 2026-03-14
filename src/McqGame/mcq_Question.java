package McqGame;

import java.util.Scanner;

class mcq_Question extends Questions {
    protected String option1;
    protected String option2;
    protected String option3;
    protected String correctAnswer;


    char typeofQuestion() {
        return 'm';
    }

    Scanner readQuestion(Scanner jin) {
        questionText = jin.nextLine();
        correctAnswer = jin.nextLine();
        option1 = jin.nextLine();
        option2 = jin.nextLine();
        option3 = jin.nextLine();

        return jin;
    }

    String[] getOptions() {
        String[] options = new String[4];
        options[0] = correctAnswer;
        options[1] = option2;
        options[2] = option3;
        options[3] = option1;
        String temp;
        temp = options[0];
        options[0] = options[3];
        options[3] = temp;

        return options;
    }

    String getCorrectAnswer() {
        return correctAnswer;
    }
}
