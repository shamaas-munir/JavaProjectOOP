package McqGame;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ChangeNameFrame {

    Frame changeName = new Frame("Update Name");
    Label[] inputs = new Label[3];
    TextField[] textFields = new TextField[2];
    Button changeNameButton = new Button("Change Name");

    public ChangeNameFrame(Player player) {

        for (int i = 0; i < 3; i++) {
            inputs[i] = new Label();

        }
        textFields[0] = new TextField();
        textFields[1] = new TextField();

        changeName.setSize(600, 500);
        changeName.setBackground(new Color(0x306038));
        changeName.setLayout(null);


        inputs[0].setText(player.firstName + " " + player.lastName);
        inputs[0].setFont(new Font("Arial", Font.BOLD, 24));
        inputs[0].setBounds(200, 50, 200, 40);

        inputs[1].setText("New Firstname:");
        inputs[1].setFont(new Font("Arial", Font.BOLD, 20));
        inputs[1].setBounds(150, 150, 150, 30);

        inputs[2].setText("New Lastname:");
        inputs[2].setFont(new Font("Arial", Font.BOLD, 20));
        inputs[2].setBounds(150, 200, 150, 30);


        textFields[0].setBounds(320, 150, 150, 30);
        textFields[1].setBounds(320, 200, 150, 30);


        changeNameButton.setFont(new Font("Arial", Font.BOLD, 20));
        changeNameButton.setBounds(230, 300, 150, 40);
        changeNameButton.setBackground(Color.gray);

        changeName.add(changeNameButton);
        changeName.add(inputs[0]);
        for (int i = 1; i < 3; i++) {
            changeName.add(inputs[i]);
            changeName.add(textFields[i - 1]);
        }


        changeName.setVisible(true);

        changeName.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                changeName.dispose();
                System.exit(0);
            }
        });

        changeNameButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                player.change_Username(textFields[0].getText(), textFields[1].getText(), player.username);
                changeName.setVisible(false);
                new playerFrame(player);
            }
        });

    }

    public ChangeNameFrame(Admin admin) {

        for (int i = 0; i < 3; i++) {
            inputs[i] = new Label();

        }
        textFields[0] = new TextField();
        textFields[1] = new TextField();

        changeName.setSize(600, 500);
        changeName.setBackground(new Color(0x1D4261));
        changeName.setLayout(null);


        inputs[0].setText(admin.firstName + " " + admin.lastName);
        inputs[0].setFont(new Font("Arial", Font.BOLD, 24));
        inputs[0].setBounds(200, 50, 200, 40);

        inputs[1].setText("New Firstname:");
        inputs[1].setFont(new Font("Arial", Font.BOLD, 20));
        inputs[1].setBounds(150, 150, 150, 30);

        textFields[0].setBounds(320, 150, 150, 30);


        inputs[2].setText("New Lastname:");
        inputs[2].setFont(new Font("Arial", Font.BOLD, 20));
        inputs[2].setBounds(150, 200, 150, 30);

        textFields[1].setBounds(320, 200, 150, 30);


        changeNameButton.setFont(new Font("Arial", Font.BOLD, 20));
        changeNameButton.setBounds(230, 300, 150, 40);


        changeName.add(inputs[0]);
        for (int i = 1; i < 3; i++) {
            changeName.add(inputs[i]);
            changeName.add(textFields[i - 1]);
        }
        changeName.add(changeNameButton);

        changeName.setVisible(true);
        changeName.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                changeName.dispose();
                System.exit(0);
            }
        });

        changeNameButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                admin.change_Username(textFields[0].getText(), textFields[1].getText(), admin.username);
                changeName.setVisible(false);
                new AdminFrame(admin);
            }
        });

    }


}
