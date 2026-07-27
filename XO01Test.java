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
    
    //canEdit test
    @Test
    public void canEdit_zeroZeroCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 0;
        int col = 0;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_zeroZeroCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 0;
        int col = 0;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_zeroOneCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 0;
        int col = 1;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_zeroOneCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "O", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 0;
        int col = 1;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_zeroTwoCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 0;
        int col = 2;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_zeroTwoCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "O"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 0;
        int col = 2;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_oneZeroCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 1;
        int col = 0;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_oneZeroCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 1;
        int col = 0;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_oneOneCanChoose_shouldReturnTrue() {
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
    public void canEdit_oneOneCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "X", "-"}, 
                            {"-", "-", "-"}};
        int row = 1;
        int col = 1;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_oneTwoCanChoose_shouldReturnTrue() {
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
    public void canEdit_oneTwoCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "-", "X"}, 
                            {"-", "-", "-"}};
        int row = 1;
        int col = 2;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_twoZeroCanChoose_shouldReturnTrue() {
        String[][] table = {{"-", "-", "-"}, 
                            {"-", "-", "-"}, 
                            {"-", "-", "-"}};
        int row = 2;
        int col = 0;
        
        boolean expected = true;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_twoZeroCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "-", "-"}, 
                            {"X", "-", "-"}};
        int row = 2;
        int col = 0;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_twoOneCanChoose_shouldReturnTrue() {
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
    public void canEdit_twoOneCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "-", "-"}, 
                            {"X", "O", "-"}};
        int row = 2;
        int col = 1;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void canEdit_twoTwoCanChoose_shouldReturnTrue() {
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
    public void canEdit_twoTwoCantChoose_shouldReturnTrue() {
        String[][] table = {{"X", "-", "-"}, 
                            {"O", "-", "-"}, 
                            {"X", "-", "O"}};
        int row = 2;
        int col = 2;
        
        boolean expected = false;
        
        boolean actual = XO01.canEdit(table, row, col);
        
        assertEquals(expected, actual);
    }
    
    
}
