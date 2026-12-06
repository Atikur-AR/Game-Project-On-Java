package Game_Project.utils;

import java.awt.Image;

public class Animation {

    private Image[] frames;

    private int currentFrame;

    private long frameDuration;
    private long elapsedTime;

    public Animation(Image[] frames, long frameDuration) {

        this.frames = frames;
        this.frameDuration = frameDuration;

        currentFrame = 0;
        elapsedTime = 0;
    }

    public void update(long deltaTime) {

        if (frames == null || frames.length <= 1) {
            return;
        }

        elapsedTime += deltaTime;

        if (elapsedTime >= frameDuration) {

            currentFrame++;

            if (currentFrame >= frames.length) {
                currentFrame = 0;
            }

            elapsedTime -= frameDuration;
        }
    }

    public Image getCurrentFrame() {
        return frames[currentFrame];
    }

    public void reset() {

        currentFrame = 0;
        elapsedTime = 0;
    }
}
