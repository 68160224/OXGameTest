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
    public void canEdit_oneoneCanChoose_shouldReturnTrue() {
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
    public void canEdit_oneoneCantChoose_shouldReturnTrue() {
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
    public void canEdit_onetwoCanChoose_shouldReturnTrue() {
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
    public void canEdit_onetwoCantChoose_shouldReturnTrue() {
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
    public void canEdit_onethreeCanChoose_shouldReturnTrue() {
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
    public void canEdit_onethreeCantChoose_shouldReturnTrue() {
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
    public void canEdit_twooneCanChoose_shouldReturnTrue() {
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
    public void canEdit_twooneCantChoose_shouldReturnTrue() {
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
    public void canEdit_twotwoCanChoose_shouldReturnTrue() {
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
    public void canEdit_twotwoCantChoose_shouldReturnTrue() {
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
    public void canEdit_twothreeCanChoose_shouldReturnTrue() {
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
    public void canEdit_twothreeCantChoose_shouldReturnTrue() {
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
    public void canEdit_threeoneCanChoose_shouldReturnTrue() {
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
    public void canEdit_threeoneCantChoose_shouldReturnTrue() {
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
    public void canEdit_threetwoCanChoose_shouldReturnTrue() {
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
    public void canEdit_threetwoCantChoose_shouldReturnTrue() {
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
    public void canEdit_threethreeCanChoose_shouldReturnTrue() {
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
    public void canEdit_threethreeCantChoose_shouldReturnTrue() {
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
