package McqGame;

import java.awt.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowAdapter;


class DisplayLastQuiz {

    DisplayLastQuiz(Quiz quiz) {
        Frame lastQuizFrame = new Frame("Last Quiz");
        lastQuizFrame.setSize(600, 500);
        lastQuizFrame.setLayout(new GridLayout(0, 1));
        lastQuizFrame.setBackground(new Color(0xAF5555));


        Label mainlabel = new Label("Last Quiz"+"                   Obtained Marks: "+quiz.obtainedMarks+"/10", Label.CENTER);
        lastQuizFrame.add(mainlabel);
        Font f1=new Font("Arial",Font.BOLD,20);
        mainlabel.setFont(f1);

        for (int i = 0; i < 5; i++) {
                String[] options=quiz.quizQuestions[i].getOptions();
                if(quiz.quizQuestions[i].playerAnswer.pAnswer.equals(quiz.quizQuestions[i].getCorrectAnswer())){
                    lastQuizFrame.add(new Label((i+1)+"."+quiz.quizQuestions[i].questionText+"  2/2"));

                }
                else{
                    lastQuizFrame.add(new Label((i+1)+"."+quiz.quizQuestions[i].questionText+"  0/2"));

                }
            if(quiz.quizQuestions[i].typeofQuestion()=='m'){
                lastQuizFrame.add(new Label("(a) "+options[0]+"        (b) "+options[1]+"        (c) "+options[2]+"        (d) "+options[3]));
            }
            else{
                lastQuizFrame.add(new Label("(a) "+options[0]+"        (b) "+options[1]));
            }

            lastQuizFrame.add(new Label("Player Answer:   "+quiz.quizQuestions[i].playerAnswer.pAnswer));
            lastQuizFrame.add(new Label("Correct Answer:   "+quiz.quizQuestions[i].getCorrectAnswer()));
        }

        lastQuizFrame.setVisible(true);
        lastQuizFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                lastQuizFrame.dispose();
            }
        });

    }

}