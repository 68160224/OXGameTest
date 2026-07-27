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
    public void turn_roundOne_shouldReturnX() {
        XO01.round = 1;
        
        String expected = "X";
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void turn_roundTwo_shouldReturnO() {
        XO01.round = 2;
        
        String expected = "O";
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void turn_roundThree_shouldReturnX() {
        XO01.round = 3;
        
        String expected = "X";
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
     @Test
    public void turn_roundFour_shouldReturnO() {
        XO01.round = 4;
        
        String expected = "O";
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void turn_roundFive_shouldReturnX() {
        XO01.round = 5;
        
        String expected = "X";
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
     @Test
    public void turn_roundSix_shouldReturnO() {
        XO01.round = 6;
        
        String expected = "O";
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void turn_roundSeven_shouldReturnX() {
        XO01.round = 7;
        
        String expected = "X";
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
     @Test
    public void turn_roundEight_shouldReturnO() {
        XO01.round = 8;
        
        String expected = "O";
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void turn_roundNine_shouldReturnNull() {
        XO01.round = 9;
        
        String expected = null;
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
     @Test
    public void turn_roundTen_shouldReturnNull() {
        XO01.round = 10;
        
        String expected = null;
        
        String actual = XO01.turn();
        
        assertEquals(expected, actual);
    }
    
    //edit table
    @Test
    public void editTable_OneOneCanEdit_shouldReturnTableHaveOInRowOneColOne() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 1 - 1;
        
        String[][] expected = {{"O", "-", "-"}, 
                               {"-", "-", "-"}, 
                               {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_OneOneCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"O", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 1 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_OneTwoCanEdit_shouldReturnTableHaveOInRowOneColTwo() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 2 - 1;
        
        String[][] expected = {{"-", "O", "-"}, 
                               {"-", "-", "-"}, 
                               {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_OneTwoCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "O", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 2 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_OneThreeCanEdit_shouldReturnTableHaveOInRowOneColThree() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 3 - 1;
        
        String[][] expected = {{"-", "-", "O"}, 
                               {"-", "-", "-"}, 
                               {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_OneThreeCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "O"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 1 - 1;
        int col = 3 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoOneCanEdit_shouldReturnTableHaveOInRowTwoColOne() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 1 - 1;
        
        String[][] expected = {{"-", "-", "-"}, 
                               {"O", "-", "-"}, 
                               {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoOneCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"O", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 1 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoTwoCanEdit_shouldReturnTableHaveOInRowTwoColTwo() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 2 - 1;
        
        String[][] expected = {{"-", "-", "-"}, 
                               {"-", "O", "-"}, 
                               {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoTwoCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "O", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 2 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoThreeCanEdit_shouldReturnTableHaveOInRowTwoColThree() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 3 - 1;
        
        String[][] expected = {{"-", "-", "-"}, 
                               {"-", "-", "O"}, 
                               {"-", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_TwoThreeCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "O"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 2 - 1;
        int col = 3 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeOneCanEdit_shouldReturnTableHaveOInRowThreeColOne() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 1 - 1;
        
        String[][] expected = {{"-", "-", "-"}, 
                               {"-", "-", "-"}, 
                               {"O", "-", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeOneCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"O", "-", "-"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 1 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeTwoCanEdit_shouldReturnTableHaveOInRowThreeColTwo() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 2 - 1;
        
        String[][] expected = {{"-", "-", "-"}, 
                               {"-", "-", "-"}, 
                               {"-", "O", "-"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeTwoCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "O", "-"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 2 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeThreeCanEdit_shouldReturnTableHaveOInRowThreeColThree() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "-"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 3 - 1;
        
        String[][] expected = {{"-", "-", "-"},
                               {"-", "-", "-"}, 
                               {"-", "-", "O"}};
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void editTable_ThreeThreeCantEdit_shouldReturnNull() {
        XO01.table = new String[][] {{"-", "-", "-"}, 
                                     {"-", "-", "-"}, 
                                     {"-", "-", "O"}};
        XO01.round = 0;
        int row = 3 - 1;
        int col = 3 - 1;
        
        String[][] expected = null;
        
        String[][] actual = XO01.editTable(row, col);
        
        assertArrayEquals(expected, actual);
    }
    
    //checkWin test
    @Test
    public void checkWin_HorizontalTopFilledO_shouldReturnTrue() {
        XO01.table = new String[][] {{"O", "O", "O"}, 
                                     {"X", "-", "-"}, 
                                     {"-", "X", "-"}};
        XO01.round = 4;
        
        boolean expected = true;
        
        boolean actual = XO01.checkWin();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void checkWin_HorizontalMiddleFilledO_shouldReturnTrue() {
        XO01.table = new String[][] {{"X", "-", "-"}, 
                                     {"O", "O", "O"}, 
                                     {"-", "X", "-"}};
        XO01.round = 4;
        
        boolean expected = true;
        
        boolean actual = XO01.checkWin();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void checkWin_HorizontalBottomFilledO_shouldReturnTrue() {
        XO01.table = new String[][] {{"X", "-", "-"}, 
                                     {"-", "X", "-"}, 
                                     {"O", "O", "O"}};
        XO01.round = 4;
        
        boolean expected = true;
        
        boolean actual = XO01.checkWin();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void checkWin_VerticalLeftFilledX_shouldReturnTrue() {
        XO01.table = new String[][] {{"X", "-", "-"}, 
                                     {"X", "-", "O"}, 
                                     {"X", "O", "O"}};
        XO01.round = 5;
        
        boolean expected = true;
        
        boolean actual = XO01.checkWin();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void checkWin_VerticalMiddleFilledX_shouldReturnTrue() {
        XO01.table = new String[][] {{"-", "X", "-"}, 
                                     {"O", "X", "O"}, 
                                     {"-", "X", "O"}};
        XO01.round = 5;
        
        boolean expected = true;
        
        boolean actual = XO01.checkWin();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void checkWin_VerticalRightFilledX_shouldReturnTrue() {
        XO01.table = new String[][] {{"-", "-", "X"}, 
                                     {"O", "-", "X"}, 
                                     {"O", "O", "X"}};
        XO01.round = 5;
        
        boolean expected = true;
        
        boolean actual = XO01.checkWin();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void checkWin_DiagonalFilledO_shouldReturnTrue() {
        XO01.table = new String[][] {{"O", "-", "X"}, 
                                     {"-", "O", "X"}, 
                                     {"-", "-", "O"}};
        XO01.round = 4;
        
        boolean expected = true;
        
        boolean actual = XO01.checkWin();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void checkWin_AntiDiagonalFilledX_shouldReturnTrue() {
        XO01.table = new String[][] {{"O", "O", "X"}, 
                                     {"-", "X", "-"}, 
                                     {"X", "-", "O"}};
        XO01.round = 5;
        
        boolean expected = true;
        
        boolean actual = XO01.checkWin();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void checkWin_FullFill_shouldReturnFalse() {
        XO01.table = new String[][] {{"O", "O", "X"}, 
                                     {"X", "X", "O"}, 
                                     {"O", "X", "O"}};
        XO01.round = 9;
        
        boolean expected = false;
        
        boolean actual = XO01.checkWin();
        
        assertEquals(expected, actual);
    }
    
    //result test
    @Test
    public void result_XWin_ReturnXWin() {
        XO01.table = new String[][] {{"-", "-", "X"}, 
                                     {"O", "-", "X"}, 
                                     {"O", "O", "X"}};
        XO01.round = 5;
        
        String expected = "X Win!!!";
        
        String actual = XO01.result();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void result_OWin_ReturnOWin() {
        XO01.table = new String[][] {{"X", "-", "-"}, 
                                     {"-", "X", "-"}, 
                                     {"O", "O", "O"}};
        XO01.round = 4;
        
        String expected = "O Win!!!";
        
        String actual = XO01.result();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void result_Draw_ReturnDraw() {
        XO01.table = new String[][] {{"O", "O", "X"}, 
                                     {"X", "X", "O"}, 
                                     {"O", "X", "O"}};
        XO01.round = 9;
        
        String expected = "DRAW";
        
        String actual = XO01.result();
        
        assertEquals(expected, actual);
    }
}
