package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class EndingFrame extends JFrame implements ActionListener{
	JPanel EndPanel;
	JButton EndText;
	JButton NewGame;
	JButton Quit;
	
	
	public EndingFrame(String S) {
		
		EndPanel = new JPanel();
		EndPanel.setPreferredSize(new Dimension(150,50));
		EndPanel.setLayout(new GridLayout(3,1));
		EndText = new JButton(S + " is the Winner");
		
		EndText.setPreferredSize(new Dimension(100,50));
		EndText.setOpaque(true);
		EndText.setEnabled(false);
		
		NewGame = new JButton("Start a new Game");
		NewGame.setPreferredSize(new Dimension(100,50));
		NewGame.setOpaque(true);
		Quit = new JButton("Quit");
		Quit.setPreferredSize(new Dimension(100,50));
		Quit.setOpaque(true);
		NewGame.addActionListener(this);
		Quit.addActionListener(this);
		EndPanel.add(EndText);
		EndPanel.add(NewGame);
		EndPanel.add(Quit);
		
		add(EndPanel);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
		
		
		
	}
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == NewGame) {
			new Welcome();
			this.setVisible(false);
		}
		if(e.getSource() == Quit) {
			this.setVisible(false);
		}
		
	}
	public void main (String []arge) {
		
	}
	

}

