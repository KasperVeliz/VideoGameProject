package Main;
import java.awt.*;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;

public class ScreenManager {
	
	private GraphicsDevice device;
	private DisplayMode displayMode;
	
	public ScreenManager() {
		//Grab local hardware information & set display mode based on hardware
		GraphicsEnvironment environment = GraphicsEnvironment.getLocalGraphicsEnvironment();
		device = environment.getDefaultScreenDevice();
		displayMode = device.getDisplayMode();
	}
	
	public void setFullScreen(JFrame window) {
		//set window to be borderless and fixed size
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setUndecorated(true);
		window.setResizable(false);
		//hide cursor
		window.setCursor(window.getToolkit().createCustomCursor(
				new BufferedImage(1,1,BufferedImage.TYPE_4BYTE_ABGR),
				new Point(0,0),
				null));
		
		if(device.isDisplayChangeSupported()) {
			//full screen set
			try {
				device.setFullScreenWindow(window);
				device.setDisplayMode(displayMode);
			}
			catch(IllegalArgumentException e) {}
		}
		else {
			window.setExtendedState(JFrame.MAXIMIZED_BOTH);
		}
		
		window.setVisible(true);
	}
	
	public Window getFullScreenWindow() {
		return device.getFullScreenWindow();
	}
	
	public void restoreScreen() {
		Window window = device.getFullScreenWindow();
		//Reset cursor
		window.setCursor(Cursor.getDefaultCursor());
		if(window != null) {
			//Disable window
			window.setEnabled(false);
		}
		//Free device window
		device.setFullScreenWindow(null);
	}
}

/*
 * public class ScreenManager {

	public void setFullScreen(JFrame window) {
		//set window to be borderless and fixed size
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setUndecorated(true);
		window.setResizable(false);
		window.setExtendedState(JFrame.MAXIMIZED_BOTH);
		window.setVisible(true);
	}
	
	public void restoreScreen(JFrame window) {
		if(window != null) {
			//Disable window
			window.setEnabled(false);
		}
		//Free device window
		window.dispose();
	}
}
 */
