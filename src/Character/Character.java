package Character;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import Main.Canvas;
import Main.TileManager;

public abstract class Character extends Rect{
	
	public Canvas canvas;
	public TileManager tm;
	public double health;
	
	public int vx, vy;
	public int speed;
	
	public Rect hitBox;
	public HurtBox hurtBox;
	public Rect feet;
	
	public boolean hittable = false;
	
	public int[] currentCell = new int[2];
	
	int cellX;
	int cellY;
	int offX;
	int offY;
	
	public BufferedImage[] spriteSheets;
	public BufferedImage currentSheet;
	
	public int direction;
	
	public int durration;
	public int currentFrame;
	public int frameDurration;
	
	public static final int _RT = 0;
	public static final int _DR = 1;
	public static final int _DN = 2;
	public static final int _DL = 3;
	public static final int _LT = 4;
	public static final int _UL = 5;
	public static final int _UP = 6;
	public static final int _UR = 7;
	
	public Character(Canvas canvas, int x, int y, int w, int h, int speed, TileManager tm) {
		super(x,y,w,h);
		health = 100;

		this.speed = speed;
		
		this.tm = tm;
		
		this.canvas = canvas;
		
		currentFrame = 0;
		direction = _DN;
		
		setHitBox();
		setFeet();
		removeHurtBox();
	}
	
	public void update() {
		cellX = (feet.x + feet.w / 2) / TileManager.tileWidth;
		cellY = (feet.y + feet.h / 2) / TileManager.tileHeight;
		
		offX = (feet.x + feet.w / 2) % TileManager.tileWidth;
		offY = (feet.y + feet.h / 2) % TileManager.tileHeight;
		
		currentCell[0] = (cellY - 1) + (cellX - 6);
		currentCell[1] = (cellY - 1) - (cellX - 6);
		
		switch(tm.getColor(offX, offY)) {
		case 0:
			//top left
			currentCell[0] -= 1;
			break;
		case 1:
			//top right
			currentCell[1] -= 1;
			break;
		case 2:
			//bottom left
			currentCell[1] += 1;
			break;
		case 3:
			//bottom right
			currentCell[0] += 1;
			break;
		default:
			//middle -> no adjustment
			break;
	}
	}
	
	public void animate(int delay) {
		frameDurration++;
		
		if (frameDurration > delay) {
			if (currentFrame < durration) {
				currentFrame++;
			}
			else {
				currentFrame = 0;
			}
			frameDurration = 0;
		}
	}
	
	public void setSpeed(int speed) {
		this.speed = speed;
	}
	
	public void takeDamage(double damage) {
		health -= damage;
		if (health <= 0) {
			die();
		}
	}
	
	public int flippedDirection() {
		return ((direction + 4) % 8);
	}
	
	public void dealDamage(Character c, double damage) {
		c.takeDamage(damage);
	}
	
	public abstract void die();
	
	public void setHitBox() {
		int x = this.x + w * 4/10;
		int y = this.y + h * 4/10;
		int w = this.w * 2/10;
		int h = this.h * 4/10;
		hitBox = new Rect(x, y, w, h);
	}
	
	public void removeHitBox() {
		hitBox = new Rect(0, 0, 0, 0);
	}
	
	public void setFeet() {
		int x = this.x + w * 4/10;
		int y = this.y + h * 6/10;
		int w = this.w * 2/10;
		int h = this.h * 2/10;
		feet = new Rect(x, y, w, h);
	}
	
	public void removeFeet() {
		feet = new Rect(1920, 0, 0, 0);
	}
	
	public void setHurtBox(int x, int y, int w, int h, double damage) {
		hurtBox.transformHurtBox(x, y, w, h, damage);
	}
	
	public void removeHurtBox() {
		hurtBox = new HurtBox(-100, 0, 0, 0, 0);
	}
	
	public String getGridCoords() {
		return feet.x + " , " + feet.y;
	}
	
	public void drawHitBox(Graphics2D g) {
		g.setColor(Color.black);
		hitBox.draw(g);
		g.drawString(getGridCoords(), feet.x + 20, feet.y + feet.h + 20);
		g.drawString("Direction: " + direction, feet.x + 20, feet.y + feet.h + 40);
		g.setColor(Color.blue);
		feet.draw(g);
		g.setColor(Color.red);
		hurtBox.draw(g);
	}
}

