public class BuddyBitMap {
    
    private final int[] tree;

    public BuddyBitMap(int[] _tree) {
        this.tree = _tree;
    }

    public void setBits(int offset, int length) {
        if (tree == null || offset < 0 || length <= 0) {
            return;
        }

        int end = Math.min(offset+length, tree.length);

        int opEnd = Math.min(end, 2*offset+1);

        for (int i = offset; i < opEnd; i++) {
            setDown(i);
        }

        for (int i = offset; i < end; i++) {
            setUp(i);
        }
    }

    public void clearBits(int offset, int length) {
        if (tree == null || offset < 0 || length <= 0) {
            return;
        }

        int end = Math.min(offset+length, tree.length);

        int opEnd = Math.min(end, 2*offset+1);

        for (int i = offset; i < opEnd; i++) {
            clearDown(i);
        }

        for (int i = offset; i < end; i++) {
            clearUp(i);
        }
    }

    //helpers
    private void setDown(int i) {
        if (i >= tree.length) {
            return;
        }

        if (tree[i] == 1) {
            return;
        }

        tree[i] = 1;
        setDown(2*i+1);
        setDown(2*i+2);
    }

    private void setUp(int i) {
        if (i < 0) {
            return;
        }

        while (i > 0) {
            int parent = (i-1)/2;
            int leftChild = 2*parent+1;
            int rightChild = 2*parent+2;

            boolean isLeftAllocated = leftChild < tree.length ? tree[leftChild] == 1 : true;
            boolean isRightAllocated = rightChild < tree.length ? tree[rightChild] == 1 : true;

            if (isLeftAllocated && isRightAllocated) {
                if (tree[parent] == 1) {
                    break;
                }
                tree[parent] = 1;
            } else {
                if (tree[parent] == 0) {
                    break;
                }
                tree[parent] = 0;
            }

            i = parent;
        }
    }

    private void clearDown(int i) {
        if (i >= tree.length) {
            return;
        }

        tree[i] = 0;
        clearDown(2*i+1);
        clearDown(2*i+2);
    }

    private void clearUp(int i) {
        while (i > 0) {
            int parent = (i-1)/2;
            if (tree[parent] == 0) {
                break;
            }

            tree[parent] = 0;
            i = parent;
        } 
    }
    public static void main(String[] args) {
        
    }
}