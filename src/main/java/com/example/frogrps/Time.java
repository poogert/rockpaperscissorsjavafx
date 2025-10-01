package com.example.frogrps;
import javafx.animation.AnimationTimer;
import javafx.scene.control.Button;

public class Time {

    double x;
    double y;

    Button button;

    double xSpeed = 100;



    public Time (Button button) {
        this.button = button;
        AnimationTimer timer = new AnimationTimer() {

            private long lastUpdate = 0;

            @Override
            public void handle(long now) {
                if (lastUpdate > 0) {
                    double deltaTime = (now - lastUpdate) / 1_000_000_000.0; // Convert from nanoseconds to seconds
                    update(deltaTime);
                }
                lastUpdate = now;
            }

        };

        timer.start();

    }

    private void update(double deltaTime) {
        double dx = xSpeed * deltaTime;
        button.setTranslateX(button.getTranslateX() + dx);

        // Reset position when it moves off screen
        if (button.getTranslateX() > 400) {
            button.setTranslateX(0);
        }
    }


}
