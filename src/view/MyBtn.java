package view;

import javax.swing.Icon;
import javax.swing.JButton;

import model.pieces.Piece;

public class MyBtn extends JButton {
	public int PosI;
	public int PosJ;
	public Icon icon;
	
	public MyBtn (int PosI,int PosJ, Icon icon ) {
		this.PosI=PosI;
		this.PosJ=PosJ;
		this.icon=icon;}


	}

