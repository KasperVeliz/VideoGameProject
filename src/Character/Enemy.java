package Character;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import Main.Canvas;
import Main.TileManager;

public class Enemy extends Character{
	
	enum Status {
		SPAWN("image/Knight/Unsheath.png"),
		SPAWN2("image/Knight/Special2.png"),
		IDLE("image/Knight/Idle.png"),
		RUNNING("image/Knight/Run.png"),
		ROLLING("image/Knight/Rolling.png"),
		RUN_ATTACK("image/Knight/MeleeRun.png"),
		ATTACK1("image/Knight/Melee2.png"),
		ATTACK2("image/Knight/Melee.png"),
		ATTACK3("image/Knight/Special1.png"),
		DAMAGED("image/Knight/TakeDamage.png"),
		DIE("image/Knight/Die.png"),
		DEAD("image/Knight/Die.png"),
		;
		
		
		private final String sheet;
		
		Status(String sheet){
			this.sheet = sheet;
		}
		
		public String getSheetName() {
			return sheet;
		}
		
		public static int length() {
			return Status.values().length;
		}
	}
	
	Status state;
	
	public double multiplier;
	public Character target;
	
	public Enemy(Canvas canvas, int x, int y, TileManager tm, double multiplier) {
		super(canvas, 0, 0, 128, 128, 0, tm);
		
		frameDurration = 10;
		
		this.multiplier = multiplier;
		
		spriteSheets = new BufferedImage[Status.length()];
		loadSheets();
		
		spawn(x,y,2);
	}
	
	private void spawn(int x, int y, int speed) {
		this.x = x;
		this.y = y;
		setSpeed(speed);
		updateState(Status.SPAWN);
	}
	
	public void takeDamage(int dmg) {
		currentFrame = 0;
		updateState(Status.DAMAGED);
		if (hittable) {
			if (health > 0) {
				super.takeDamage(dmg);
			}
			else {
				health = 0;
				removeHitBox();
				updateState(Status.DIE);
			}
		}
	}
	
	public void die() {
		currentFrame = 0;
		updateState(Status.DIE);
		removeFeet();
	}
	
	public void updateState(Status newState) {
		state = newState;
		
		currentSheet = spriteSheets[state.ordinal()];
		
		durration = currentSheet.getWidth() / w - 1;
		//currentFrame = 0;
	}
	
