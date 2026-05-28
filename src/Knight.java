import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;

public class Knight extends Sprite{
	
	public enum SpriteSheet {
		IDLE("Knight/Idle.png"),
		RUNNING("Knight/Run.png"),
		END(null);
		
		
		private final String sheet;
		
		SpriteSheet(String sheet){
			this.sheet = sheet;
		}
		
		public String getSheetName() {
			return sheet;
		}
	}
	
	private BufferedImage[] spriteSheets;
	private BufferedImage currentSheet;
	
	Animation1[] animations;
	
	SpriteSheet state;
	
	private double movespeed;
	
	public Knight(int x, int y, int direction, double movespeed) {
		super(direction, x, y, 128, 128);
		
		spriteSheets = new BufferedImage[SpriteSheet.END.ordinal()];
		animations = new Animation1[SpriteSheet.END.ordinal()];
		
		this.movespeed = movespeed;
		
		for(int i = 0; i < spriteSheets.length; i++) {
			spriteSheets[i] = loader.loadSpriteSheet(SpriteSheet.values()[i].getSheetName());
			animations[i] = new Animation1(SpriteSheet.values()[i].getSheetName());
		}
		
		state = SpriteSheet.IDLE;
		currentSheet = spriteSheets[state.ordinal()];
	}
	
	public Knight(int x, int y, int direction) {
		super(direction, x, y, 128, 128);
		
		this.movespeed = 3.0;
		
		spriteSheets = new BufferedImage[SpriteSheet.END.ordinal()];
		animations = new Animation1[SpriteSheet.END.ordinal()];
		
		for(int i = 0; i < spriteSheets.length; i++) {
			spriteSheets[i] = loader.loadSpriteSheet(SpriteSheet.values()[i].getSheetName());
			animations[i] = new Animation1(SpriteSheet.values()[i].getSheetName());
		}
		
		state = SpriteSheet.RUNNING;
		currentSheet = spriteSheets[state.ordinal()];
	}
	
	public void move() {
		switchToSheet(SpriteSheet.RUNNING);
		x += vx;
		y += vy;
	}
	
	//add move + dir
	
	public void runRT() {
		this.setDirection(_RT);
		vx = movespeed;
	}
	
	public void runDR() {
		this.setDirection(_DR);
		vx = movespeed;
		vy = movespeed;
	}
	
	public void runDN() {
		this.setDirection(_DN);
		vy = movespeed;
	}
	
	public void runDL() {
		this.setDirection(_DL);
		vx = -movespeed;
		vy = movespeed;
	}
	
	public void runLT() {
		this.setDirection(_LT);
		vx = -movespeed;
	}
	
	public void runUL() {
		this.setDirection(_UL);
		vx = -movespeed;
		vy = -movespeed;
	}
	
	public void runUP() {
		this.setDirection(_UP);
		vy = -movespeed;
	}
	
	public void runUR() {
		this.setDirection(_UR);
		vx = movespeed;
		vy = -movespeed;
	}
	
	private void switchToSheet(SpriteSheet sh) {
		state = sh;
		currentSheet = spriteSheets[sh.ordinal()];
		animations[sh.ordinal()].start();
	}
	
	@Override
	public void draw(Graphics g) {
		g.drawImage(animations[state.ordinal()].getNextFrame(), (int)x, (int)y, null);
	}
}
