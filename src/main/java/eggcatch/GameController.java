package eggcatch;

/**
 * @author marilounanderson on 13/10/2025
 */

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;

import java.util.Random;

public class GameController {

    @FXML
    private AnchorPane gamePane;
    @FXML
    private ImageView basket;
    @FXML
    private ImageView egg;
    @FXML
    private Label scoreLabel;
    @FXML
    private Label timerLabel;
    @FXML
    private Button startButton;

    private int score = 0;
    private double eggSpeed = 3;
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean gameRunning = false;

    private long startTime;
    private final int GAME_DURATION = 30; // seconds
    private final Random random = new Random();

    private AnimationTimer gameLoop;

    @FXML
    public void initialize() {
        // Defer keyboard setup until the scene is ready
        gamePane.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                setupKeyboard();
            }
        });

        setupGameLoop();
    }

    private void setupKeyboard() {
        gamePane.setOnKeyPressed(e -> {
            if (!gameRunning) return;
            if (e.getCode() == KeyCode.LEFT) leftPressed = true;
            if (e.getCode() == KeyCode.RIGHT) rightPressed = true;
        });

        gamePane.setOnKeyReleased(e -> {
            if (!gameRunning) return;
            if (e.getCode() == KeyCode.LEFT) leftPressed = false;
            if (e.getCode() == KeyCode.RIGHT) rightPressed = false;
        });

        gamePane.setFocusTraversable(true);
        gamePane.requestFocus();
    }

    private void setupGameLoop() {
        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (gameRunning) {
                    updateBasket();
                    updateEgg();
                    updateTimer();
                }
            }
        };
        gameLoop.start();
    }

    @FXML
    private void handleStartButton() {
        // Use Platform.runLater to ensure layout pass has occurred
        Platform.runLater(() -> {
            resetGame();
            resetEggPosition();
            gameRunning = true;
            startButton.setDisable(true);
            gamePane.requestFocus();
        });
    }

    private void resetGame() {
        score = 0;
        eggSpeed = 3;
        scoreLabel.setText("Score: 0");
        timerLabel.setText("Time: " + GAME_DURATION);
        startTime = System.currentTimeMillis();
        leftPressed = false;
        rightPressed = false;
    }

    private void updateBasket() {
        double moveAmount = 5;
        if (leftPressed && basket.getLayoutX() > 0) {
            basket.setLayoutX(basket.getLayoutX() - moveAmount);
        }
        if (rightPressed && basket.getLayoutX() + basket.getFitWidth() < gamePane.getWidth()) {
            basket.setLayoutX(basket.getLayoutX() + moveAmount);
        }
    }

    private void updateEgg() {
        egg.setLayoutY(egg.getLayoutY() + eggSpeed);

        // Check for catching
        if (egg.getBoundsInParent().intersects(basket.getBoundsInParent())) {
            score++;
            scoreLabel.setText("Score: " + score);
            resetEggPosition();
        }

        // Missed egg
        if (egg.getLayoutY() > gamePane.getHeight()) {
            resetEggPosition();
        }
    }

    private void resetEggPosition() {
        if (gamePane == null) return; // extra safety guard

        double paneWidth = gamePane.getWidth();
        double eggWidth = egg.getFitWidth();
        if (paneWidth <= 0) return; // not yet laid out

        double x = random.nextDouble() * (paneWidth - eggWidth);
        egg.setLayoutX(x);
        egg.setLayoutY(0);
    }

    private void updateTimer() {
        long elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000;
        long remaining = GAME_DURATION - elapsedSeconds;

        if (remaining <= 0) {
            endGame();
        } else {
            timerLabel.setText("Time: " + remaining);
        }
    }

    private void endGame() {
        gameRunning = false;
        timerLabel.setText("Time: 0");
        scoreLabel.setText("Game Over! Final Score: " + score);
        startButton.setDisable(false);
    }
}
