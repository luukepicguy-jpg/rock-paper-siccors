import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Window implements ActionListener{
    //create all the swing stuff
    JFrame frame = new JFrame("Rock Paper Sisccors");
    JLabel message = new JLabel("Rock Paper Sisccors");
    JButton rock = new JButton("rock");
    JButton paper = new JButton("paper");
    JButton sisccors = new JButton("sisccors");
    Window(){
        //set properties of frame
        frame.setLayout(null); //make sure its set to null on the first line for a lot of customization

        frame.setSize(800, 500); //set the size
        frame.setResizable(false); //this way you can not break by resizing
        frame.setLocationRelativeTo(null); //center the window

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //make it exit on close
        //set properties of other objects
        message.setBounds(325, 50, 400, 200);

        rock.setBounds(50, 350, 180, 80);
        paper.setBounds(300, 350, 180, 80);
        sisccors.setBounds(550, 350, 180, 80);
        //connect the buttons to actionlistener
        rock.addActionListener(this);
        paper.addActionListener(this);
        sisccors.addActionListener(this);

        //add everything to frame so it is visible
        frame.add(message);
        frame.add(rock);
        frame.add(paper);
        frame.add(sisccors);

        frame.setVisible(true); //make frame visible
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        //check what the bot chose then decide if the player wins or not
        
        //rock
        if(e.getSource() == rock){
            if(Bot.Choice == 1){
                message.setText("Tie: Bot chose rock");
            }
            else if(Bot.Choice == 2){
                message.setText("Bot won: Bot chose paper");
            }
            else if(Bot.Choice == 3){
                message.setText("You won: Bot chose sisccors");
            }
        }
        //paper
        if(e.getSource() == paper){
            if(Bot.Choice == 1){
                message.setText("You won: Bot chose rock");
            }
            else if(Bot.Choice == 2){
                message.setText("Tie: Bot chose paper");
            }
            else if(Bot.Choice == 3){
                message.setText("Bot won: Bot chose sisccors");
            }
        }
        //sisccors
        if(e.getSource() == sisccors){
            if(Bot.Choice == 1){
                message.setText("Bot won: Bot chose rock");
            }
            else if(Bot.Choice == 2){
                message.setText("You won: Bot chose paper");
            }
            else if(Bot.Choice == 3){
                message.setText("Tie: Bot chose sisccors");
            }
            
        }
    }
}