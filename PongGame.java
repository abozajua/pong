package pong;

import cs15.prj.pongSupport.CS15PongGameSupport;
import cs15.prj.pongSupport.CS15Paddle;
import cs15.prj.pongSupport.CS15Ball;

/**
 * This is the PongGame class. You should read the JavaDocs for this class, before
 * coding here.
 *
 * Remember to use the support methods for this class, which you can find in
 * the Javadocs.
 */
public class PongGame extends CS15PongGameSupport {
    private CS15Paddle rightPaddle;
    private CS15Paddle leftPaddle;
    private CS15Ball ball;
    private int leftScore;
    private int rightScore;

    /**
     * The constructor of the PongGame. All the instance variables are
     * initialized here.
     */
    public PongGame() {
        super();
        // Don't remove the line above!

        this.rightPaddle = new CS15Paddle(false);
        this.leftPaddle = new CS15Paddle(true);
        this.ball = new CS15Ball(true);
        this.leftScore = 0;
        this.rightScore = 0;
    }

    /**
     * This method is called automatically when the "w" key is pressed and
     * triggers the left paddle to move up.
     */
    @Override
    public void onWPressed() {
        this.leftPaddle.moveUp();
    }

    /**
     * This method is called automatically when the "s" key is pressed and
     * triggers the left paddle to move down.
     */
    @Override
    public void onSPressed() {
        this.leftPaddle.moveDown();
    }

    /**
     * This method is called automatically when the "up" key is pressed and
     * triggers the right paddle to move up.
     */
    @Override
    public void onUpPressed() {
        this.rightPaddle.moveUp();
    }

    /**
     * This method is called automatically when the "down" key is pressed and
     * triggers the right paddle to move down.
     */
    @Override
    public void onDownPressed() {
        this.rightPaddle.moveDown();
    }

    /**
     * This method is called each second to update the ball's position
     * and make each of the paddles check collisions with the ball,
     * so it rebounds on contact.
     */
    @Override
    public void eachSecond() {
        this.ball.updatePosition();
        this.leftPaddle.checkCollision(ball);
        this.rightPaddle.checkCollision(ball);
    }

    /**
     * This method is called automatically when the ball leaves the screen from the left.
     * It updates the right score label to add one point, creates a new ball that
     * moves from the right, and checks if a player has won.
     */
    @Override
    public void ballOffScreenLeft() {
        rightScore = ++rightScore;
        this.newRound(false);
    }

    /**
     *  This method is called automatically when the ball leaves the screen from the right.
     *  It updates the left score label to add one point, creates a new ball that
     *  moves from the left, and checks if a player has won.
     */
    @Override
    public void ballOffScreenRight() {
        leftScore = ++leftScore;
        this.newRound(true);
    }

    /**
     * This helper method factors out repeated lines of code for the ballOfScreen methods
     * and finish the game to start the next round
     */
    public void newRound(boolean startMovingLeft) {
        this.ball = new CS15Ball(startMovingLeft);
        this.updateScoreLabels(this.leftScore,this.rightScore);
        this.checkWinner(this.leftScore,this.rightScore);
    }

}
