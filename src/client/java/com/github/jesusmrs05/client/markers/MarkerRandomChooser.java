package com.github.jesusmrs05.client.markers;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class MarkerRandomChooser {

    private MarkerRandomChooser() {
    }

    public static Marker choose(
            List<Marker> markers
    ) {
        if (markers == null || markers.isEmpty()) {
            return null;
        }

        return markers.get(
                ThreadLocalRandom.current().nextInt(
                        markers.size()
                )
        );
    }
}
