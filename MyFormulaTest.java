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

}