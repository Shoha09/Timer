import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.Timer;
import java.util.TimerTask;

// about the project
// IF YOU NEED TO COUNT THE TIME, YOU CAN RUN THIS TO DO THIS

public class myFrame extends JFrame implements ActionListener {

    Border blackBorder = BorderFactory.createLineBorder(Color.black,3);
    Border greenBorder = BorderFactory.createLineBorder(Color.green,3);

    JLabel nameLabel;
    JLabel timerLabel;

    static JButton startButton;
    static JButton stopButton;
    static JButton resetButton;

    int[] timerNums = {0, 0, 0, 0, 0, 0, 0, 0};

    boolean timerIsRunning;

    myFrame() {

        nameLabel = new JLabel();
        nameLabel.setText(" .      0  |   TIMER   |  x      .");
        nameLabel.setFont(new Font("broadway", Font.PLAIN, 24));
        nameLabel.setBackground(Color.black);
        nameLabel.setForeground(Color.green);
        nameLabel.setOpaque(true);
        nameLabel.setBorder(greenBorder);
        nameLabel.setSize(320, 35);
        nameLabel.setLocation(1560 / 2 - 160, 0);
        
        timerLabel = new JLabel();
        timerLabel.setText("00:00:00.00");
        timerLabel.setFont(new Font("broadway", Font.PLAIN, 49));
        timerLabel.setBackground(Color.black);
        timerLabel.setForeground(Color.green);
        timerLabel.setOpaque(true);
        timerLabel.setBorder(greenBorder);
        timerLabel.setSize(320, 80);
        timerLabel.setLocation(1560 / 2 - 160, 40);

        startButton = new JButton("START");
        startButton.setFocusable(false);
        startButton.setFont(new Font("broadway", Font.PLAIN, 30));
        startButton.setBackground(Color.green);
        startButton.setForeground(Color.black);
        startButton.setBorder(blackBorder);
        startButton.setSize(160, 60);
        startButton.setLocation(1560 / 2 - 160, 120);
        startButton.addActionListener(this);

        stopButton = new JButton("STOP");
        stopButton.setFocusable(false);
        stopButton.setFont(new Font("broadway", Font.PLAIN, 30));
        stopButton.setBackground(Color.green);
        stopButton.setForeground(Color.black);
        stopButton.setBorder(blackBorder);
        stopButton.setSize(160, 60);
        stopButton.setLocation(1560 / 2, 120);
        stopButton.addActionListener(this);

        resetButton = new JButton("RESET");
        resetButton.setFocusable(false);
        resetButton.setFont(new Font("broadway", Font.PLAIN, 30));
        resetButton.setBackground(Color.green);
        resetButton.setForeground(Color.black);
        resetButton.setBorder(blackBorder);
        resetButton.setSize(320, 50);
        resetButton.setLocation(1560 / 2 - 160, 170);
        resetButton.addActionListener(this);

        this.add(nameLabel);
        this.add(timerLabel);
        this.add(startButton);
        this.add(stopButton);
        this.add(resetButton);

        ImageIcon timerIcon = new ImageIcon("timer.png");
        this.setTitle("Timer");
        this.setIconImage(timerIcon.getImage());
        this.getContentPane().setBackground(Color.BLACK);
        this.setSize(1560, 257);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setVisible(true);

    }

    public void timer() {

        java.util.Timer timer = new Timer();
        TimerTask timerTask = new TimerTask() {

            @Override
            public void run() {

                if(!timerIsRunning) {
                    timer.cancel();
                }

                 if (timerIsRunning) {
                     if (timerNums[7] != 2 && timerNums[6] != 4) {
                         System.out.println(timerNums[0]);
                         if (timerNums[0] >= 10) {
                             timerNums[1]++;
                             timerNums[0] = 0;
                         }
                         if (timerNums[1] >= 10) {
                             timerNums[2]++;
                             timerNums[1] = 0;
                         }
                         if (timerNums[2] >= 10) {
                             timerNums[3]++;
                             timerNums[2] = 0;
                         }
                         if (timerNums[3] >= 6) {
                             timerNums[4]++;
                             timerNums[3] = 0;
                         }
                         if (timerNums[4] >= 10) {
                             timerNums[5]++;
                             timerNums[4] = 0;
                         }
                         if (timerNums[5] >= 6) {
                             timerNums[6]++;
                             timerNums[5] = 0;
                         }
                         if (timerNums[6] >= 10) {
                             timerNums[7]++;
                             timerNums[6] = 0;
                         }

                         timerLabel.setText(timerNums[7] + "" + timerNums[6] + ":" + timerNums[5] + "" + timerNums[4] + ":" + timerNums[3] + "" + timerNums[2] + "." + timerNums[1] + "" + timerNums[0]);
                         timerNums[0]++;
                     }
                 }
            }
        };
        timer.scheduleAtFixedRate(timerTask, 0, 10);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == startButton) {
            if(!timerIsRunning) {
                timer();
            }
            timerIsRunning = true;
        }
        if(e.getSource() == stopButton) {
            timerIsRunning = false;
            timer();
        }
        if(e.getSource() == resetButton) {
            Arrays.fill(timerNums, 0);
            timerLabel.setText("00:00:00.00");
            timerIsRunning = false;
            timer();
        }
    }
}