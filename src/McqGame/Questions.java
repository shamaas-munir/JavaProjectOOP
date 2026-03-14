package McqGame;

import java.util.Scanner;

abstract class Questions {
   protected String questionText;
   protected PlayerAnswer playerAnswer = new PlayerAnswer();

   abstract char typeofQuestion();

   abstract Scanner readQuestion(Scanner jin);

   abstract String[] getOptions();

   abstract String getCorrectAnswer();
}

