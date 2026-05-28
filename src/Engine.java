import java.awt.Color;
import java.awt.DisplayMode;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;

import java.io.File;
import java.util.Stack;

import javax.swing.*;

import Main.Canvas;
import Main.ScreenManager;

public abstract class Engine extends JFrame implements Runnable{

	private Image img;
	
	Canvas canvas;
	Graphics graphics;
	
	private boolean imagesLoaded;
	
	Image[] tiles = new Image[1];
	String[] map = {
		"....A....",
		"...AAA...",
		".........",
		".........",
		".........",
		".........",
		".........",
	};
	
	ScreenManager screen;
	
	Thread t;
	
	public final void init() {
		imagesLoaded = false;
		screen = new ScreenManager();
		canvas = new Canvas();
		
		this.setContentPane(canvas);
		
		graphics = canvas.getGraphics();
		
		this.pack();
		
		screen.setFullScreen(this);
		
		loadImages();
		
		setBackground(Color.black);
		setForeground(Color.white);
		setFont(new Font("Dialog", Font.PLAIN, 24));
		
		requestFocus();
		
		t = new Thread(this);
		t.start();
		
	}
	
	@Override
	public final void run() {

		while(true) {
			
			gameLoop();
			
			repaint();
			
			try
			{
				Thread.sleep(60);
			}
			catch(Exception x) {};
		}
	}
	
	public abstract void gameLoop();
	
	private void loadImages() {
		img = loadImage("image/ruin_floor_0001.png");
		tiles[0] = img;
		imagesLoaded = true;
	}
	
	private Image loadImage(String fileName) {
		return new ImageIcon(fileName).getImage();
	}
}
