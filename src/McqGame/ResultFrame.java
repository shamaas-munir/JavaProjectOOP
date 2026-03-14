package McqGame;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ResultFrame {
    Frame result=new Frame("Result");
    public ResultFrame(int obtainedMarks){
        Label ResultLabel=new Label("You Obtained "+obtainedMarks+" Out Of 10",Label.CENTER);
        Font f=new Font(null,Font.BOLD,20);
        ResultLabel.setFont(f);
        result.setSize(300,250);

        result.setLayout(new BorderLayout());
        result.add(ResultLabel,BorderLayout.CENTER);
        result.setBackground(new Color(0x43438E));

        result.setVisible(true);

        result.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                result.dispose();
            }
        });


    }
}
