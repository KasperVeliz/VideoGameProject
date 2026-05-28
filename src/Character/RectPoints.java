package Character;

import java.awt.Graphics2D;

import Main.TileManager;

public class RectPoints {
	public int[] xPoints;
	public int[] yPoints;
	
	public Rect r;
	
	public RectPoints(Rect r) {
		this.r = r;
		this.xPoints = new int[4];
		this.yPoints = new int[4];
		
		fillPoints();
		convertToIso();
		for(int i = 0; i < 4; i++) {
			System.out.println("( " + xPoints[i] + " , " + yPoints[i] + " )");
		}
	}
	
	public void draw(Graphics2D g) {
		g.drawPolygon(xPoints, yPoints, 4);
	}
	
	public void update(Rect r) {
		this.r = r;
		fillPoints();
	}
	
	private void fillPoints() {
		xPoints[0] = 0;
		xPoints[1] = r.x + r.w;
		xPoints[2] = r.x + r.w + r.h;
		xPoints[3] = r.x + r.h;
		
		yPoints[0] = 0;
		yPoints[1] = r.x + r.w;
		yPoints[2] = r.y + r.w + r.h;
		yPoints[3] = r.y + r.h;
	}
	
	public void convertToIso() {
		
	}
	/*
	public boolean touches(RectPoints r) {
		return 	(x <= r.x + r.w) && (y <= r.y + r.h) &&
				(r.x <= x + w) && (y <= y + h);
	}
	*/
}
