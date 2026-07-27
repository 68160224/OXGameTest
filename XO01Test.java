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
    public void can_oneoneCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 1;
        int col = 1;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_oneoneCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 1;
        int col = 1;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_onetwoCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 1;
        int col = 2;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_onetwoCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "O", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 1;
        int col = 2;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_onethreeCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 1;
        int col = 3;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_onethreeCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "O"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 1;
        int col = 3;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_twooneCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 2;
        int col = 1;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_twooneCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 2;
        int col = 1;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_twotwoCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 2;
        int col = 2;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_twotwoCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "X", "-"}, 
                            {"-", "-", "-"}};
        int row = 2;
        int col = 2;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_twothreeCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 2;
        int col = 3;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_twothreeCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "-", "X"}, 
                            {"-", "-", "-"}};
        int row = 2;
        int col = 3;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_threeoneCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 3;
        int col = 1;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_threeoneCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "-", "-"}, 
                            {"X", "-", "-"}};
        int row = 3;
        int col = 1;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_threetwoCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 3;
        int col = 2;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_threetwoCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "-", "-"}, 
                            {"X", "O", "-"}};
        int row = 3;
        int col = 2;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_threethreeCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 3;
        int col = 3;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void can_threethreeCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "-", "-"}, 
                            {"X", "-", "O"}};
        int row = 3;
        int col = 3;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
}
