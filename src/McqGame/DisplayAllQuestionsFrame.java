package McqGame;

import java.awt.*;

public class DisplayAllQuestionsFrame {

    public DisplayAllQuestionsFrame(String[] Questions) {

        Frame AllQuestionsFrame = new Frame("All Questions");
        AllQuestionsFrame.setSize(600, 500);
        AllQuestionsFrame.setLayout(new BorderLayout());
        AllQuestionsFrame.setBackground(new Color(0x2C9585));

        Label mainHeading = new Label("All Questions", Label.CENTER);
        mainHeading.setFont(new Font("Arial", Font.BOLD, 22));
        AllQuestionsFrame.add(mainHeading, BorderLayout.NORTH);

        Panel dataPanel = new Panel();
        dataPanel.setLayout(new GridLayout(0, 1));
        dataPanel.setBackground(new Color(0x2C9585));

        for (String line : Questions) {
            if(line.equals("TF")||line.equals("MCQ")){
                Label lineLabel=new Label("---------------------------------------------------------------");
                dataPanel.add(lineLabel);
            }
            Label label = new Label(line, Label.LEFT);
            label.setFont(new Font("Arial", Font.PLAIN, 16));
            dataPanel.add(label);
        }

        int contentHeight = Questions.length * 30;
        dataPanel.setPreferredSize(new Dimension(580, contentHeight));

        ScrollPane scrollPane = new ScrollPane(ScrollPane.SCROLLBARS_AS_NEEDED);
        scrollPane.add(dataPanel);

        AllQuestionsFrame.add(scrollPane, BorderLayout.CENTER);

        AllQuestionsFrame.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                AllQuestionsFrame.dispose();
            }
        });


        AllQuestionsFrame.setVisible(true);
    }
}
