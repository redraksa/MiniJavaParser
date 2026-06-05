class CryptoSecuritySimulator {
    public static void main(String[] args) {
        System.out.println(new SecurityApp().runSimulation());
    }
}

class SecurityApp {
    public int runSimulation() {
        MathEngine math;
        KeyDirectory directory;
        int p;
        int g;
        int aliceSecret;
        int bobSecret;
        int alicePublic;
        int bobPublic;
        int aliceShared;
        int bobShared;
        int dummy;
        boolean success;

        math = new MathEngine();
        directory = new KeyDirectory();
        dummy = directory.init();

        System.out.println(111111111); // Start Key Exchange Sim

        p = 23; 
        g = 5;  

        aliceSecret = 4;
        bobSecret = 3;

        alicePublic = math.modPow(g, aliceSecret, p);
        bobPublic = math.modPow(g, bobSecret, p);

        dummy = directory.insert(1, alicePublic); // 1 is Alice's ID
        dummy = directory.insert(2, bobPublic);   // 2 is Bob's ID

        aliceShared = math.modPow(directory.search(2), aliceSecret, p);
        bobShared = math.modPow(directory.search(1), bobSecret, p);

        if (aliceShared == bobShared) {
            System.out.println(1); // Keys matched!
        } else {
            System.out.println(0); // Security failure
        }
        
        System.out.println(aliceShared); // Print the shared symmetric key

        System.out.println(222222222); // Start Prime Generation Sim

        success = this.generateAndStorePrimes(math, 50);

        System.out.println(333333333); // End Simulation
        
        return 0;
    }

    public boolean generateAndStorePrimes(MathEngine math, int limit) {
        PrimeList primes;
        int current;
        int dummy;

        primes = new PrimeList();
        dummy = primes.init();
        current = 2;

        while (current < limit) {
            if (math.isPrime(current)) {
                dummy = primes.append(current);
            } else {
                dummy = 0; // Do nothing
            }
            current = current + 1;
        }

        dummy = primes.printList();
        return true;
    }
}

class MathEngine {
    
    // MiniJava lacks '%' in some base specs, but since your parser supports MOD,
    // we use manual subtraction/division to stress-test complex expressions.
    public int mod(int a, int b) {
        int div;
        int mult;
        int rem;
        div = a / b;
        mult = div * b;
        rem = a - mult;
        return rem;
    }

    // Modular exponentiation: (base^exp) mod m
    public int modPow(int base, int exp, int m) {
        int res;
        int iter;
        int temp;
        
        res = 1;
        iter = 0;
        base = this.mod(base, m);

        while (iter < exp) {
            temp = res * base;
            res = this.mod(temp, m);
            iter = iter + 1;
        }
        return res;
    }

    // Trial division primality test
    public boolean isPrime(int n) {
        int i;
        boolean isP;
        int r;
        
        isP = true;
        if (n < 2) {
            isP = false;
        } else {
            i = 2;
            while (i < n) {
                r = this.mod(n, i);
                if (r == 0) {
                    isP = false;
                    i = n; // Break loop
                } else {
                    i = i + 1;
                }
            }
        }
        return isP;
    }
}

class Node {
    public int value;
    public Node next;
    public boolean hasNext;

    public int init(int v) {
        value = v;
        hasNext = false;
        return 0;
    }

    public int getValue() {
        return value;
    }

    public int setNext(Node n) {
        next = n;
        hasNext = true;
        return 0;
    }

    public Node getNext() {
        return next;
    }

    public boolean getHasNext() {
        return hasNext;
    }
}

class PrimeList {
    public Node head;
    public Node tail;
    public boolean initialized;

    public int init() {
        initialized = false;
        return 0;
    }

    public int append(int v) {
        Node newNode;
        int dummy;
        
        newNode = new Node();
        dummy = newNode.init(v);

        if (!initialized) {
            head = newNode;
            tail = newNode;
            initialized = true;
        } else {
            dummy = tail.setNext(newNode);
            tail = newNode;
        }
        return 0;
    }

    public int printList() {
        Node current;
        boolean keepGoing;
        int dummy;

        if (!initialized) {
            dummy = 0;
        } else {
            current = head;
            keepGoing = true;

            while (keepGoing) {
                System.out.println(current.getValue());
                if (current.getHasNext()) {
                    current = current.getNext();
                } else {
                    keepGoing = false;
                }
            }
        }
        return 0;
    }
}

class KeyNode {
    public int id;
    public int pubKey;
    public KeyNode left;
    public KeyNode right;
    public boolean hasLeft;
    public boolean hasRight;

    public int init(int targetId, int key) {
        id = targetId;
        pubKey = key;
        hasLeft = false;
        hasRight = false;
        return 0;
    }

    public int getId() { return id; }
    public int getKey() { return pubKey; }
    public KeyNode getLeft() { return left; }
    public KeyNode getRight() { return right; }
    public boolean getHasLeft() { return hasLeft; }
    public boolean getHasRight() { return hasRight; }

    public int setLeft(KeyNode n) {
        left = n;
        hasLeft = true;
        return 0;
    }

    public int setRight(KeyNode n) {
        right = n;
        hasRight = true;
        return 0;
    }
}

class KeyDirectory {
    public KeyNode root;
    public boolean hasRoot;

    public int init() {
        hasRoot = false;
        return 0;
    }

    public int insert(int targetId, int key) {
        KeyNode newNode;
        KeyNode current;
        boolean keepGoing;
        int currentId;
        int dummy;

        newNode = new KeyNode();
        dummy = newNode.init(targetId, key);

        if (!hasRoot) {
            root = newNode;
            hasRoot = true;
        } else {
            current = root;
            keepGoing = true;

            while (keepGoing) {
                currentId = current.getId();
                if (targetId < currentId) {
                    if (current.getHasLeft()) {
                        current = current.getLeft();
                    } else {
                        dummy = current.setLeft(newNode);
                        keepGoing = false;
                    }
                } else {
                    if (current.getHasRight()) {
                        current = current.getRight();
                    } else {
                        dummy = current.setRight(newNode);
                        keepGoing = false;
                    }
                }
            }
        }
        return 0;
    }

    public int search(int targetId) {
        KeyNode current;
        boolean keepGoing;
        boolean found;
        int currentId;
        int resultKey;

        if (!hasRoot) {
            resultKey = 0;
        } else {
            current = root;
            keepGoing = true;
            found = false;
            resultKey = 0;

            while (keepGoing) {
                currentId = current.getId();
                if (targetId < currentId) {
                    if (current.getHasLeft()) {
                        current = current.getLeft();
                    } else {
                        keepGoing = false;
                    }
                } else if (currentId < targetId) {
                    if (current.getHasRight()) {
                        current = current.getRight();
                    } else {
                        keepGoing = false;
                    }
                } else {
                    found = true;
                    resultKey = current.getKey();
                    keepGoing = false;
                }
            }
        }
        return resultKey;
    }
}
