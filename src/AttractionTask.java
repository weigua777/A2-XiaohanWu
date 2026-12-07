/**
 * Runs a fixed number of cycles for one attraction on a worker thread.
 * <p>
 * The task implements {@link Runnable} so that it can be handed to an
 * {@link java.util.concurrent.ExecutorService}. After every cycle it adds the
 * number of visitors served to the park-wide total, which is a shared value
 * updated safely by {@link ThemePark#addServedCount(int)}.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public class AttractionTask implements Runnable {

    /** The attraction this task operates. */
    private final Attraction attraction;

    /** The park that keeps the shared served total. */
    private final ThemePark park;

    /** The number of cycles this task should run. */
    private final int cycles;

    /** The pause between cycles, so that concurrent runs can interleave. */
    private final long delayMillis;

    /**
     * Creates a task for one attraction.
     *
     * @param attraction  the attraction to operate
     * @param park        the park holding the shared total
     * @param cycles      the number of cycles to run
     * @param delayMillis the pause between cycles in milliseconds
     * @throws IllegalArgumentException if an argument is invalid
     */
    public AttractionTask(Attraction attraction, ThemePark park, int cycles,
            long delayMillis) {
        if (attraction == null) {
            throw new IllegalArgumentException(
                    "Attraction cannot be null.");
        }
        if (park == null) {
            throw new IllegalArgumentException(
                    "Park cannot be null.");
        }
        if (cycles < 0) {
            throw new IllegalArgumentException(
                    "Cycles cannot be negative.");
        }
        if (delayMillis < 0) {
            throw new IllegalArgumentException(
                    "Delay cannot be negative.");
        }
        this.attraction = attraction;
        this.park = park;
        this.cycles = cycles;
        this.delayMillis = delayMillis;
    }

    /**
     * Runs the requested number of cycles and updates the shared total.
     */
    @Override
    public void run() {
        for (int i = 0; i < cycles; i++) {
            int served = attraction.runCycle();
            park.addServedCount(served);

            try {
                Thread.sleep(delayMillis);
            } catch (InterruptedException exception) {
                System.out.println("The task for " + attraction.getName()
                        + " was interrupted.");
                return;
            }
        }
    }
}
