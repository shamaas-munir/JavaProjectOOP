package McqGame;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Objects;
import java.util.Scanner;

public class Quiz {
  protected Questions []quizQuestions=new Questions[5];
  protected int totalMarks=10;
  protected int obtainedMarks=0;



protected void quizRead(){
    File file=new File("Questions.txt");
    try {
        Scanner jin=new Scanner(file);
        for(int i=0;i<5;i++) {
            String type = jin.nextLine();
            if (Objects.equals(type, "MCQ")) {
                mcq_Question mcq = new mcq_Question();
                jin = mcq.readQuestion(jin);
                quizQuestions[i] = mcq;


            }
            if (Objects.equals(type, "TF")) {
                TF_Questions tf = new TF_Questions();
                jin = tf.readQuestion(jin);
                quizQuestions[i] = tf;
            }
        }


    } catch (FileNotFoundException e) {
    }

}

protected int calculateObtainedMarks(){
for(int i=0;i<5;i++){
    if(Objects.equals(quizQuestions[i].playerAnswer.pAnswer, quizQuestions[i].getCorrectAnswer())){
        obtainedMarks+=2;
    }
}
return obtainedMarks;
}

protected int calcCorrectAnswers(){
    int correct=0;
    for(int i=0;i<5;i++){
        if(Objects.equals(quizQuestions[i].playerAnswer.pAnswer, quizQuestions[i].getCorrectAnswer())){
           correct++;
        }
    }

    return correct;
}
    protected int calcWrongAnswers(){
        int wrong=0;
        for(int i=0;i<5;i++){
            if(!(Objects.equals(quizQuestions[i].playerAnswer.pAnswer, quizQuestions[i].getCorrectAnswer()))){
                wrong++;
            }
        }

        return wrong;
    }


}
