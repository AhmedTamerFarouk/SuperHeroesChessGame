package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;

import exceptions.InvalidPowerDirectionException;
import exceptions.InvalidPowerTargetException;
import exceptions.InvalidPowerUseException;
import exceptions.OccupiedCellException;
import exceptions.PowerAlreadyUsedException;
import exceptions.UnallowedMovementException;
import exceptions.WrongTurnException;
import model.game.Direction;
import model.game.Game;
import model.game.Player;
import model.pieces.Piece;
import model.pieces.heroes.ActivatablePowerHero;
import model.pieces.heroes.Armored;
import model.pieces.heroes.Medic;
import model.pieces.heroes.Ranged;
import model.pieces.heroes.Speedster;
import model.pieces.heroes.Super;
import model.pieces.heroes.Tech;
import model.pieces.sidekicks.SideKick;

public class GameView extends JFrame implements ActionListener {
	public Game xx;
	public Welcome hi;
	public MoveBtn move;
	public UsePowerBtn usepower;
	public TeleportBtn teleport;
	public HackBtn hack;
	public RestoreBtn restore;
	public JPanel center;
	public int stage=0; //stage 0 selected piece , stage 1 identifying changing of state , stage 2 move , stage 3 usepower 
	public int x;
	public int y;
	public Piece UsingPowerPiece;
	public BtnUp up;
	public BtnDown down;
	public BtnLeft left;
	public BtnRight right;
	public BtnUpLeft upleft;
	public BtnUpRight upright;
	public BtnDownLeft downleft;
	public BtnDownRight downright;
	public JProgressBar bar1;
	public JProgressBar bar2;
	public JPanel dead1;
	public JPanel dead2;
	public JLabel deadL1;
	public JLabel deadL2;	
	public JLabel currentplayer;
	public Piece target;
	public MyBtn btn ;
	public Tech currentTech;
	public Piece[] MyDead2;
	public Piece[] MyDead1;
	public JComboBox box1;
	public JComboBox box2;
	public EndingFrame end;
	public JPanel car1;
	public JPanel car2;
	public String cp2;
	public String cp1;
	public JLabel BG;
	
	
	
	
	

	

	
	


