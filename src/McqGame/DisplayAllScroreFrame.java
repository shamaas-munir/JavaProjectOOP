package McqGame;

import java.awt.*;
import java.awt.event.*;

public class DisplayAllScroreFrame {
    protected DisplayAllScroreFrame(Player player) {
        Frame displayScoresFrame = new Frame("ALL SCORES");
        displayScoresFrame.setLayout(new GridLayout(0, 1,0,2));
        displayScoresFrame.setSize(600, 500);


        Label label1 = new Label("All Scores");
        label1.setAlignment(Label.CENTER);
        displayScoresFrame.add(label1);

        Label label2 = new Label("Total Quiz Attempts : "+player.numberOfQuizzes);


        displayScoresFrame.add(label2);

        for(int i=0;i<player.numberOfQuizzes;i++){
            Label label3 = new Label("Quiz "+(i+1)+" obtained marks :"+player.quizzes[i].obtainedMarks+"/10");


            displayScoresFrame.add(label3);

            Label label4 = new Label("Number of correct Answers : "+player.quizzes[i].calcCorrectAnswers()+"                  "+"Number of Wrong Answers :"+player.quizzes[i].calcWrongAnswers());

            displayScoresFrame.add(label4);
        }

        displayScoresFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                displayScoresFrame.dispose();
            }
        });

        displayScoresFrame.setVisible(true);
    }
}