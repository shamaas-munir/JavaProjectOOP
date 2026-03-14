package McqGame;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class playerFrame {
    Frame playerFrame = new Frame("Player Options");
    Label titleLabel = new Label("PLAYER", Label.CENTER);

    public playerFrame(Player player) {
titleLabel.setText(player.firstName+"  "+player.lastName);
        playerFrame.setSize(600, 500);
        playerFrame.setLayout(null);
        playerFrame.setBackground(new Color(0x1D4261));


        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(150, 50, 300, 30);
        playerFrame.add(titleLabel);


        Button option1 = new Button("Switch Accounts");
        option1.setBounds(150, 100, 300, 40);
        option1.setFont(new Font("Arial", Font.PLAIN, 14));
        playerFrame.add(option1);
        option1.setForeground(Color.black);

        option1.setBackground(Color.darkGray);
        Button option2 = new Button("Update Name");
        option2.setBounds(150, 150, 300, 40);
        option2.setFont(new Font("Arial", Font.PLAIN, 14));
        option2.setForeground(Color.black);
        option2.setBackground(Color.darkGray);
        playerFrame.add(option2);

        Button option3 = new Button(" New Quiz");
        option3.setBounds(150, 200, 300, 40);
        option3.setFont(new Font("Arial", Font.PLAIN, 14));
        playerFrame.add(option3);
        option3.setForeground(Color.black);


        option3.setBackground(Color.darkGray);
        Button option4 = new Button("Score Statistics");
        option4.setBounds(150, 250, 300, 40);
        option4.setFont(new Font("Arial", Font.PLAIN, 14));
        playerFrame.add(option4);

        option4.setForeground(Color.black);

        option4.setBackground(Color.darkGray);
        Button option5 = new Button("Scores");
        option5.setBounds(150, 300, 300, 40);
        option5.setFont(new Font("Arial", Font.PLAIN, 14));
        playerFrame.add(option5);
        option5.setForeground(Color.black);


        option5.setBackground(Color.darkGray);
        Button option6 = new Button("Display details of last Quiz");
        option6.setBounds(150, 350, 300, 40);
        option6.setFont(new Font("Arial", Font.PLAIN, 14));
        playerFrame.add(option6);
        option6.setBackground(Color.darkGray);
        option6.setForeground(Color.black);

        Button option7 = new Button("Exit ");
        option7.setBounds(150, 400, 300, 40);
        option7.setFont(new Font("Arial", Font.PLAIN, 14));
        playerFrame.add(option7);
        option7.setBackground(Color.darkGray);
        option7.setForeground(Color.black);

        option1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                playerFrame.setVisible(false);
                player.switch_Acc();
            }
        });

        option2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                playerFrame.setVisible(false);
               new ChangeNameFrame(player);
            }
        });

        option3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               if( player.CountQuestions()>=5){
                       player.quizzes=player.addQuiz();
player.quizzes[player.numberOfQuizzes-1].quizRead();
playerFrame.setVisible(false);
new QuizFrame(player);
               }
               else{
                   new Error("Not enough Questions Available!");
               }
            }
        });

        option4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if(player.numberOfQuizzes>0){


                new ShowStaticticsFrame(player);}
                else{
                    new Error("No Quiz Record!");
                }
            }
        });

        option5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("DISPLAY ALL YOUR SCORES clicked.");

                if(player.numberOfQuizzes>0){

                    new DisplayAllScroreFrame(player);
                }
                else{
                    new Error("No Quiz Record!");
                }
            }
        });

        option6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("DISPLAY DETAILS OF YOUR LAST QUIZZ clicked.");
                if(player.numberOfQuizzes>0){

                   new DisplayLastQuiz(player.quizzes[player.numberOfQuizzes-1]);
                }
                else{
                    new Error("No Quiz Record!");
                }
            }
        });

        option7.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                playerFrame.dispose();
                System.exit(0);

            }
        });

        playerFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                playerFrame.dispose();
                System.exit(0);
            }
        });

        playerFrame.setVisible(true);
    }
}