	public GameView(Welcome hi) {
		xx = new Game (new Player(hi.m ),new Player(hi.n));
		setLayout(null);
		
		dead1 = new JPanel();
		dead1.setBounds(240,130, 150, 500);
		dead1.setLayout(new FlowLayout());
		dead1.setVisible(true);
		add(dead1);
		
		car1 = new JPanel();
		car1.setBounds(220,70,200,50);
		String ps= xx.getPlayer1().getName();
		JButton c1 = new JButton(ps + " Dead Char.s");
		c1.setEnabled(false);
		car1.add(c1);
		car1.setVisible(true);
		add(car1);
		
		car2 = new JPanel();
		car2.setBounds(980,70,200,50);
		String pd= xx.getPlayer2().getName();
		JButton c2 = new JButton(pd + " Dead Char.s");
		c2.setEnabled(false);
		car2.add(c2);
		car2.setVisible(true);
		add(car2);
		
		
		
		
		dead2 = new JPanel();
		dead2.setLayout(new FlowLayout());
		dead2.setVisible(true);
		dead2.setBounds(1000, 130,150,500);
		add(dead2);
		
		bar1 = new JProgressBar(0, 100);
		bar1.setMaximum(6);
		bar1.setMinimum(0);
		bar1.setBounds(420,70, 20,500);
		bar1.setOrientation(SwingConstants.VERTICAL);
		bar1.setStringPainted(false);
		add(bar1);
		
		bar2 = new JProgressBar(0, 100);
		bar2.setMaximum(6);
		bar2.setMinimum(0);
		bar2.setBounds(960,70,20,500);
		bar2.setOrientation(SwingConstants.VERTICAL);
		bar2.setStringPainted(false);
		add(bar2);
	
		
		
		
		currentplayer = new JLabel(xx.getPlayer1().getName() + "'s turn");
		currentplayer.setForeground(Color.BLUE);
		currentplayer.setBounds(650,5,1320,100);
		add(currentplayer);
		
		
		
		center = new JPanel();
		center.setBounds(450, 70, 500, 500);
		center.setLayout(new GridLayout(7, 6));
		JButton[][] MyBtn = new MyBtn[7][6];
		
		updatemap();
		add(center);

		
		setSize(1000,1000);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		
		
		JPanel directions = new JPanel();
		directions.setBounds(400,600,600,300);
	    up = new BtnUp();
		up.addActionListener(this);
	    up.setPreferredSize(new Dimension(40,40));
	    up.setIcon(new ImageIcon(getClass().getResource("up.png")));
	    up.setOpaque(true);
	    directions.add(up);
	    add(directions);
		
		down=new BtnDown();
		down.addActionListener(this);
		down.setPreferredSize(new Dimension(40,40));
		down.setText("DOWN");
		down.setIcon(new ImageIcon(getClass().getResource("down.png")));
		down.setOpaque(true);
	    directions.add(down);
		add(directions,BorderLayout.SOUTH);
		
		left = new BtnLeft();
		left.addActionListener(this);
		left.setPreferredSize(new Dimension(40,40));
		left.setIcon(new ImageIcon(getClass().getResource("left.png")));
		left.setOpaque(true);
	    directions.add(left);
		add(directions,BorderLayout.SOUTH);
		
		right = new BtnRight();
		right.addActionListener(this);
		right.setPreferredSize(new Dimension(40,40));
		right.setIcon(new ImageIcon(getClass().getResource("right.png")));
		right.setOpaque(true);
	    directions.add(right);
		add(directions,BorderLayout.SOUTH);
		
		upright = new BtnUpRight();
		upright.addActionListener(this);
		upright.setPreferredSize(new Dimension(40,40));
		upright.setText("UPRIGHT");
		upright.setIcon(new ImageIcon(getClass().getResource("upright.png")));
		upright.setOpaque(true);
	    directions.add(upright);
		add(directions,BorderLayout.SOUTH);
		
		upleft = new BtnUpLeft();
		upleft.addActionListener(this);
		upleft.setPreferredSize(new Dimension(40,40));
		upleft.setText("UPLEFT");
		upleft.setIcon(new ImageIcon(getClass().getResource("upleft.png")));
		upleft.setOpaque(true);
	    directions.add(upleft);
		add(directions,BorderLayout.SOUTH);
		
		downleft = new BtnDownLeft();
		downleft.addActionListener(this);
		downleft.setPreferredSize(new Dimension(40,40));
		downleft.setText("DOWNLEFT");
		downleft.setIcon(new ImageIcon(getClass().getResource("downleft.png")));
		downleft.setOpaque(true);
	    directions.add(downleft);
		add(directions,BorderLayout.SOUTH);
		
		downright = new BtnDownRight();
		downright.addActionListener(this);
		downright.setPreferredSize(new Dimension(40,40));
		downright.setText("DOWNRIGHT");
		downright.setIcon(new ImageIcon(getClass().getResource("downright.png")));
		downright.setOpaque(true);
	    directions.add(downright);
		add(directions,BorderLayout.SOUTH);
		
		move = new MoveBtn();
		move.addActionListener(this);
	    move.setPreferredSize(new Dimension(100,40));
	    move.setText("Move");
	    move.setOpaque(true);
	    directions.add(move);
		add(directions,BorderLayout.SOUTH);
		
		usepower = new UsePowerBtn();
		usepower.addActionListener(this);
		usepower.setPreferredSize(new Dimension(100,40));
		usepower.setText("Use power");
		usepower.setOpaque(true);
		usepower.setVisible(true);
	    directions.add(usepower);
		add(directions,BorderLayout.SOUTH);
		
		restore = new RestoreBtn();
		restore.addActionListener(this);
		restore.setPreferredSize(new Dimension(125,40));
		restore.setText("Restore Ability");
		restore.setOpaque(true);
		restore.setVisible(false);
	    directions.add(restore);
		add(directions,BorderLayout.SOUTH);
		
		teleport = new TeleportBtn();
		teleport.addActionListener(this);
		teleport.setPreferredSize(new Dimension(100,40));
		teleport.setText("Teleport");
		teleport.setOpaque(true);
		teleport.setVisible(false);
	    directions.add(teleport);
		add(directions,BorderLayout.SOUTH);
		
		hack = new HackBtn();
		hack.addActionListener(this);
		hack.setPreferredSize(new Dimension(100,40));
		hack.setText("Hack");
		hack.setOpaque(true);
		hack.setVisible(false);
	    directions.add(hack);
		add(directions,BorderLayout.SOUTH);
	
		
		/*BG = new JLabel();
		BG.setBounds(0,0,1500,1020);
		BG.setIcon(new ImageIcon(this.getClass().getResource("background.png")));
		BG.setVisible(true);
		getContentPane().add(BG);*/
		
		
		setVisible(true);

	}