	public void loadSheets() {
		try {
			for (int i = 0; i < Status.length(); i++) {
				spriteSheets[i] = ImageIO.read(new File(Status.values()[i].getSheetName()));
			}
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public Image getSprite(Status state) {
		/*	Generate sprite from:
		 * 	BufferedImage(currentSheet)
		 * 	spriteH = 128
		 * 	spriteW = 128
		 * 	row = direction
		 * 	col = currentFrame
		 */
		
		return spriteSheets[state.ordinal()].getSubimage(currentFrame * w, direction * h, w, h);
	}
	
	public Image getDeathSprite() {
		return spriteSheets[Status.DEAD.ordinal()].getSubimage(durration * w, direction * h, w, h);
	}
	
	public void move() {
		updateState(Status.RUNNING);
		x += vx;
		y += vy;
		vx = 0;
		vy = 0;
	}
	
	public void applyMotion(int direction) {
		
		switch (direction) {
			case _RT:
				vx = speed;
				break;
			case _DR:
				vx = speed;
				vy = speed;
				break;
			case _DN:
				vy = speed;
				break;
			case _DL:
				vx = -speed;
				vy = speed;
				break;
			case _LT:
				vx = -speed;
				break;
			case _UL:
				vx = -speed;
				vy = -speed;
				break;
			case _UP:
				vy = -speed;
				break;
			case _UR:
				vx = speed;
				vy = -speed;
				break;
		}
	}
	
	//add move + dir
	
	public void runRT() {
		direction = _RT;
		vx = speed;
		updateState(Status.RUNNING);
	}
	
	public void runDR() {
		direction = _DR;
		vx = speed;
		vy = speed;
		updateState(Status.RUNNING);
	}
	
	public void runDN() {
		direction = _DN;
		vy = speed;
		updateState(Status.RUNNING);
	}
	
	public void runDL() {
		direction = _DL;
		vx = -speed;
		vy = speed;
		updateState(Status.RUNNING);
	}
	
	public void runLT() {
		direction = _LT;
		vx = -speed;
		updateState(Status.RUNNING);
	}
	
	public void runUL() {
		direction = _UL;
		vx = -speed;
		vy = -speed;
		updateState(Status.RUNNING);
	}
	
	public void runUP() {
		direction = _UP;
		vy = -speed;
		updateState(Status.RUNNING);
	}
	
	public void runUR() {
		direction = _UR;
		vx = speed;
		vy = -speed;
		updateState(Status.RUNNING);
	}
	
	public void roll() {
		currentFrame = 0;
		updateState(Status.ROLLING);
	}
	
	public void runAttack() {
		currentFrame = 0;
		updateState(Status.RUN_ATTACK);
	}
	
	public void attack() {
		currentFrame = 0;
		switch (state) {
			case ATTACK1:
				updateState(Status.ATTACK2);
				break;
			case ATTACK2:
				updateState(Status.ATTACK3);
				break;
			default:
				updateState(Status.ATTACK1);
				break;
		}
	}
	
	public void push(Player p) {
		p.applyMotion(p.flippedDirection());
		p.move();
	}
	
	public void push(Enemy e) {
		e.applyMotion(e.flippedDirection());
		e.move();
	}
	
	public void hurtBoxRunAttack(double dmg) {
		switch(direction) {
			case _RT:
				setHurtBox(hitBox.x + hitBox.w, hitBox.y, (int)(hitBox.w * 1.5), hitBox.h, dmg);
				break;
			case _DR:
				setHurtBox(hitBox.x + hitBox.w / 4, hitBox.y + hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _DN:
				setHurtBox(hitBox.x, hitBox.y + hitBox.h, hitBox.w, hitBox.h / 2, 15);
				break;
			case _DL:
				setHurtBox(hitBox.x - hitBox.w * 3 / 4, hitBox.y + hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _LT:
				setHurtBox(hitBox.x - (int)(hitBox.w * 1.5), hitBox.y, (int)(hitBox.w * 1.5), hitBox.h, dmg);
				break;
			case _UL:
				setHurtBox(hitBox.x - hitBox.w * 3 / 4, hitBox.y - hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _UP:
				setHurtBox(hitBox.x - hitBox.w / 2, hitBox.y - hitBox.h / 2, hitBox.w * 2, hitBox.h / 2, dmg);
				break;
			case _UR:
				setHurtBox(hitBox.x + hitBox.w / 4, hitBox.y - hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
				
		}
	}
	
	public void hurtBoxAttack1(double dmg) {
		switch(direction) {
			case _RT:
				setHurtBox(hitBox.x + hitBox.w, hitBox.y, (int)(hitBox.w * 1.5), hitBox.h, dmg);
				break;
			case _DR:
				setHurtBox(hitBox.x + hitBox.w / 4, hitBox.y + hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _DN:
				setHurtBox(hitBox.x, hitBox.y + hitBox.h, hitBox.w, hitBox.h / 2, 15);
				break;
			case _DL:
				setHurtBox(hitBox.x - hitBox.w * 3 / 4, hitBox.y + hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _LT:
				setHurtBox(hitBox.x - (int)(hitBox.w * 1.5), hitBox.y, (int)(hitBox.w * 1.5), hitBox.h, dmg);
				break;
			case _UL:
				setHurtBox(hitBox.x - hitBox.w * 3 / 4, hitBox.y - hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _UP:
				setHurtBox(hitBox.x - hitBox.w / 2, hitBox.y - hitBox.h / 2, hitBox.w * 2, hitBox.h / 2, dmg);
				break;
			case _UR:
				setHurtBox(hitBox.x + hitBox.w / 4, hitBox.y - hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
				
		}
	}

	public void hurtBoxAttack2(double dmg) {
		switch(direction) {
			case _RT:
				setHurtBox(hitBox.x + hitBox.w, hitBox.y, (int)(hitBox.w * 1.5), hitBox.h, dmg);
				break;
			case _DR:
				setHurtBox(hitBox.x + hitBox.w / 4, hitBox.y + hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _DN:
				setHurtBox(hitBox.x, hitBox.y + hitBox.h, hitBox.w, hitBox.h / 2, 15);
				break;
			case _DL:
				setHurtBox(hitBox.x - hitBox.w * 3 / 4, hitBox.y + hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _LT:
				setHurtBox(hitBox.x - (int)(hitBox.w * 1.5), hitBox.y, (int)(hitBox.w * 1.5), hitBox.h, dmg);
				break;
			case _UL:
				setHurtBox(hitBox.x - hitBox.w * 3 / 4, hitBox.y - hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _UP:
				setHurtBox(hitBox.x - hitBox.w / 2, hitBox.y - hitBox.h / 2, hitBox.w * 2, hitBox.h / 2, dmg);
				break;
			case _UR:
				setHurtBox(hitBox.x + hitBox.w / 4, hitBox.y - hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
				
		}
	}
	
	public void hurtBoxAttack3(double dmg) {
		switch(direction) {
			case _RT:
				setHurtBox(hitBox.x + hitBox.w, hitBox.y + hitBox.h * 3 / 8 , (int)(hitBox.w * 2), hitBox.h / 2, dmg);
				break;
			case _DR:
				setHurtBox(hitBox.x + hitBox.w / 4, hitBox.y + hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _DN:
				setHurtBox(hitBox.x, hitBox.y + hitBox.h, hitBox.w, (int)(hitBox.h * 1.1), dmg);
				break;
			case _DL:
				setHurtBox(hitBox.x - hitBox.w * 3 / 4, hitBox.y + hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _LT:
				setHurtBox(hitBox.x - (int)(hitBox.w * 2), hitBox.y + hitBox.h * 3 / 8, (int)(hitBox.w * 2), hitBox.h / 2, dmg);
				break;
			case _UL:
				setHurtBox(hitBox.x - hitBox.w * 3 / 4, hitBox.y - hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
			case _UP:
				setHurtBox(hitBox.x , hitBox.y - (int)(hitBox.h * 1.1), hitBox.w, (int)(hitBox.h * 1.1), dmg);
				break;
			case _UR:
				setHurtBox(hitBox.x + hitBox.w / 4, hitBox.y - hitBox.h / 2, (int)(hitBox.w * 2), hitBox.h, dmg);
				break;
				
		}
	}
	
	public void spawnLoop() {
		currentFrame = 0;
		updateState(Status.SPAWN2);
	}
	
	public void setTarget(Character entity) {
		target = entity;
	}
	
	public void face(Character entity) {
		if (entity.feet.x > feet.x + feet.w) {
			direction = _RT;
		}
		if (entity.feet.x + entity.feet.w < feet.x) {
			direction = _LT;
		}
		if (entity.feet.y + entity.feet.h < feet.y) {
			direction = _UP;
		}
		if (entity.feet.y > feet.y + feet.h) {
			direction = _DN;
		}
		if (entity.feet.y + entity.feet.h < feet.y && entity.feet.x > feet.x + feet.w ) {
			direction = _UR;
		}
		if (entity.feet.y + entity.feet.h < feet.y && entity.feet.x + entity.feet.w < feet.x) {
			direction = _UL;
		}
		if (entity.feet.y > feet.y + feet.h && entity.feet.x > feet.x + feet.w ) {
			direction = _DR;
		}
		if (entity.feet.y > feet.y + feet.h && entity.feet.x + entity.feet.w < feet.x) {
			direction = _DL;
		}
		
	}
	
	public boolean inRangeOf(Character entity, int distance) {
		return ((entity.feet.x <= feet.x + feet.w + distance) &&
				(entity.feet.x + entity.feet.w  + distance >= feet.x) &&
				(entity.feet.y + entity.feet.h + distance >= feet.y) &&
				(entity.feet.y <= feet.y + feet.h + distance));
	}
	
	public void update() {
		super.update();
		setFeet();
		switch (state) {
			case SPAWN:
				updateState(Status.SPAWN);
				removeHitBox();
				animate(3);
				if (currentFrame == durration) {
					//spawnLoop();
					currentFrame = 0;
					updateState(Status.IDLE);
					hittable = true;
					//reset after done
				}
				break;
				
			case SPAWN2:
				updateState(Status.SPAWN2);
				removeHitBox();
				animate(1);
				if (currentFrame == durration) {
					//spawnLoop();
					updateState(Status.IDLE);
					//reset after done
				}
				break;
				
			case DIE:
				animate(2);
				if (currentFrame == durration - 1) {
					updateState(Status.DEAD);
					//reset after done
				}
				break;
				
			case DEAD:
				removeFeet();
				canvas.signalDeath();
				break;
				
			case ATTACK1:
				animate(2);
				setHitBox();
				if (currentFrame >= durration / 2) {
					hurtBoxAttack1(multiplier);
				}
				if (currentFrame >= durration * 2 / 3) {
					removeHurtBox();
				}
				if (currentFrame == durration) {
					
					updateState(Status.ATTACK2);
					attack();
				}
				break;
				
			case ATTACK2:
				animate(2);
				setHitBox();
				if (currentFrame >= durration / 2) {
					hurtBoxAttack2(multiplier);
				}
				if (currentFrame >= durration * 2 / 3) {
					removeHurtBox();
				}
				if (currentFrame == durration) {
					updateState(Status.ATTACK3);
					attack();
				}
				break;
				
			case ATTACK3:
				animate(4);
				setHitBox();
				if (currentFrame >= durration / 2) {
					hurtBoxAttack3(multiplier * 2);
				}
				if (currentFrame >= durration * 2 / 3) {
					removeHurtBox();
				}
				if (currentFrame == durration) {
					updateState(Status.IDLE);
				}
				break;
				
			case DAMAGED:
				animate(2);
				setHitBox();
				hittable = false;
				if (currentFrame == durration * (3/4)) {
					hittable = true;
				}
				if (currentFrame == durration) {
					updateState(Status.IDLE);
				}
				break;
				
			default:
				face(target);
				if (!inRangeOf(target, 40) && (state != Status.SPAWN || state != Status.SPAWN2)) {
					updateState(Status.RUNNING);
					applyMotion(direction);
					animate(4);
					move();
				}
				else {
					updateState(Status.ATTACK1);
					attack();
				}
				setHitBox();
				break;
		}
		
	}
	
	public void drawSelf(Graphics2D g) {
		g.drawString("HP: " + (int)health, feet.x + 20, feet.y + feet.h + 60);
		switch (state) {
			case SPAWN:
				g.drawImage(getSprite(Status.SPAWN), x, y, w, h, null);
				break;
			case SPAWN2:
				g.drawImage(getSprite(Status.SPAWN2), x, y, w, h, null);
				break;
			case RUNNING:
				g.drawImage(getSprite(Status.RUNNING), x, y, w, h, null);
				updateState(Status.IDLE);
				break;
			case ROLLING:
				g.drawImage(getSprite(Status.ROLLING), x, y, w, h, null);
				break;
			case RUN_ATTACK:
				g.drawImage(getSprite(Status.RUN_ATTACK), x, y, w, h, null);
				break;
			case ATTACK1:
				g.drawImage(getSprite(Status.ATTACK1), x, y, w, h, null);
				break;
			case ATTACK2:
				g.drawImage(getSprite(Status.ATTACK2), x, y, w, h, null);
				break;
			case ATTACK3:
				g.drawImage(getSprite(Status.ATTACK3), x, y, w, h, null);
				break;
			case DAMAGED:
				g.drawImage(getSprite(Status.DAMAGED), x, y, w, h, null);
				break;
			case DIE:
				g.drawImage(getSprite(Status.DIE), x, y, w, h, null);
				break;
			case DEAD:
				g.drawImage(getDeathSprite(), x, y, w, h, null);
				break;
			default:
				g.drawImage(getSprite(Status.IDLE), x, y, w, h, null);
				break;
		}
	}
}
