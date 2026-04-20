import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApp extends JFrame implements ActionListener {

    JRadioButton opt[][] = new JRadioButton[10][4];
    ButtonGroup bg[] = new ButtonGroup[10];
    JButton submit;

    int score = 0;

    QuizApp() {

        setTitle("Java Quiz Application");
        setSize(600,600);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(220,240,255));

        JLabel title = new JLabel("JAVA QUIZ");
        title.setFont(new Font("Arial",Font.BOLD,28));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(title);

        panel.add(Box.createRigidArea(new Dimension(0,20)));

        String questions[] = {
            "1. Java is a ?",
            "2. Swing is used for ?",
            "3. Java was developed by ?",
            "4. Which keyword is used to inherit class ?",
            "5. Which company owns Java ?",
            "6. Which method starts program execution ?",
            "7. Which package contains Swing classes ?",
            "8. Which operator compares values ?",
            "9. Java supports ?",
            "10. Which is not Java feature ?"
        };

        String options[][] = {
            {"Programming Language","Browser","Database","Game"},
            {"GUI","Networking","Database","Security"},
            {"James Gosling","Dennis Ritchie","Bjarne Stroustrup","Guido"},
            {"extends","implements","inherit","this"},
            {"Oracle","Microsoft","Google","IBM"},
            {"main()","start()","run()","init()"},
            {"javax.swing","java.io","java.sql","java.util"},
            {"==","=","!=","<"},
            {"OOP","Procedural","Assembly","None"},
            {"Pointers","Secure","Portable","Robust"}
        };

        for(int i=0;i<10;i++){

            JLabel qLabel = new JLabel(questions[i]);
            qLabel.setFont(new Font("Arial",Font.BOLD,14));
            panel.add(qLabel);

            bg[i] = new ButtonGroup();

            for(int j=0;j<4;j++){
                opt[i][j] = new JRadioButton(options[i][j]);
                opt[i][j].setBackground(new Color(220,240,255));
                bg[i].add(opt[i][j]);
                panel.add(opt[i][j]);
            }

            panel.add(Box.createRigidArea(new Dimension(0,15)));
        }

        submit = new JButton("Submit Quiz");
        submit.setAlignmentX(Component.CENTER_ALIGNMENT);
        submit.setBackground(Color.BLUE);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);

        panel.add(submit);

        JScrollPane scroll = new JScrollPane(panel);
        add(scroll);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        score = 0;

        if(opt[0][0].isSelected()) score++;
        if(opt[1][0].isSelected()) score++;
        if(opt[2][0].isSelected()) score++;
        if(opt[3][0].isSelected()) score++;
        if(opt[4][0].isSelected()) score++;
        if(opt[5][0].isSelected()) score++;
        if(opt[6][0].isSelected()) score++;
        if(opt[7][0].isSelected()) score++;
        if(opt[8][0].isSelected()) score++;
        if(opt[9][0].isSelected()) score++;

        JOptionPane.showMessageDialog(this,"Your Score: "+score+"/10");
    }

    public static void main(String[] args){
        new QuizApp();
    }
}