	@Override
	public void actionPerformed(ActionEvent e) {
		if(stage ==0) {
			MyBtn mybtn = (MyBtn) e.getSource();
			x=mybtn.PosI;
			y=mybtn.PosJ;
			UsingPowerPiece = xx.getCellAt(x, y).getPiece();
			stage=1;
			return;}
		if(stage==1 && e.getSource() instanceof MyBtn ) {
			MyBtn mybtn = (MyBtn) e.getSource();
			x=mybtn.PosI;
			y=mybtn.PosJ;
			UsingPowerPiece = xx.getCellAt(x, y).getPiece();
			
		}
		
		if(stage==1) {
			
			if(e.getSource()==move) {
				stage=2;
			    return;}
			if(e.getSource()==usepower) {
				if((UsingPowerPiece instanceof Super)|| (UsingPowerPiece instanceof Ranged)) {
					stage=3;
					return;}
				if(UsingPowerPiece instanceof Tech) {
					restore.setVisible(true);
					teleport.setVisible(true);
					hack.setVisible(true);
					stage=4;
					return;}
				if (UsingPowerPiece instanceof Medic) {
					stage=8;
					return;}
				}}
			
		if(stage==2) {
			stage=0;
				if(e.getSource()==up) {
					
						try {
							xx.getCellAt(x, y).getPiece().move(Direction.UP);
							updatemap();
							Ending();
						} catch (UnallowedMovementException | OccupiedCellException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
						
					}
				
				if(e.getSource()==down) {
					
						try {
							xx.getCellAt(x, y).getPiece().move(Direction.DOWN);
							updatemap();
							Ending();
						} catch (UnallowedMovementException | OccupiedCellException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
						
					}
				
				if(e.getSource()==right) {
					
						try {
							xx.getCellAt(x, y).getPiece().move(Direction.RIGHT);
							updatemap();
							Ending();
						} catch (UnallowedMovementException | OccupiedCellException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
						
					}
				
				if(e.getSource()==left) {
					
						try {
							xx.getCellAt(x, y).getPiece().move(Direction.LEFT);
							updatemap();
							Ending();
						} catch (UnallowedMovementException | OccupiedCellException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
						
					}
				
				if(e.getSource()==upright) {
					
						try {
							xx.getCellAt(x, y).getPiece().move(Direction.UPRIGHT);
							updatemap();
							Ending();
						} catch (UnallowedMovementException | OccupiedCellException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==upleft) {
					
						try {
							xx.getCellAt(x, y).getPiece().move(Direction.UPLEFT);
							updatemap();
							Ending();
						} catch (UnallowedMovementException | OccupiedCellException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
						
					}
				
				if(e.getSource()==downleft) {
					
						try {
							xx.getCellAt(x, y).getPiece().move(Direction.DOWNLEFT);
							updatemap();
							Ending();
							
						} catch (UnallowedMovementException | OccupiedCellException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==downright) {
					
						try {
							xx.getCellAt(x, y).getPiece().move(Direction.DOWNRIGHT);
							updatemap();
							Ending();
						} catch (UnallowedMovementException | OccupiedCellException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
						
					}}
		
		
		
		if (stage==3) {
			
			if (UsingPowerPiece instanceof Ranged) {
				stage=0;
				Ranged R =(Ranged) xx.getCellAt(x, y).getPiece();
				if(e.getSource()==up) {
					
						try {
							R.usePower(Direction.UP,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
						
					}
				
				if(e.getSource()==down) {
					
						try {
							R.usePower(Direction.DOWN,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==right) {
					
						try {
							R.usePower(Direction.RIGHT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==left) {
					
						try {
							R.usePower(Direction.LEFT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==upright) {
					
						try {
							R.usePower(Direction.UPRIGHT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==upleft) {
					
						try {
							R.usePower(Direction.UPLEFT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==downleft) {
					
						try {
							R.usePower(Direction.DOWNLEFT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
					}
				
				if(e.getSource()==downright) {
					
						try {
							R.usePower(Direction.DOWNRIGHT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
			return;}
			
			
			if (UsingPowerPiece instanceof Super) {
				stage=0;
				Super S =(Super) xx.getCellAt(x, y).getPiece();
				if(e.getSource()==up) {
					
						try {
							S.usePower(Direction.UP,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==down) {
					
						try {
							S.usePower(Direction.DOWN,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==right) {
					
						try {
							S.usePower(Direction.RIGHT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==left) {
					
						try {
							S.usePower(Direction.LEFT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==upright) {
					
						try {
							S.usePower(Direction.UPRIGHT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
				}
				
				if(e.getSource()==upleft) {
					
						try {
							S.usePower(Direction.UPLEFT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==downleft) {
					
						try {
							S.usePower(Direction.DOWNLEFT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
					}
				
				if(e.getSource()==downright) {
					
						try {
							S.usePower(Direction.DOWNRIGHT,null,null);
							updatemap();
							Ending();
						} catch (InvalidPowerUseException | WrongTurnException exc) {
							JOptionPane.showMessageDialog(null,exc.getMessage());
						}
						
				}
				return;}}
	
	  if(stage==4) {
		  if(e.getSource()==hack || e.getSource()==restore) {
			  stage=5;
			  hack.setVisible(false);
			  restore.setVisible(false);
			  teleport.setVisible(false);
			  }
		  if(e.getSource()==teleport) {
			  stage=6;
			  teleport.setVisible(false);
			  hack.setVisible(false);
			  restore.setVisible(false);}
		      return;}
	  
	  if(stage==5) {
		  btn=(MyBtn) e.getSource();
		  target =xx.getCellAt(btn.PosI,btn.PosJ).getPiece();
		  currentTech = (Tech) UsingPowerPiece;
				stage =0;
				try {
					currentTech.usePower(null,target,null);
					updatemap();
				} catch (InvalidPowerUseException | WrongTurnException exc) {
					JOptionPane.showMessageDialog(null,exc.getMessage());
				}
				
			return ;}
	  
	  if(stage==6) {
		  btn=(MyBtn) e.getSource();
		  target =xx.getCellAt(btn.PosI,btn.PosJ).getPiece();
		  currentTech = (Tech) UsingPowerPiece;
		  stage=7;
		  return;}
	  
	  if(stage==7) {
				stage=0;
				MyBtn teleportLoc = (MyBtn) e.getSource();
				Point point = new Point(teleportLoc.PosI,teleportLoc.PosJ);
				try {
					currentTech.usePower(null,target,point);
					updatemap();
				} catch (InvalidPowerUseException | WrongTurnException exc) {
					JOptionPane.showMessageDialog(null,exc.getMessage());
				}
				
		 
			return;}
	
	if (stage==8) {
		if(xx.getCurrentPlayer()==xx.getPlayer1() && e.getSource() == box1 ) {  
			target=(Piece) box1.getSelectedItem();
			stage =9;
		}
		if(xx.getCurrentPlayer()==xx.getPlayer1() && e.getSource() == box2 ) { 
			JOptionPane.showMessageDialog(this,"Cant revive an enemy piece", "Error",JOptionPane.ERROR_MESSAGE);
			stage=0;
		}
		if(xx.getCurrentPlayer()==xx.getPlayer2() && e.getSource() == box2 ) {
			target=(Piece) box2.getSelectedItem();
			stage =9;
			}
		if(xx.getCurrentPlayer()==xx.getPlayer2() && e.getSource() == box1 ) { 
			JOptionPane.showMessageDialog(this,"Cant revive an enemy piece", "Error",JOptionPane.ERROR_MESSAGE);
			stage = 0;
		}
		  
		  return;}
	
	if(stage==9) {
        Medic M= (Medic) UsingPowerPiece;
		if(e.getSource()==up) {
				try {
					M.usePower(Direction.UP,target,null);
					updatemap();
				} catch (InvalidPowerUseException | WrongTurnException exc) {
					JOptionPane.showMessageDialog(null,exc.getMessage());
				}
				
			}
		
		if(e.getSource()==down) {
				try {
					M.usePower(Direction.DOWN,target,null);
					updatemap();
				} catch (InvalidPowerUseException | WrongTurnException exc) {
					JOptionPane.showMessageDialog(null,exc.getMessage());
				}
			}
		
		if(e.getSource()==right) {
				try {
					M.usePower(Direction.RIGHT,target,null);
					updatemap();
				} catch (InvalidPowerUseException | WrongTurnException exc) {
					JOptionPane.showMessageDialog(null,exc.getMessage());
				}
			}
		
		if(e.getSource()==left) {
				try {
					M.usePower(Direction.LEFT,target,null);
					updatemap();
				} catch (InvalidPowerUseException | WrongTurnException exc) {
					JOptionPane.showMessageDialog(null,exc.getMessage());
				}
			}
		
		if(e.getSource()==upright) {
			
				try {
					M.usePower(Direction.UPRIGHT,target,null);
					updatemap();
				} catch (InvalidPowerUseException | WrongTurnException exc) {
					JOptionPane.showMessageDialog(null,exc.getMessage());
				}
				
			}
		
		if(e.getSource()==upleft) {
				try {
					M.usePower(Direction.UPLEFT,target,null);
					updatemap();
				} catch (InvalidPowerUseException | WrongTurnException exc) {
					JOptionPane.showMessageDialog(null,exc.getMessage());
				}
				
			}
		
		if(e.getSource()==downleft) {
				try {
					M.usePower(Direction.DOWNLEFT,target,null);
					updatemap();
				} catch (InvalidPowerUseException | WrongTurnException exc) {
					JOptionPane.showMessageDialog(null,exc.getMessage());
				}
				}
		
		if(e.getSource()==downright) {
				try {
					M.usePower(Direction.DOWNRIGHT,target,null);
					updatemap();
				} catch (InvalidPowerUseException | WrongTurnException exc) {
					JOptionPane.showMessageDialog(null,exc.getMessage());
				}
			}
		
		stage=0;
		return;}
	}
	  
	  
	  
	
	
	
	
	public void Ending() {
		bar1.setValue(xx.getPlayer1().getPayloadPos());
		bar2.setValue(xx.getPlayer2().getPayloadPos());
		
		if(bar1.getValue()>=6) {
			cp1 = xx.getPlayer1().getName();
		}
		if(bar2.getValue()>=6) {
			cp2 = xx.getPlayer2().getName();
		}
		
		if(bar1.getValue()>=6){
			end = new EndingFrame(cp1);
			end.setVisible(true);
			setVisible(false);
		}
		
		if(bar2.getValue()>=6){
			end = new EndingFrame(cp2);
			end.setVisible(true);
			setVisible(false);
		}
		}
				
				
	

	
	public  void updatemap() {
		center.removeAll();
		JButton[][] MyBtn = new MyBtn[7][6];
		for (int i = 0; i < 7; i++) {
			for (int j = 0; j < 6; j++) {
				MyBtn[i][j] = new MyBtn(i,j,null);
				MyBtn[i][j].setPreferredSize(new Dimension (70,70));
				MyBtn[i][j].addActionListener(this);
				
				if(xx.getCellAt(i, j)!= null && xx.getCellAt(i, j).getPiece()!= null) {
					Player player =xx.getCellAt(i, j).getPiece().getOwner();
					Piece piece =xx.getCellAt(i, j).getPiece();
					
					
	
						
						
						
						if(player==xx.getPlayer1()) {
							if(piece instanceof SideKick) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("K1.jpg")));
								MyBtn[i][j].setToolTipText("SideKick " + "-" + " The owner is "+ player.getName());}
							if(piece instanceof Armored) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("A1.jpg")));
								Armored A = (Armored) piece;
								MyBtn[i][j].setToolTipText("Armored " + "-" + " Armor up "+ A.isArmorUp()+ " - "+ "The owner is "+A.getOwner().getName() );}
							if(piece instanceof Medic) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("M1.jpg")));
								ActivatablePowerHero p = (ActivatablePowerHero) piece;
								MyBtn[i][j].setToolTipText("Medic " + "-" + " Power used"+" "+p.isPowerUsed()+"-"+"The owner is "+piece.getOwner().getName());}
							if(piece instanceof Tech) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("T1.png")));
								ActivatablePowerHero p = (ActivatablePowerHero) piece;
								MyBtn[i][j].setToolTipText("tech"+ "-"+ "Power used"+" "+p.isPowerUsed()+"-"+"The owner is "+piece.getOwner().getName());}
							if(piece instanceof Speedster) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("S1.jpg")));
								MyBtn[i][j].setToolTipText("Speedster"+ "-"+"The owner is "+piece.getOwner().getName());}
							if(piece instanceof Super) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("P1.jpg")));
								ActivatablePowerHero p = (ActivatablePowerHero) piece;
								MyBtn[i][j].setToolTipText("Super"+ "-"+"Power used"+" "+p.isPowerUsed()+"-"+"The owner is "+piece.getOwner().getName());}
							if(piece instanceof Ranged) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("R1.jpg")));
								ActivatablePowerHero p = (ActivatablePowerHero) piece;
								MyBtn[i][j].setToolTipText("Ranged" + "-"+"Power used"+" "+p.isPowerUsed()+"-"+"The owner is "+piece.getOwner().getName());}}
						
						if(player==xx.getPlayer2()) {
							if(piece instanceof SideKick) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("K2.png")));
								MyBtn[i][j].setToolTipText("Sidekcik" + "-"+"The owner is "+" "+ player.getName());}
							if(piece instanceof Armored) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("A2.jpg")));
								Armored B = (Armored) piece;
								MyBtn[i][j].setToolTipText("Aromred"+ "-"+"Armor up "+ B.isArmorUp()+ "   "+ "The owner is"+ " "+ B.getOwner().getName());}
							if(piece instanceof Medic) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("M2.png")));
								ActivatablePowerHero q = (ActivatablePowerHero) piece;
								MyBtn[i][j].setToolTipText("Medic"+ "-"+"Power used"+" "+q.isPowerUsed()+"-"+"The owner is "+piece.getOwner().getName());}
							if(piece instanceof Tech) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("T2.jpg")));
								ActivatablePowerHero q = (ActivatablePowerHero) piece;
								MyBtn[i][j].setToolTipText("tech"+ "-"+"Power used"+" "+q.isPowerUsed()+"-"+"The owner is "+piece.getOwner().getName());}
							if(piece instanceof Speedster) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("S2.jpg")));
								MyBtn[i][j].setToolTipText("Speedster"+ "-"+"The owner is "+piece.getOwner().getName());}
							if(piece instanceof Super) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("P2.jpg")));
								ActivatablePowerHero q = (ActivatablePowerHero) piece;
								MyBtn[i][j].setToolTipText("Super"+ "-"+"Power used"+" "+q.isPowerUsed()+"-"+"The owner is "+piece.getOwner().getName());}
							if(piece instanceof Ranged) {
								MyBtn[i][j].setIcon(new ImageIcon(getClass().getResource("R2.jpg")));
								ActivatablePowerHero q = (ActivatablePowerHero) piece;
								MyBtn[i][j].setToolTipText("Ranged"+ "-"+"Power used"+" "+q.isPowerUsed()+"-"+"The owner is "+piece.getOwner().getName());}}
			
					
					}
		
					
		

		
				
	
		MyBtn[i][j].setOpaque(true);
		center.add(MyBtn[i][j]);}
			}
		if(xx.getCurrentPlayer() == xx.getPlayer2()) {
			dead2.removeAll();
			Piece [] Mydead2 = new Piece[xx.getPlayer2().getDeadCharacters().size()];
			for(int i = 0 ; i <xx.getPlayer2().getDeadCharacters().size();i++ ) {
				Mydead2 [i] = xx.getPlayer2().getDeadCharacters().get(i);
			}
			box2 = new JComboBox<>(Mydead2); 
			box2.setPreferredSize(new Dimension(100,20));
			box2.addActionListener(this);
			dead2.add(box2);
		}
		if(xx.getCurrentPlayer() == xx.getPlayer1()) {
			dead1.removeAll();
			Piece [] Mydead1 = new Piece[xx.getPlayer1().getDeadCharacters().size()];
			for(int i = 0 ; i <xx.getPlayer1().getDeadCharacters().size();i++ ) {
				Mydead1 [i] = xx.getPlayer1().getDeadCharacters().get(i);
			}
			box1 = new JComboBox<>(Mydead1);
			box1.setPreferredSize(new Dimension(100,20));
			box1.addActionListener(this);
			
			dead1.add(box1);
		}
		currentplayer.setText(HelperName() + "'s turn");
		repaint(); revalidate();
		
		}
	public String HelperName() {
		if(xx.getCurrentPlayer() == xx.getPlayer1()) {
			return xx.getPlayer1().getName();
		}
		if(xx.getCurrentPlayer() == xx.getPlayer2()) {
			return xx.getPlayer2().getName();
		}
		return "";
	}
	
	
			
			
	
	
	public static void main(String args[]) {
		
	}
	

	
}
			
					

