

PROJECT REPORT ON JAVA QUIZ                        APPLICATION   

1. ABSTRACT 
The Java Quiz Application is a desktop-based software developed using the Java programming language and Swing library for graphical user interface (GUI) development. The main objective of this application is to provide an interactive platform where users can answer multiple-choice questions and receive a score based on their responses.
This application contains ten questions related to Java programming concepts. Each question provides four options, from which the user can select one answer. The application evaluates the selected answers and calculates the total score. The result is displayed to the user after submitting the quiz.
The project demonstrates the practical implementation of Java GUI components such as JFrame, JPanel, JLabel, JRadioButton, ButtonGroup, JButton, and JOptionPane. It also illustrates event handling through ActionListener and the use of layouts to organize interface components.
This project is useful for understanding Java Swing, event-driven programming, and user interface design.

2. INTRODUCTION
With the advancement of computer technology, educational systems have increasingly adopted digital tools for teaching and assessment. Quiz applications are widely used in schools, colleges, and online learning platforms to test knowledge and provide quick feedback to learners.
   

The Java Quiz Application is designed to simulate a basic quiz system that allows users to answer questions and instantly view their results. The application is developed using Java Swing, which provides rich GUI components for building desktop applications.
Java is an object-oriented programming language that is widely used for developing cross-platform applications. Swing is a part of Java's standard library that allows developers to create graphical user interfaces easily.
The project provides a simple yet effective implementation of a quiz system where users interact with the interface to select answers and submit their responses.

3. OBJECTIVES OF THE PROJECT
The main objectives of this project are:
To design and develop a quiz application using Java.
To implement a graphical user interface using Swing components.
To understand event-driven programming concepts.
To allow users to answer multiple-choice questions.
To automatically calculate the score.
To display quiz results to the user.

4. PROBLEM STATEMENT
Traditional quiz systems require manual evaluation of answers, which can be time-consuming and prone to human error. There is a need for a system that can automatically conduct quizzes and evaluate responses quickly.

   

The Java Quiz Application addresses this problem by providing an automated system where users can attempt questions and immediately receive their scores.

5. SCOPE OF THE PROJECT
The scope of the project includes:
Providing a graphical interface for quiz interaction
Displaying multiple-choice questions
Allowing users to select answers
Evaluating responses
Displaying results instantly
The project is limited to a simple desktop-based quiz system without database integration or online connectivity.

6. TECHNOLOGIES USED
6.1 Java
Java is a high-level, object-oriented programming language developed by Sun Microsystems. It is widely used for developing desktop, web, and mobile applications.
Features of Java:
Platform independent
Object-oriented
Secure
Robust
 
Multithreaded
6.2 Java Swing
Swing is a GUI toolkit for Java used to create window-based applications.
Advantages of Swing:
Rich set of components
Platform independent
Customizable UI components
Easy event handling
6.3 AWT (Abstract Window Toolkit)
AWT provides basic GUI components and event handling mechanisms used by Swing.

7. SYSTEM REQUIREMENTS
7.1 Hardware Requirements
Processor: Intel i3 or above
RAM: 4GB or higher
Hard Disk: 100MB free space
7.2 Software Requirements
Operating System: Windows, Linux, or macOS
Java Development Kit (JDK): Version 8 or above
IDE: Eclipse, NetBeans, IntelliJ IDEA, or VS Code


8. SYSTEM DESIGN
8.1 Input
User selects answers using radio buttons.
8.2 Processing
The program checks the selected answers.
Each correct answer increases the score by one.
8.3 Output
The final score is displayed in a dialog box.

9. MODULE DESCRIPTION
9.1 Quiz Interface Module
This module creates the graphical user interface using JFrame and JPanel. It displays the quiz title, questions, and options.
9.2 Question Management Module
This module stores the questions and their options in arrays and displays them on the interface.

 
9.3 Answer Selection Module
This module allows users to select answers using JRadioButton components grouped using ButtonGroup.
9.4 Score Calculation Module
This module evaluates the selected answers and calculates the total score.
9.5 Result Display Module
This module displays the final score using a JOptionPane dialog box.

10. ALGORITHM
Step 1: Start the program
 Step 2: Create a JFrame window
 Step 3: Display the quiz title
 Step 4: Load the questions and options
 Step 5: Display options using radio buttons
 Step 6: Group options using ButtonGroup
 Step 7: Wait for the user to click the Submit button
 Step 8: Check selected answers
 Step 9: Calculate the total score
 Step 10: Display the score in a message dialog
 Step 11: End the program




12. CODE DESCRIPTION
The program begins with importing the required libraries such as Swing, AWT, and event handling packages.
The main class extends JFrame to create the application window and implements ActionListener to handle button events.
Arrays are used to store questions and options. Radio buttons are used to display answer choices. Each set of options is grouped using ButtonGroup to ensure only one option can be selected.
When the user clicks the Submit button, the ActionListener method checks which options are selected and increments the score for correct answers. The final score is displayed using JOptionPane.

13. CODE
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












 
14. OUTPUTS


 


 
15. ADVANTAGES
Easy to use graphical interface
Automatic result calculation
Interactive user experience
Platform independent application
Simple and lightweight system

16. LIMITATIONS
Fixed number of questions
No database integration
No user authentication
No timer for quiz completion
Results are not stored permanently

17. FUTURE ENHANCEMENTS
The project can be improved by adding the following features:
Database integration for storing questions
Login system for users
Timer for quiz completion
Random question generation
Score history and performance analysis
Online quiz functionality

 
18. APPLICATIONS
Educational institutions
Online learning platforms
Self-assessment tools
Competitive exam preparation

19. CONCLUSION
The Java Quiz Application successfully demonstrates the implementation of a graphical quiz system using Java Swing. The project provides a simple and effective way to conduct quizzes and evaluate user responses automatically.
Through this project, concepts such as GUI design, event handling, and object-oriented programming in Java are clearly demonstrated. The application can be further expanded with advanced features such as database connectivity and online access.
 

