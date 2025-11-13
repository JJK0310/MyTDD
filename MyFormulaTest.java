import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyFormulaTest {
    @Test
    void Test000() {
        Assertions.assertEquals ( 0,MyFormula.myFormula(0, 0, 0));
    }
    @Test
    void Test1005() {
        Assertions.assertEquals ( 0,MyFormula.myFormula(10, 0, 5));
    }
    @Test
    void Test111() {
        Assertions.assertEquals ( 1,MyFormula.myFormula(1, 1, 1));
    }
    @Test
    void Test112() {
        Assertions.assertEquals ( 2,MyFormula.myFormula(1, 1, 2));
    }
    @Test
    void Test333() {
        Assertions.assertEquals ( 27,MyFormula.myFormula(3, 3, 3));
    }
    @Test
    void Test233() {
        Assertions.assertEquals ( 18,MyFormula.myFormula(2, 3, 3));
    }
    @Test
    void Test133() {
        Assertions.assertEquals ( 9,MyFormula.myFormula(1, 3, 3));
    }
    @Test
    void Test234() {
        Assertions.assertEquals ( 24,MyFormula.myFormula(2, 3, 4));
    }
    @Test
    void Test155() {
        Assertions.assertEquals ( 25,MyFormula.myFormula(1, 5, 5));
    }
    @Test
    void Test235() {
        Assertions.assertEquals ( 30,MyFormula.myFormula(2, 3, 5));
    }


}