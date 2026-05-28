import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

public class Animation extends SpriteLoader{
	private BufferedImage sheet;
	private int currentFrame;
	private int duration;
	private int delay;
	private int spriteW;
	private int spriteH;
	private int direction;
	
	
	public Animation(BufferedImage sheet, int spriteW, int spriteH, int direction) {
		this.sheet = sheet;
		this.spriteW = spriteW;
		this.spriteH = spriteH;
		this.direction = direction;
		duration = sheet.getWidth();
		delay = duration;
		currentFrame = 0;
	}
	
	public Image nextImage() {
		delay -= spriteW;
		if (delay == 0) {
			if (currentFrame == sheet.getWidth() / spriteW) {
				currentFrame = 0;
			}
			else {
				currentFrame += spriteW;
			}
			delay = duration;
		}
		return getSprite(sheet, currentFrame, direction, spriteW, spriteH);
	}
	
}
