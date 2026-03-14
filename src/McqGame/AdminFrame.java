package McqGame;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class AdminFrame {
    Frame adminFrame = new Frame("Admin Options");
    Label titleLabel = new Label();
    public AdminFrame(Admin admin) {
        titleLabel.setAlignment(Label.CENTER);
titleLabel.setText(admin.firstName+" "+admin.lastName);
        adminFrame.setSize(600, 500);
        adminFrame.setLayout(null);
        adminFrame.setBackground(new Color(0x834715));


        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(150, 50, 300, 30);
        adminFrame.add(titleLabel);


        Button option1 = new Button("Switch Accounts");
        option1.setBounds(150, 100, 300, 30);
        option1.setFont(new Font("Arial", Font.PLAIN, 14));
        adminFrame.add(option1);
option1.setBackground(Color.gray);

        Button option2 = new Button("Update Your Name");
        option2.setBounds(150, 140, 300, 30);
        option2.setFont(new Font("Arial", Font.PLAIN, 14));
        adminFrame.add(option2);
        option2.setBackground(Color.gray);

        Button option3 = new Button("View All Users");
        option3.setBounds(150, 180, 300, 30);
        option3.setFont(new Font("Arial", Font.PLAIN, 14));
        adminFrame.add(option3);
        option3.setBackground(Color.gray);

        Button option4 = new Button("Add New User");
        option4.setBounds(150, 220, 300, 30);
        option4.setFont(new Font("Arial", Font.PLAIN, 14));
        adminFrame.add(option4);
        option4.setBackground(Color.gray);

        Button option5 = new Button("View All Questions");
        option5.setBounds(150, 260, 300, 30);
        option5.setFont(new Font("Arial", Font.PLAIN, 14));
        adminFrame.add(option5);
        option5.setBackground(Color.gray);

        Button option6 = new Button("Add new Question");
        option6.setBounds(150, 300, 300, 30);
        option6.setFont(new Font("Arial", Font.PLAIN, 14));
        adminFrame.add(option6);
        option6.setBackground(Color.gray);



        Button option7 = new Button("Exit Program");
        option7.setBounds(150, 340, 300, 30);
        option7.setFont(new Font("Arial", Font.PLAIN, 14));
        adminFrame.add(option7);
        option7.setBackground(Color.gray);


        option1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                adminFrame.setVisible(false);
                admin.switch_Acc();
            }
        });

        option2.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                adminFrame.setVisible(false);
                new ChangeNameFrame(admin);
            }
        });

        option3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                new ViewAllUser(admin.countUsers(),admin.ReadAllUsers());
            }
        });

        option4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Add_UserFrame(admin);
            }
        });

        option5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new DisplayAllQuestionsFrame(admin.readAllQuestions());
            }
        });

        option6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("Add New Question clicked.");
                new AddQuestion(admin);
            }
        });


        option7.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                adminFrame.dispose();
                System.exit(0);
            }
        });


        adminFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                adminFrame.dispose();
                System.exit(0);
            }
        });

        adminFrame.setVisible(true);
    }
}

