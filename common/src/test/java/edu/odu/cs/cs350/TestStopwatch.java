package edu.odu.cs.cs350;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestStopwatch {

    @Test
    void elapsedSecondsIsNonNegativeAfterStart() {
        Stopwatch timer = new Stopwatch();
        timer.start();

        double elapsed = timer.elapsedSeconds();

        assertTrue(elapsed >= 0.0,
                "Elapsed seconds should be non-negative after start()");
    }

    @Test
    void elapsedMillisecondsIsNonNegativeAfterStart() {
        Stopwatch timer = new Stopwatch();
        timer.start();

        long elapsedMs = timer.elapsedMilliseconds();

        assertTrue(elapsedMs >= 0,
                "Elapsed milliseconds should be non-negative after start()");
    }

      @Test
    void elapsedTimeIncreasesOverTime() throws InterruptedException {
        Stopwatch timer = new Stopwatch();
        timer.start();

        double t1 = timer.elapsedSeconds();
        Thread.sleep(10); // 10 ms pause
        double t2 = timer.elapsedSeconds();

        assertTrue(t2 >= t1,
                "Elapsed time should be t2 >= t1");
    }
}