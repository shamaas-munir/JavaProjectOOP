package McqGame;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Objects;

public class Add_UserFrame {

    Frame addUser = new Frame("Add User");
    Label[] inputs = new Label[4];
    TextField[] textFields = new TextField[3];
    Button AddUserButton = new Button("Add User");

    public Add_UserFrame(Admin admin) {

        for (int i = 0; i < 4; i++) {
            inputs[i] = new Label();

        }
        textFields[0]=new TextField();
        textFields[1]=new TextField();
        textFields[2]=new TextField();

        addUser.setSize(600, 500);
        addUser.setBackground(new Color(0x306038));
        addUser.setLayout(null);


        inputs[0].setText(admin.firstName+" "+admin.lastName);
        inputs[0].setFont(new Font("Arial", Font.BOLD, 24));
        inputs[0].setBounds(200, 50, 200, 40);

        inputs[1].setText("UserName:");
        inputs[1].setFont(new Font("Arial", Font.BOLD, 20));
        inputs[1].setBounds(150, 150, 150, 30);

        textFields[0].setBounds(320, 150, 150, 30);


        inputs[2].setText("Password:");
        inputs[2].setFont(new Font("Arial", Font.BOLD, 20));
        inputs[2].setBounds(150, 200, 150, 30);

        inputs[3].setText("Role:");
        inputs[3].setFont(new Font("Arial", Font.BOLD, 20));
        inputs[3].setBounds(150, 250, 150, 30);

        textFields[1].setBounds(320, 200, 150, 30);
        textFields[2].setBounds(320, 250, 150, 30);

        AddUserButton.setFont(new Font("Arial", Font.BOLD, 20));
        AddUserButton.setBounds(230, 300, 150, 40);
        AddUserButton.setBackground(Color.gray);

        addUser.add(inputs[0]);
        for (int i = 1; i < 4; i++) {
            addUser.add(inputs[i]);
            addUser.add(textFields[i - 1]);
        }
        addUser.add(AddUserButton);

        addUser.setVisible(true);
        addUser.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                addUser.dispose();
            }
        });

        AddUserButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Objects.equals(textFields[2].getText(), "player") || Objects.equals(textFields[2].getText(), "admin")) {


                    if (admin.equals_to(textFields[0].getText(), textFields[2].getText())) {


                        admin.addNewUser(textFields[0].getText(), textFields[1].getText(), textFields[2].getText());
                        addUser.dispose();
                    } else {
                        new Error("User already Existed!");
                    }

                }
                else{
                    new Error("Invalid Role!");
                }
            }

        });

    }




}

