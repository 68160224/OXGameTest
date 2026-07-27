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
    
    //turn test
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
    
    //edit table
    @Test
    public void editTable_OneOneCanEdit_shouldReturnTableHaveRowOneColOne() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 1 - 1;
        
        String[][] expected = {{"O", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_OneOneCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"O", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 1 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_OneTwoCanEdit_shouldReturnTableHaveRowOneColTwo() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 2 - 1;
        
        String[][] expected = {{"-", "O", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_OneTwoCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "O", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 2 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_OneThreeCanEdit_shouldReturnTableHaveRowOneColThree() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 3 - 1;
        
        String[][] expected = {{"-", "-", "O"}, {"-", "-", "-"}, {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_OneThreeCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "O"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 3 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoOneCanEdit_shouldReturnTableHaveRowTwoColOne() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 1 - 1;
        
        String[][] expected = {{"-", "-", "-"}, {"O", "-", "-"}, {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoOneCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"O", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 1 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoTwoCanEdit_shouldReturnTableHaveRowTwoColTwo() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 2 - 1;
        
        String[][] expected = {{"-", "-", "-"}, {"-", "O", "-"}, {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoTwoCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "O", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 2 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoThreeCanEdit_shouldReturnTableHaveRowTwoColThree() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 3 - 1;
        
        String[][] expected = {{"-", "-", "-"}, {"-", "-", "O"}, {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoThreeCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "O"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 3 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeOneCanEdit_shouldReturnTableHaveRowThreeColOne() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 1 - 1;
        
        String[][] expected = {{"-", "-", "-"}, {"-", "-", "-"}, {"O", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeOneCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"O", "-", "-"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 1 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeTwoCanEdit_shouldReturnTableHaveRowThreeColTwo() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 2 - 1;
        
        String[][] expected = {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "O", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeTwoCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "O", "-"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 2 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeThreeCanEdit_shouldReturnTableHaveRowThreeColThree() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "-"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 3 - 1;
        
        String[][] expected = {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "O"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeTreeCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, {"-", "-", "-"}, {"-", "-", "O"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 3 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
}
