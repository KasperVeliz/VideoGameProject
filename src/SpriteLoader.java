import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class SpriteLoader {
	//BufferedImage because we will need to use pixel data
	public BufferedImage loadSpriteSheet(String path) {
		try {
			File img = new File(path);
			System.out.println(path);
			return ImageIO.read(img);
		}
		catch (IOException e) {
			return null;
		}
	}
	
	public Image[] generateSprites(BufferedImage sheet, int direction, int width, int height) {
		//sprite dimensions and direction
		int len = 15; //sheet.getWidth() / width;
		Image[] animationLoop = new Image[len];
		
		for(int i = 0; i < animationLoop.length; i++) {
			animationLoop[i] = getSprite(sheet, i, direction, width, height);
		}
		
		return animationLoop;
		
	}
	
	public Image getSprite (BufferedImage sheet, int col, int row, int width, int height) {
		//Gets sprite based on coordinate in sheet
		//Ensure grid based sheet with equal size sprites
		if (sheet != null) {
			return sheet.getSubimage(col * width, row * height, width, height);
		}
		else {
			return null;
		}
	}
}
