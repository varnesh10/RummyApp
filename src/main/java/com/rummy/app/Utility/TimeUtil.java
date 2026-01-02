package com.rummy.app.Utility;

import java.time.Duration;
import java.time.Instant;

public final class TimeUtil {

    // Prevent instantiation
    private TimeUtil() {}

    /**
     * Returns true if the given disconnect time
     * has exceeded the allowed rejoin timeout.
     */
    public static boolean isRejoinExpired(
            Instant disconnectTime,
            long timeoutSeconds
    	    ) {
    	        if (disconnectTime == null) {
    	            return false;
    	        }

    	        Instant now = Instant.now();
    	        return Duration.between(disconnectTime, now)
    	                       .getSeconds() >= timeoutSeconds;
    	    }

    	    /**
    	     * Returns remaining seconds before timeout expires.
    	     * If already expired, returns 0.
    	     */
    public static long remainingRejoinTime(
            Instant disconnectTime,
            long timeoutSeconds
    ) {
        if (disconnectTime == null) {
            return timeoutSeconds;
        }

        long elapsed = Duration.between(disconnectTime, Instant.now())
                               .getSeconds();

        long remaining = timeoutSeconds - elapsed;
        return Math.max(remaining, 0);
    }
    /**
     * Utility for logging/debugging
     * Example output: "Disconnected 12s ago"
     */
    public static String humanReadableSince(Instant time) {
        if (time == null) {
            return "N/A";
        }

        long seconds = Duration.between(time, Instant.now()).getSeconds();

        if (seconds < 60) {
            return seconds + "s ago";
        }
        if (seconds < 3600) {
            return (seconds / 60) + "m ago";
        }
        return (seconds / 3600) + "h ago";
    }
}