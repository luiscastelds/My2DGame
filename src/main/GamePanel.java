package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Player;

public class GamePanel extends JPanel implements Runnable {
	
	// SCREEN SETTINGS (Like a game screen)
	final int originalTileSize = 16; // 16x16 tile
	final int scale = 3;
	
	public int tileSize = originalTileSize * scale; // 16x3(scale) = 48 x 48 tile
	final int maxScreenCol = 16;
	final int maxScreenRow = 12;
	final int screenWidth = tileSize * maxScreenCol; // 16 x 48 = 768 pixels
	final int screenHeight = tileSize * maxScreenRow; // 12 x 48 = 576 pixels
	
	int FPS = 60;
	
	
	KeyHandler keyH = new KeyHandler();
	Thread gameThread; //for refreshing the screen
	Player player = new Player(this, keyH);
	
	//set players default position
	int playerX = 100;
	int playerY = 100;
	int playerSpeed = 4;
	
	
	
	public GamePanel () {
		
		this.setPreferredSize(new Dimension (screenWidth, screenHeight));
		this.setBackground(Color.black); //hmmm
		this.setDoubleBuffered(true);
		this.addKeyListener(keyH);//recognize input
		this.setFocusable(true);
		
	}
	
	public void startGameThread() {
		
		gameThread = new Thread(this); //pass GamePanel class to thread
		gameThread.start();
		
		
	}


	@Override
	/*
	 * public void run() {
	 * 
	 * double drawInterval = 1000000000 / FPS; //0.0166666 seconds double
	 * nextDrawTime = System.nanoTime() + drawInterval;
	 * 
	 * 
	 * //GAME LOOP HERE while(gameThread != null) {
	 * 
	 * 
	 * //1 update: information such as character positions update();
	 * 
	 * 
	 * //2 draw: draw the screen with the updated information repaint(); //note
	 * repaint not paintComponent
	 * 
	 * 
	 * try { double remainingTime = nextDrawTime - System.nanoTime(); remainingTime
	 * = remainingTime / 1000000;
	 * 
	 * if (remainingTime < 0) { remainingTime = 0; }
	 * 
	 * Thread.sleep((long) remainingTime);
	 * 
	 * nextDrawTime += drawInterval;
	 * 
	 * } catch (InterruptedException e) { // TODO Auto-generated catch block
	 * e.printStackTrace(); }
	 * 
	 * }
	 * 
	 * }
	 */
	
	public void run() {
		
		double drawInterval = 1000000000/FPS;
		double delta = 0;
		long lastTime = System.nanoTime();
		long currentTime;
		long timer = 0;
		int drawCount = 0;
		
		while(gameThread != null) {
			currentTime = System.nanoTime();
			delta += (currentTime - lastTime) / drawInterval;
			timer += (currentTime - lastTime);
			lastTime = currentTime;
			
			if (delta >= 1) {
				update();
				repaint();
				delta--;
				drawCount++;
				
			}
			
			if (timer >= 1000000000) {
				System.out.println("FPS: " + drawCount);
				drawCount = 0;
				timer = 0;
				
			}
			
		}
		
	}
	
	public void update() {
		
		player.update();
		
	}
	
	public void paintComponent(Graphics g) {
		
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D)g;
		
		player.draw(g2);
		
		g2.dispose();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
