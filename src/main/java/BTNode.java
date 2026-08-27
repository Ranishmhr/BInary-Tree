public class BTNode {


    BTNode left, right;
    int data;

    /* Constructor */
    public BTNode()
    {
        left = null;
        right = null;
        data = 0;
    }

    /* Constructor */
    public BTNode(int n)
    {
        left = null;
        right = null;
        data = n;
    }

    public BTNode(BTNode node)
    {
        data = node.data;
        left = node.left == null ? null : new BTNode(node.left);
        right = node.right == null ? null : new BTNode(node.right);
    }

    /* Function to set left node */
    public void setLeft(BTNode n)
    {
        left = n == null ? null : new BTNode(n);
    }

    /* Function to set right node */
    public void setRight(BTNode n)
    {
        right = n == null ? null : new BTNode(n);
    }

    /* Function to get left node */
    public BTNode getLeft()
    {
        return left == null ? null : new BTNode(left);
    }

    /* Function to get right node */
    public BTNode getRight()
    {
        return right == null ? null : new BTNode(right);
    }

    /* Function to set data to node */
    public void setData(int d)
    {
        data = d;
    }

    /* Function to get data from node */
    public int getData()
    {
        return data;
    }
}
