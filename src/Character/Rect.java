package Character;

import java.awt.Graphics2D;

import Main.TileManager;

public class Rect {
	public int x;
	public int y;
	
	public int w;
	public int h;

	
	public Rect(int x, int y, int w, int h) {
		this.x = x;
		this.y = y;
		this.w = w;
		this.h = h;

	}
	
	public void draw(Graphics2D g) {
		g.drawRect(x, y, w, h);
	}
	
	public void drawIso(Graphics2D g) {
		g.drawLine(	x + TileManager.tileWidth/2,
					y,
					x + w,
					y + h);
		
		g.drawPolygon(null, null, h);
	}
	
	
	public void toIsometric() {
		int x0 = x;
		int y0 = y;
		
		x = 2 * x0 - 2 * y0;
		y = x0 + y0;
	}
	
	public void toCartesian() {
		int x0 = x;
		int y0 = y;
		
		x = (int)(x0/4 + y0/2);
		y = (int)(-x0/4 + y0/2);
	}
	
	public boolean touches(Rect r) {
		return 	(x <= r.x + r.w) && (y <= r.y + r.h) &&
				(r.x <= x + w) && (r.y <= y + h);
	}
	
	public void pushUp(Rect r) {
		r.y -= (r.y + r.h - y + 1);
	}
	
	public void pushRight(Rect r) {
		r.x += x + w + 1;
	}
	
	public void pushLeft(Rect r) {
		r.x -= x - r.w - 1;
	}
	
	public void pushDown(Rect r) {
		r.y += y + h + 1;
	}
}
