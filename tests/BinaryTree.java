class BinaryTree {
    public static void main(String[] a) {
        System.out.println(new TreeRunner().run());
    }
}

class TreeRunner {
    public int run() {
        Tree root;
        boolean ntb;
        int nti;

        root = new Tree();
        ntb = root.Init(16);
        ntb = root.Print();
        System.out.println(100000000); // Разделитель

        ntb = root.Insert(8);
        ntb = root.Insert(24);
        ntb = root.Insert(4);
        ntb = root.Insert(12);
        ntb = root.Insert(20);
        ntb = root.Insert(28);
        ntb = root.Print();
        System.out.println(100000000);

        if (root.Search(12)) { System.out.println(1); } else { System.out.println(0); }
        if (root.Search(24)) { System.out.println(1); } else { System.out.println(0); }
        if (root.Search(15)) { System.out.println(1); } else { System.out.println(0); }

        return 0;
    }
}

class Tree {
    public Tree left;
    public Tree right;
    public int key;
    public boolean has_left;
    public boolean has_right;
    public Tree my_null;

    public boolean Init(int v_key) {
        key = v_key;
        has_left = false;
        has_right = false;
        return true;
    }

    public boolean Insert(int v_key) {
        Tree new_node;
        boolean ntb;
        Tree current_node;
        boolean cont;
        int key_chk;

        new_node = new Tree();
        ntb = new_node.Init(v_key);
        current_node = this;
        cont = true;

        while (cont) {
            key_chk = current_node.GetKey();
            if (v_key < key_chk) {
                if (current_node.GetHas_Left()) {
                    current_node = current_node.GetLeft();
                } else {
                    cont = false;
                    ntb = current_node.SetLeft(new_node);
                }
            } else {
                if (current_node.GetHas_Right()) {
                    current_node = current_node.GetRight();
                } else {
                    cont = false;
                    ntb = current_node.SetRight(new_node);
                }
            }
        }
        return true;
    }

    public boolean Search(int v_key) {
        Tree current_node;
        boolean cont;
        boolean ifound;
        int key_chk;

        current_node = this;
        cont = true;
        ifound = false;

        while (cont) {
            key_chk = current_node.GetKey();
            if (v_key < key_chk) {
                if (current_node.GetHas_Left()) {
                    current_node = current_node.GetLeft();
                } else {
                    cont = false;
                }
            } else if (key_chk < v_key) {
                if (current_node.GetHas_Right()) {
                    current_node = current_node.GetRight();
                } else {
                    cont = false;
                }
            } else {
                ifound = true;
                cont = false;
            }
        }
        return ifound;
    }

    public boolean Print() {
        Tree current_node;
        boolean ntb;

        current_node = this;
        ntb = current_node.RecPrint(current_node);
        return true;
    }

    public boolean RecPrint(Tree node) {
        boolean ntb;
        if (node.GetHas_Left()) {
            ntb = this.RecPrint(node.GetLeft());
        } else {
            ntb = false;
        }
        System.out.println(node.GetKey());
        if (node.GetHas_Right()) {
            ntb = this.RecPrint(node.GetRight());
        } else {
            ntb = false;
        }
        return true;
    }

    public int GetKey() { return key; }
    public Tree GetLeft() { return left; }
    public Tree GetRight() { return right; }
    public boolean GetHas_Left() { return has_left; }
    public boolean GetHas_Right() { return has_right; }
    
    public boolean SetLeft(Tree rn) {
        left = rn;
        has_left = true;
        return true;
    }
    
    public boolean SetRight(Tree rn) {
        right = rn;
        has_right = true;
        return true;
    }
}