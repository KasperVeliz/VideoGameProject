import java.awt.Color;
import java.awt.Graphics;

public class Rect {

	double x;
	double y;
	
	int w;
	int h;
	
	double vx;
	double vy;
	
	int direction = _DN;
	
	static final int _RT = 0;
	static final int _DR = 1;
	static final int _DN = 2;
	static final int _DL = 3;
	static final int _LT = 4;
	static final int _UL = 5;
	static final int _UP = 6;
	static final int _UR = 7;
	
	public Rect(int x, int y, int w, int h) {
		this.x = x;
		this.y = y;
		this.w = w;
		this.h = h;
	}
	
	public void moveBy(int dx, int dy) {
		x += dx;
		y += dy;
	}
	
	public void setDirection(int direction) {
		this.direction = direction;
	}
	
	public void draw(Graphics g) {
		g.drawRect((int)x, (int)y, w, h);
	}
	
	public void color(Graphics g, Color c) {
		g.setColor(c);
	}
}
