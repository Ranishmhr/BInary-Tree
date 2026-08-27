import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class BTNodeTest {

    @Test
    void getLeftReturnsDefensiveCopy() {
        BTNode parent = new BTNode(10);
        BTNode child = new BTNode(20);
        parent.setLeft(child);

        BTNode returned = parent.getLeft();
        returned.setData(99);

        assertNotSame(returned, parent.getLeft());
        assertEquals(20, parent.getLeft().getData());
    }

    @Test
    void setRightStoresDefensiveCopy() {
        BTNode parent = new BTNode(10);
        BTNode child = new BTNode(30);

        parent.setRight(child);
        child.setData(77);

        assertEquals(30, parent.getRight().getData());
    }
}
