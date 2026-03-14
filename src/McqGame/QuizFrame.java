package McqGame;

import java.awt.*;
import java.awt.event.*;

public class QuizFrame {

    public QuizFrame(Player player) {

        Frame quizframe = new Frame("Quiz");
        quizframe.setSize(600, 700);
        quizframe.setLayout(new BorderLayout());
        quizframe.setBackground(new Color(240, 248, 255));


        Label heading = new Label("QUIZ", Label.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(new Color(0, 102, 204));
        heading.setBackground(new Color(224, 255, 255));
        heading.setAlignment(Label.CENTER);
        quizframe.add(heading, BorderLayout.NORTH);
CheckboxGroup []cbgGroup=new CheckboxGroup[5];
for(int i=0;i<5;i++){
    cbgGroup[i]=new CheckboxGroup();
}

        Panel questionPanel = new Panel();
        questionPanel.setLayout(new GridLayout(5, 1, 10, 10));
        questionPanel.setBackground(new Color(245, 245, 245));

        for (int i = 0; i < 5; i++) {
            Panel singleQuestionPanel = new Panel();
            singleQuestionPanel.setLayout(new BorderLayout());
            singleQuestionPanel.setBackground(Color.WHITE);

            Label questionLabel = new Label((i + 1) + ". " + player.quizzes[player.numberOfQuizzes-1].quizQuestions[i].questionText);
            questionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            questionLabel.setForeground(new Color(0, 51, 102)); // Darker blue
            singleQuestionPanel.add(questionLabel, BorderLayout.NORTH);


            Panel buttonPanel = new Panel(new FlowLayout(FlowLayout.LEFT, 10, 5));
            buttonPanel.setBackground(new Color(245, 245, 245));
            if (player.quizzes[player.numberOfQuizzes-1].quizQuestions[i].typeofQuestion() == 'm') {
                String []options=player.quizzes[player.numberOfQuizzes-1].quizQuestions[i].getOptions();
                if(i%2==0){
                    String temp;
                    temp=options[0];
                    options[0]=options[2];
                    options[2]=temp;
                    temp=options[3];
                    options[3]=options[1];
                    options[1]=temp;
                }

                buttonPanel.add(new Checkbox(options[0], cbgGroup[i], false));
                buttonPanel.add(new Checkbox(options[1],cbgGroup[i], false));
                buttonPanel.add(new Checkbox(options[2], cbgGroup[i], false));
                buttonPanel.add(new Checkbox(options[3], cbgGroup[i], false));
            } else if (player.quizzes[player.numberOfQuizzes-1].quizQuestions[i].typeofQuestion() == 't') {
                String []options=player.quizzes[player.numberOfQuizzes-1].quizQuestions[i].getOptions();
                buttonPanel.add(new Checkbox(options[0], cbgGroup[i], false));
                buttonPanel.add(new Checkbox(options[1], cbgGroup[i], false));
            }

            singleQuestionPanel.add(buttonPanel, BorderLayout.CENTER);
            questionPanel.add(singleQuestionPanel);
        }


        quizframe.add(questionPanel, BorderLayout.CENTER);


        Button okButton = new Button("OK");
        okButton.setFont(new Font("Arial", Font.BOLD, 18));
        okButton.setBackground(Color.gray);


        okButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("Quiz submitted!");
                boolean checkAllinputsDone=true;
                for (int j=0;j<5;j++){
                    if(cbgGroup[j].getSelectedCheckbox()==null){
                        checkAllinputsDone=false;
                        break;
                    }
                }
                if(checkAllinputsDone){

player.reWriteQuestions();
                for(int i=0;i<5;i++){
                   player.quizzes[player.numberOfQuizzes-1].quizQuestions[i].playerAnswer.pAnswer=cbgGroup[i].getSelectedCheckbox().getLabel();
                }
                quizframe.setVisible(false);
                new ResultFrame(player.quizzes[player.numberOfQuizzes-1].calculateObtainedMarks());
                new playerFrame(player);
                }
                else{
                    new Error("Complete All Questions!!");
                }
            }
        });

        Panel buttonPanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.add(okButton);
        quizframe.add(buttonPanel, BorderLayout.SOUTH);

        quizframe.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                quizframe.dispose();
            }
        });

        quizframe.setVisible(true);
    }
}
