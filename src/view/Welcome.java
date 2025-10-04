package view;


import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Welcome extends JFrame implements  ActionListener  {
	JPanel start;
	JButton startgame;
	public String  m;
	public String n;
	
	
	
	
	public Welcome () {
		 m = JOptionPane.showInputDialog("Player's 1 name");
		 n = JOptionPane.showInputDialog("Player's 2 name");
		
	    start = new JPanel();
		startgame = new JButton("Start Game");
	    startgame.setPreferredSize(new Dimension(100,40));
		startgame.addActionListener(this);
		startgame.setOpaque(true);
		start.add(startgame);
		start.setVisible(true);
		
		
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		add(start);
		setVisible(true);
		
		
	}
	
	
		
	
	public static void main (String [] args) {
		new Welcome();
	}






	@Override
	public void actionPerformed(ActionEvent e) {
	  if(e.getSource()==startgame) {
			 GameView gameview = new GameView(this);}
		this.setVisible(false);
		
	}
}
