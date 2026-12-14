/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labstopwatch;

import javax.swing.*;
import java.awt.*;

public class LabStopWatch extends JFrame {
    private int elapsedSeconds = 0;
    private int recordCount = 0;

    private final JLabel timeLabel;
    private final JTextArea recordedArea;
    private final Timer timer;

    public LabStopWatch() {
        setTitle("Lab Stopwatch");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 260);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        
       
        JPanel mainPanel = new JPanel(new GridLayout(1, 3, 15, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        
        JPanel leftPanel = new JPanel(new BorderLayout());
        JLabel elapsedHeader = new JLabel("Elapsed time");
        elapsedHeader.setFont(new Font("SansSerif", Font.PLAIN, 14));

        timeLabel = new JLabel("00:00");
        timeLabel.setFont(new Font("Monospaced", Font.BOLD, 38));
        timeLabel.setVerticalAlignment(SwingConstants.CENTER);

        leftPanel.add(elapsedHeader, BorderLayout.NORTH);
        leftPanel.add(timeLabel, BorderLayout.CENTER);

        
        JPanel centerPanel = new JPanel(new BorderLayout(5, 8));
        JLabel controlsHeader = new JLabel("Controls");
        controlsHeader.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel buttonGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        JButton recordButton = new JButton("Record");
        JButton restartButton = new JButton("Restart");

        buttonGrid.add(startButton);
        buttonGrid.add(stopButton);
        buttonGrid.add(recordButton);
        buttonGrid.add(restartButton);

        centerPanel.add(controlsHeader, BorderLayout.NORTH);
        centerPanel.add(buttonGrid, BorderLayout.CENTER);

        
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        JLabel recordedHeader = new JLabel("Recorded times");
        recordedHeader.setFont(new Font("SansSerif", Font.PLAIN, 14));

        recordedArea = new JTextArea();
        recordedArea.setEditable(false);
        recordedArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        recordedArea.setBackground(getBackground()); // Arka planla uyumlu görünüm
        JScrollPane scrollPane = new JScrollPane(recordedArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        rightPanel.add(recordedHeader, BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        
        mainPanel.add(leftPanel);
        mainPanel.add(centerPanel);
        mainPanel.add(rightPanel);
        add(mainPanel, BorderLayout.CENTER);

        
        timer = new Timer(1000, e -> {
            elapsedSeconds++;
            updateTimeLabel();
        });

        
        startButton.addActionListener(e -> {
            if (!timer.isRunning()) {
                timer.start();
            }
        });

       
        stopButton.addActionListener(e -> timer.stop());

        
        recordButton.addActionListener(e -> {
            recordCount++;
            recordedArea.append(recordCount + " " + formatTime(elapsedSeconds) + "\n");
        });

        
        restartButton.addActionListener(e -> {
            elapsedSeconds = 0;
            recordCount = 0;
            updateTimeLabel();
            recordedArea.setText("");
            timer.restart();
        });
    }

    private void updateTimeLabel() {
        timeLabel.setText(formatTime(elapsedSeconds));
    }

    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LabStopWatch().setVisible(true));
    }
}