package Main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import Character.Rect;

public class TileManager {

	public static final int tileWidth = 128;
	public static final int tileHeight = 64;
	
	public static final int x_0 = tileWidth * 6;
	public static final int y_0 = tileHeight;
	//Where our new 0,0 will be starting
	
	public static final int TL_BOUND = 0;
	public static final int TR_BOUND = 1;
	public static final int BL_BOUND = 2;
	public static final int BR_BOUND = 3;
	
	public Image[] environment;
	public BufferedImage cheater;
	public int[][] grid;
	public int gridSize = 12;
	
	public TileManager() {
		environment = new Image[2];
		grid = new int[gridSize][gridSize];
		loadTiles();
	}
	
	public void loadTiles() {
		try {
			environment[0] = ImageIO.read(new File("image/isoOutline.png"));
			cheater = ImageIO.read(new File("image/cheater.png"));
			
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public int[] projectionConversion(int x, int y) {
		double xComponent =  x/tileWidth + 2 * y/tileHeight;
		double yComponent =  - x/tileWidth + 2 * y/tileHeight;
		int[] coords = new int[] {(int)xComponent, (int)yComponent};
		return coords;
	}
	
	public int getColor(int offsetX, int offsetY) {
		int pixel = cheater.getRGB(offsetX, offsetY);
		Color c = new Color(pixel, true);
		
		int red = c.getRed();
		int green = c.getGreen();
		int blue = c.getBlue();
		
		if (red == 255 && green == 0 && blue == 0) {
			//red -> top left cheater
			return 0;
		}
		else if (red == 0 && green == 0 && blue == 255) {
			//red -> top right cheater
			return 1;
		}
		else if (red == 0 && green == 255 && blue == 0) {
			//red -> bottom left cheater
			return 2;
		}
		else if (red == 255 && green == 255 && blue == 0) {
			//red -> bottom right cheater
			return 3;
		}
		else {
			return 4;
		}
	}
	
	
	public void drawTile(Graphics2D g, int x, int y) {
		//Funtion draws tile on grid location
		int xTransformed = x_0 + (x - y) * tileWidth/2;
		int yTransformed = y_0 + (x + y) * tileHeight/2;
		g.drawImage(environment[0], xTransformed, yTransformed, tileWidth, tileHeight, null);
	}
	
	public void drawTiles(Graphics2D g) {
		for(int i = 0; i < gridSize; i++) {
			for(int j = 0; j < gridSize; j++) {
				drawTile(g, i, j);
			}
		}
	}
}
