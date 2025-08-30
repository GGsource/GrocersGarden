package grocersgarden;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test
    void appContainsTruth() {
        App classUnderTest = new App();
        assertTrue(classUnderTest.localTruth > 0, "Class should contain localTruth > 0");
    }
}
