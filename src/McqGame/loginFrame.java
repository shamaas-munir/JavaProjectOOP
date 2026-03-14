package McqGame;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Objects;
import java.util.Scanner;


public class loginFrame {
Frame login=new Frame("LogIn");
Label usernameLabel =new Label("Username :");
Label passwordLabel =new Label("Password :");
TextField userText=new TextField();
    TextField passwordText=new TextField();
Button loginButton=new Button("LOG IN");
Label loginLabel=new Label("Log In");

public loginFrame(String WhoLogged){
    login.setVisible(true);
login.setLayout(null);
login.setSize(600, 500);
    Font f1 = new Font("Arial", Font.BOLD, 15);
    Font f2 = new Font("Arial", Font.BOLD, 20);
    usernameLabel.setFont(f1);
    passwordLabel.setFont(f1);
    loginLabel.setFont(f2);
    loginLabel.setBounds(230,125,100,30);
    usernameLabel.setBounds(140, 200, 120, 30);
    passwordLabel.setBounds(140, 250, 120, 30);
passwordText.setEchoChar('*');
    userText.setBounds(260,200, 100, 30);
    passwordText.setBounds(260,250, 100, 30);
    login.setBackground(new Color(0x6C2A08));
loginButton.setFont(f1);
loginButton.setBounds(270,300,60,25);
loginButton.setBackground(Color.lightGray);



    login.addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent e) {
            login.dispose();
            System.exit(0);
        }
    });

    login.add(passwordLabel);
    login.add(usernameLabel);
login.add(userText);
login.add(passwordText);
    login.add(loginButton);
    login.add(loginLabel);

User user1=new User();
    loginButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
if(readUsersFile(WhoLogged,userText.getText(),passwordText.getText(),user1)){
    login.setVisible(false);
    if(Objects.equals(WhoLogged, "player")){
        Player player=new Player(user1);
        new playerFrame(player);
    }
    if(Objects.equals(WhoLogged, "admin")){
        Admin admin=new Admin(user1);
        new AdminFrame(admin);
    }
}
else{
userText.setText("");
    passwordText.setText("");
    new Error("Incorrect username or password!");
}
        }
    });
}


boolean readUsersFile(String whoClicked,String usernameField,String passwordField,User user){
    File file=new File("users.txt");
    String username=null,password=null,fname=null,role=null,lname=null;
    try {
        Scanner jin=new Scanner(file);
        while(jin.hasNextLine()) {
            username = jin.nextLine();
user.setUsername(username);
            password = jin.nextLine();
            fname = jin.nextLine();
user.setFirstName(fname);
            lname = jin.nextLine();
user.setLastName(lname);
            role = jin.nextLine();
            user.setRole(role);
if(username.equals(usernameField)){
    if(passwordField.equals(password)){
        if(Objects.equals(user.role, whoClicked)){
        jin.close();
        return true;
        }

    }
}
        }
    } catch (FileNotFoundException e) {
    }

    return false;
}


}