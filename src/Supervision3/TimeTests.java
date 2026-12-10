package Supervision3;

import java.beans.Transient;

public class TimeTests {
    @Test
    void rejectsMinsOver60() {
        assertThrows(IllegalArgumentException.class, minutes("90m"));
    }

    @Test
    void rejectsEmpty() {
        assertThrows(IllegalArgumentException.class, minutes(""));
    }

    @Test
    void rejectsNull() {
        assertThrows(IllegalArgumentException.class, minutes(null));
    }

    @Test
    void rejectsHoursAfterMins() {
        assertThrows(IllegalArgumentException.class, minutes("90m6h"));
    }

    @Test
    void rejectsSpaces() {
        assertThrows(IllegalArgumentException.class, minutes("5h 90m"));
    }

    @Test
    void acceptsValidInput() {
        assetEquals(68, minutes("1h8m"));
    }
}
