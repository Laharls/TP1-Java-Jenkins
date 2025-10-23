package edu.tp1.simple;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class RectangleTest {
    @Test
    void shouldRejectNegative(){
        Exception exception = assertThrows(IllegalArgumentException.class, () ->{
            new Rectangle(-1,2);
        });

        Exception exception2 = assertThrows(IllegalArgumentException.class, () ->{
            new Rectangle(2,-1);
        });
    }

    @Test
    void area_and_perimeter_should_be_correct(){
        Rectangle rect = new Rectangle(3,4);
        assertEquals(12, rect.area());
        assertEquals(14, rect.perimeter());
    }

    @Test
    void scale_negative_should_throw(){
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Rectangle rect = new Rectangle(3,4);
            rect.scale(-0.1);
        });
    }
}
