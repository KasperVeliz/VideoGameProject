import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.io.File;

import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;

public class Animation1 extends SpriteLoader{
	
	private Image[] frames;
	private BufferedImage sheet;
	private int currentFrame;
	
	public Animation1(String path) {
		try {
			URL url = this.getClass().getResource(path);
			sheet = ImageIO.read(url);
		}
		catch (IOException e) {
			e.printStackTrace();
			System.out.println("File not found");
			sheet = null;
		}
		frames = new Image[15];
		fillFrame(sheet);
		
		start();
	}
	
	public synchronized void start() {
		currentFrame = 0;
	}
	
	public synchronized void fillFrame(BufferedImage sheet) {
		int len = 15;
		for (int i = 0; i < len; i++) {
			frames[i] = getSprite(sheet, i, 0, 128, 128);
		}
	}
	
	public synchronized Image getNextFrame() {
		if (frames.length == 0) {
			return null;
		}
		else {
			System.out.println(currentFrame);
			currentFrame++;
			if (currentFrame >= frames.length) {
				start();
				System.out.println("Restarting");
			}
			return frames[currentFrame];
		}
		
	}
}
