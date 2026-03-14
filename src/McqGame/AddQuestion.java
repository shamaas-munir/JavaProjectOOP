package McqGame;

import java.awt.*;
import java.awt.event.*;

class AddQuestion {

    protected AddQuestion(Admin admin) {
        // Create the main frame
        Frame addQframe = new Frame("ADD QUESTION");
        addQframe.setLayout(null);
        addQframe.setSize(600, 500);

        // Create the label, text field, and OK button in a single row
        Label typeLabel = new Label("Question type:");
        TextField typeField = new TextField();

        // Set bounds for the label, text field
        typeLabel.setBounds(50, 50, 100, 30);
        typeField.setBounds(160, 50, 200, 30);


        // Add them to the frame
        addQframe.add(typeLabel);
        addQframe.add(typeField);

        Panel gridPanel = new Panel(new GridLayout(5, 2, 10, 10));
        gridPanel.setBounds(50, 100, 500, 200);

        Label questionLabel = new Label("Question:");
        TextField questionField = new TextField();
        gridPanel.add(questionLabel);
        gridPanel.add(questionField);

        Label correctLabel = new Label("Correct option (only fill this in case of TF):");
        TextField correctField = new TextField();
        gridPanel.add(correctLabel);
        gridPanel.add(correctField);

        Label option2Label = new Label("Label 3:");
        TextField option2Field = new TextField();
        gridPanel.add(option2Label);
        gridPanel.add(option2Field);

        Label option3Label = new Label("Label 4:");
        TextField option3Field = new TextField();
        gridPanel.add(option3Label);
        gridPanel.add(option3Field);

        Label option4Label = new Label("Label 5:");
        TextField option4Field = new TextField();
        gridPanel.add(option4Label);
        gridPanel.add(option4Field);

        // Add the grid panel to the frame
        addQframe.add(gridPanel);

        // Add an "Add" button below the grid panel
        Button addButton = new Button("Add");
        addButton.setBounds(250, 320, 80, 30);
        addQframe.add(addButton);

        // Add window listener to close the frame
        addQframe.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                addQframe.dispose();
            }
        });
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (typeField.getText().equals("MCQ")) {
                    admin.writeQuestion(questionField.getText(), correctField.getText(), option2Field.getText(), option3Field.getText(), option4Field.getText());
                    addQframe.dispose();
                } else if (typeField.getText().equals("TF")) {
                    if (correctField.getText().equals("true") || correctField.getText().equals("false")) {
                        admin.writeQuestion(questionField.getText(), correctField.getText());
                        addQframe.dispose();

                    } else {
                        new Error("Correct Option must be true or false");
                    }
                } else {
                    new Error("Invalid Question Type!");
                }


            }
        });
        // Make the frame visible
        addQframe.setVisible(true);
    }


}
