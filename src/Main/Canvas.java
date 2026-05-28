package Main;
import java.awt.*;
import java.util.ArrayList;

import javax.swing.JPanel;

import Character.Character;
import Character.Enemy;
import Character.Player;
import Character.Rect;
import Character.RectPoints;

public class Canvas extends JPanel implements Runnable{
	
	public final static int screenWidth = 1920;
	public final static int screenHeight = 1080;
	public final static int fps = 60;
	
	KeyHandler kh = new KeyHandler();
	TileManager tm = new TileManager();
	
	Thread t;
	
	public double score = 0;
	
	Player player = new Player(this, TileManager.x_0 + TileManager.tileWidth, TileManager.y_0 + TileManager.tileHeight, kh, tm);
	
	Enemy dummy = new Enemy(this, TileManager.x_0 - TileManager.tileWidth, TileManager.y_0 + 2 * TileManager.tileHeight, tm, 0);
	
	public Canvas() {
		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.white);
		this.setDoubleBuffered(true);
		this.addKeyListener(kh);
		this.setFocusable(true);
	}
	
	public void startGame() {
		t = new Thread(this);
		t.start();
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		double drawInterval = 1000/fps;								//	1/fps to ms => 1/60s to ms
		double nextDraw = System.currentTimeMillis() + drawInterval;//	Find next screen refresh for target fps
		
		//toIsometric();
		dummy.setTarget(player);
		while(t != null) {
			//While game is running
			//Update values (user & engine input)
			update();
			
			//Update Npc
			
			//Handle collision
			floor();
			characterFeet();
			hurtBoxCheck();
			
			repaint();

			
			try {
				double remainingMillis = nextDraw - System.currentTimeMillis();	//	Should always be ~16ms
				
				if (remainingMillis < 0) {
					//	FPS lag correction
					remainingMillis = 0;
				}
				
				Thread.sleep((long)remainingMillis);							//	Sleep for proper amount
				
				nextDraw += drawInterval;										//	Find new target time
			}
			catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	public void update() {
		player.update();
		dummy.update();
		
	}
	
	public void signalDeath() {
		score += 0.01;
		dummy = new Enemy(this, TileManager.x_0 - TileManager.tileWidth, TileManager.y_0 + 2 * TileManager.tileHeight, tm, score);
		dummy.setTarget(player);
	}
	
	public void floor() {
		
		if (player.currentCell[1] == 0) {
			//Top right bound
			player.applyMotion(Character._DL);
			player.move();
		}
		if (player.currentCell[1] == tm.gridSize - 1) {
			//Bottom left bound
			player.applyMotion(Character._UR);
			player.move();
		}
		if (player.currentCell[0] == 0) {
			//Top left bound
			player.applyMotion(Character._DR);
			player.move();
		}
		if (player.currentCell[0] == tm.gridSize - 1) {
			//Bottom right bound
			player.applyMotion(Character._UL);
			player.move();
		}
	}
	
	public void characterFeet() {
		if (player.feet.touches(dummy.feet)) {
			dummy.push(player);
		}
	}
	
	public void hurtBoxCheck() {
		if (dummy.hitBox.touches(player.hurtBox)) {
			dummy.takeDamage(player.hurtBox.dmg);
		}
		if (player.hitBox.touches(dummy.hurtBox)) {
			player.takeDamage(dummy.hurtBox.dmg);
		}
	}
	
	
	public void paintComponent(Graphics _g) {
		super.paintComponent(_g);
		
		Graphics2D g = (Graphics2D)_g;
		
		tm.drawTiles(g);
		
		//TODO draw based on cell position
		
		dummy.drawSelf(g);
		dummy.drawHitBox(g);
		dummy.hurtBox.drawHurtBox(g);
		
		player.drawSelf(g);
		player.drawHitBox(g);
		player.hurtBox.drawHurtBox(g);
		

		
		g.dispose();
	}

	
}
