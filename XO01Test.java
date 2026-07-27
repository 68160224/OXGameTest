/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package loop.xo01;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Windows
 */
public class XO01Test {
    
    @Test
    public void turn_roundEven_shouldReturnO() {
        XO01.round = 2;
        
        String expected = "O";
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void turn_roundOdd_shouldReturnX() {
        XO01.round = 3;
        
        String expected = "X";
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
}
