package McqGame;

import java.awt.*;
import java.awt.event.*;

 public class ShowStaticticsFrame {

    public ShowStaticticsFrame(Player player) {
        // Create the frame
        Frame frame = new Frame("Score Statistics");
        frame.setSize(500, 600);
        frame.setLayout(null);
        frame.setBackground(new Color(240, 248, 255));

        // Add labels for statistics
        Label label1 = new Label("Your score statistics per quiz:");
        label1.setBounds(20, 40, 460, 20);
        label1.setFont(new Font("Arial", Font.BOLD, 14));
        label1.setForeground(new Color(0, 102, 204));

        Label label2 = new Label("Number of Quizzes taken: "+player.numberOfQuizzes);
        label2.setBounds(40, 70, 460, 20);
        label2.setForeground(Color.BLACK);

        Label label3 = new Label("Highest quiz score: "+player.calculateHighScore()+"/10");
        label3.setBounds(40, 100, 460, 20);
        label3.setForeground(Color.BLACK);

        Label label4 = new Label("Lowest quiz score: "+player.calculateLowestScore()+"/10");
        label4.setBounds(40, 130, 460, 20);
        label4.setForeground(Color.BLACK);

        Label label5 = new Label("Average quiz score: "+player.calculateAvgScore()+"/10");
        label5.setBounds(40, 160, 460, 20);
        label5.setForeground(Color.BLACK);

        Label label6 = new Label("Your score statistics per question type:");
        label6.setBounds(20, 200, 460, 20);
        label6.setFont(new Font("Arial", Font.BOLD, 14));
        label6.setForeground(new Color(0, 102, 204));

        Label label7 = new Label("Number of MC questions :  "+player.calculateNumOfMCQ());
        label7.setBounds(40, 230, 460, 20);
        label7.setForeground(Color.BLACK);

        Label label8 = new Label("Number of T/F Questions :  "+player.calculateNumOfTF());
        label8.setBounds(40, 260, 460, 20);
        label8.setForeground(Color.BLACK);

        Label label9 = new Label("Average grade for MC questions: "+player.totalMCQaverage()+"/2");
        label9.setBounds(40, 290, 460, 20);
        label9.setForeground(Color.BLACK);

        Label label10 = new Label("Average grade for T/F questions: "+player.totalTFaverage()+"/2");
        label10.setBounds(40, 320, 460, 20);
        label10.setForeground(Color.BLACK);


        frame.add(label1);
        frame.add(label2);
        frame.add(label3);
        frame.add(label4);
        frame.add(label5);
        frame.add(label6);
        frame.add(label7);
        frame.add(label8);
        frame.add(label9);
        frame.add(label10);

        frame.setVisible(true);


        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                frame.dispose();
            }
        });
    }
}
