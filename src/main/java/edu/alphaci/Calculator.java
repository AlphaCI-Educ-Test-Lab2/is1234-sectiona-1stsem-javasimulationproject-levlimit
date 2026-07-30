package edu.alphaci;

/**
 * A mini calculator: four arithmetic operations, no state and no printing.
 *
 * <p>Keeping every method pure is deliberate. The pipeline runs {@code mvn verify}
 * and reads the JaCoCo report, so any line that cannot be reached from a test
 * costs coverage. A console loop reading {@code System.in} would be exactly that
 * kind of line.
 */
public class Calculator {

    /** Adds two integers. */
    public int add(int a, int b) {
        return toInt((long) a + b);
    }

    /** Subtracts {@code b} from {@code a}. */
    public int subtract(int a, int b) {
        return toInt((long) a - b);
    }

    /** Multiplies two integers. */
    public int multiply(int a, int b) {
        return toInt((long) a * b);
    }

    /**
     * Divides {@code a} by {@code b} as real numbers rather than as integers, so
     * {@code divide(1, 2)} is {@code 0.5} and not {@code 0}. The cast happens on
     * the left operand before the division, which is what forces floating-point
     * arithmetic instead of truncating integer division.
     *
     * @throws IllegalArgumentException if {@code b} is zero
     */
    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    /**
     * Narrows the exact {@code long} result of an integer operation back down to
     * an {@code int}. Every one of {@link #add}, {@link #subtract} and
     * {@link #multiply} funnels through here, so this is the single place where
     * this calculator decides what happens when a result will not fit in 32 bits.
     *
     * <p>The current cast silently wraps: {@code add(Integer.MAX_VALUE, 1)}
     * returns {@code Integer.MIN_VALUE}. That is byte-for-byte what the plain
     * {@code a + b} operator does, so it is the honest default.
     *
     * <p>The alternative is to detect the overflow and throw, which surfaces the
     * bug where it happens instead of letting a wrapped negative number travel
     * downstream as though it were a valid total. Whichever policy this method
     * implements should be pinned by a test, because it is a behaviour callers
     * will depend on.
     */
    private int toInt(long exactResult) {
        return (int) exactResult;
    }
}
