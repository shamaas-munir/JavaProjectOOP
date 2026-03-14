package McqGame;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Error {
    Frame Error=new Frame("Error");
    Label errorLabel=new Label();

    public Error(String message){
errorLabel.setText(message);

Error.setVisible(true);
Error.setBackground(Color.WHITE);
Error.setLayout(null);
errorLabel.setBackground(Color.white);
errorLabel.setBounds(10,10,200,100);

Error.setSize(300,100);
Error.add(errorLabel);

        Error.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                Error.dispose();
            }
        });

    }



}
