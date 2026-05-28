package Character;

import java.awt.Color;
import java.awt.Graphics2D;

public class HurtBox extends Rect{
	public double dmg;
	
	public HurtBox(int x, int y, int w, int h, double dmg) {
		super(x, y, w, h);
		this.dmg = dmg;
	}
	
	public void transformHurtBox(int x, int y, int w, int h, double dmg) {
		this.x = x;
		this.y = y;
		this.w = w;
		this.h = h;
		this.dmg = dmg;
	}
	
	public void hits(Character character) {
		if (character.hittable) {
			character.takeDamage(dmg);
		}
	}
	
	public void drawHurtBox(Graphics2D g) {
		g.setColor(Color.red);
		g.drawRect(x, y, w, h);
		g.drawString(dmg + "!", x, y + h / 2);
		
	}
}
