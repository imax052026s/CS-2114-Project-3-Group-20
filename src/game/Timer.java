package game;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


/**
 * Handles the countdown timer for each day.
 * 
 * @author Group 20
 * @version 2026.12.01
 */
public class Timer 
{
    private ScheduledExecutorService timer;
    private int timeRemaining;
    private boolean timeUp;

    public Timer(int seconds)
    {
        timeRemaining = seconds;
        timeUp = false;
    }

    public void start()
    {
        timer = Executors.newSingleThreadScheduledExecutor();

        timer.scheduleAtFixedRate(() -> 
        {
            if (timeRemaining > 0) 
            {
                timeRemaining--;

                int minutes = timeRemaining / 60;
                int seconds = timeRemaining % 60;

                System.out.printf("\rTime Remaining: %02d:%02d", minutes, seconds);
                System.out.flush();
            } 
            else 
            {
                timeUp = true;
                System.out.println("\nTime is up!");
                stop();
            }
        }, 1, 1, TimeUnit.SECONDS);
    }

    public void stop()
    {
        if (timer != null)
        {
            timer.shutdownNow();
        }
    }

    public int getTimeRemaining()
    {
        return timeRemaining;
    }

    public boolean isTimeUp()
    {
        return timeUp;
    }
}
