package McqGame;

import java.awt.*;
import java.awt.event.*;

public class ViewAllUser {
    Frame ViewUser = new Frame("All Users");

    public ViewAllUser(int usersCount,User[] users) {

        ViewUser.setSize(600, 500);
        ViewUser.setLayout(new GridLayout(0, 4, 5, 5));
        ViewUser.setBackground(new Color(48, 96, 56));
        Font f1 = new Font("Arial", Font.BOLD, 15);
        Font f2 = new Font("Arial", Font.BOLD, 13);

        for (int i = 1; i <= 4; i++) {
            switch (i){
                case 1:
                    Label heading = new Label("Username");
                    heading.setFont(f1);
                    ViewUser.add(heading);
                    break;
                case 2:
                    Label heading1 = new Label("First Name");
                    heading1.setFont(f1);
                    ViewUser.add(heading1);
                    break;
                case 3:
                    Label heading2 = new Label("Last Name");
                    heading2.setFont(f1);
                    ViewUser.add(heading2);
                    break;
                case 4:
                    Label heading3 = new Label("Role");
                    heading3.setFont(f1);
                    ViewUser.add(heading3);
                    break;
            }

        }



        Label[][] verticalLabels = new Label[usersCount][4];


        for (int i = 0; i < usersCount; i++) {
                verticalLabels[i][0] = new Label(users[i].username);
            verticalLabels[i][0].setFont(f2);

                verticalLabels[i][1] = new Label(users[i].firstName);
            verticalLabels[i][1].setFont(f2);

            verticalLabels[i][2] = new Label(users[i].lastName);
            verticalLabels[i][2].setFont(f2);


            verticalLabels[i][3] = new Label(users[i].role);
            verticalLabels[i][3].setFont(f2);




        }
        for (int i = 0; i < usersCount; i++) {
            for (int j=0;j<4;j++) {
                ViewUser.add(verticalLabels[i][j]);
            }

        }


        ViewUser.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                ViewUser.dispose();

            }
        });


        ViewUser.setVisible(true);
    }


}
