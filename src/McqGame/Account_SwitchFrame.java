package McqGame;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;


public class Account_SwitchFrame {

    String who_clicked = null;

    Frame accountSelection = new Frame("Account Selection");

    Button adminLog = new Button("Admin");

    Button playerLog = new Button("Player");

    Label loginLabel = new Label("Login", Label.CENTER);

    public Account_SwitchFrame() {

        accountSelection.setSize(600, 500);
        accountSelection.setLayout(null);
        accountSelection.setBackground(new Color(0x0F5A5A));


        adminLog.setBounds(180, 280, 75, 40);
        adminLog.setBackground(Color.LIGHT_GRAY);


        playerLog.setBounds(340, 280, 75, 40);
        playerLog.setBackground(Color.LIGHT_GRAY);


        loginLabel.setBounds(200, 220, 200, 50);
        loginLabel.setBackground(new Color(0x0F5A5A));
        Font f1 = new Font("Arial", Font.BOLD, 25);
        loginLabel.setFont(f1);


        accountSelection.add(adminLog);
        accountSelection.add(playerLog);
        accountSelection.add(loginLabel);


        accountSelection.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                accountSelection.dispose();
                System.exit(0);
            }
        });

        accountSelection.setVisible(true);

        adminLog.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                who_clicked = "admin";
                accountSelection.setVisible(false);
                new loginFrame(who_clicked);
            }
        });
        playerLog.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                who_clicked = "player";
                accountSelection.setVisible(false);
                new loginFrame(who_clicked);
            }
        });

    }


}