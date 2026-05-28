package Main;
import java.awt.Graphics;
import javax.swing.*;

public class ChampionshipShowdown {
	/*
	Knight player = new Knight(800, 500, Knight._DN);
	Rect r = new Rect(100, 500, 100, 100);
	
	public void gameLoop() {
		
	}
	
	public void paintComponent(Graphics g) {
		player.draw(g);
		r.draw(g);
	}
	*/
	
	public static void main(String[] args) {
		
		JFrame window = new JFrame();
		ScreenManager sm = new ScreenManager();
		Canvas canvas = new Canvas();
		window.add(canvas);
		sm.setFullScreen(window);
		
		window.pack();
		
		canvas.startGame();
	}
}
