public class PongBall
{
    private int x; 
    private int y; 
    private int xVelocity; 
    private int yVelocity;

    public PongBall(int initx, int inity, int initXVel, int initYVel){
    	x = initx; 
    	y = inity; 
    	xVelocity = initXVel; 
    	yVelocity = initYVel; 
    }

    public void bounceX(){
    	xVelocity *= -1;
    }

    public void bounceY(){
    	yVelocity *= -1;
    }

   public int getX(){
   	return x; 
   }

   public int getY(){
   	return y; 
   }

   public void move(){
   	x += xVelocity; 
   	y += yVelocity; 
   }
}