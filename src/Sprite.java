import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;

public abstract class Sprite extends Rect{

	protected SpriteLoader loader;

	public Sprite(int direction, int x, int y, int w, int h) {
		super(x, y, w, h);

		this.direction = direction;
		
		loader = new SpriteLoader();
		
	}
	
	public abstract void draw(Graphics g);
	
}
