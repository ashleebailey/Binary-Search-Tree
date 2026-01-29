/*
 * Author: Ashlee Bailey
 * Email: abailey9@wisc.edu
 * Course: CS 400, Spring 2026
 * Assignment: Binary Search Tree
 * Citations: ChatGPT
 * - Asked for clarification on using compareTo method when parameter of Comparable of T is passed in.
 * Link: https://chatgpt.com/share/697adc4e-2b7c-800f-ae42-25f74386327e
 */

/**
 * This class represents a binary search tree in which nodes of the BinaryNode class can be
 * inserted, searched for, cleared, and be counted to return the size of the tree.
 */
public class BinarySearchTree<T extends Comparable<T>> implements SortedCollection<T> {
    protected BinaryNode<T> root;

    /**
     * No arg constructor that creates binary search tree, root is initialized to null.
     */
    public BinarySearchTree() {
        this.root = null;
    }

    /**
     * Inserts a new data value into the sorted collection.
     * @param data the new value being inserted
     * @throws NullPointerException if data argument is null, we do not allow
     * null values to be stored within a SortedCollection
     */
    public void insert(T data) throws NullPointerException {
        if (data == null) {
            throw new NullPointerException("Data argument cannot be null.");
        }
        if (size() == 0) {
            this.root = new BinaryNode(data);
        } else {
            BinaryNode<T> toInsert = new BinaryNode(data);
            BinaryNode<T> node = this.root;
            while (node != null) {
                if (node.getData().compareTo(toInsert.getData()) > 0) { // if current node data is greater than passed in data
                    if (node.getLeft() == null) {
                        node.setLeft(toInsert);
                        return;
                    } else {
                        node = node.getLeft();
                    }
                } else if (node.getData().compareTo(toInsert.getData()) < 0) { // if current node data is less than passed in data
                    if (node.getRight() == null) {
                        node.setRight(toInsert);
                        return;
                    } else {
                        node = node.getRight();
                    }
                } else { // if current node data is equal to passed in data
                    if (node.getLeft() == null) {
                        node.setLeft(toInsert);
                        return;
                    } else {
                        node = node.getLeft();
                    }
                }
            }

        }
    }

    /**
     * Check whether data is stored in the tree.
     * @param find the value to check for in the collection
     * @return true if the collection contains data one or more times,
     * and false otherwise
     */
    public boolean contains(Comparable<T> find) {
        if (find == null) {
            throw new NullPointerException("Value to be found cannot be null.");
        }
        BinaryNode<T> node = this.root;
        while (node != null) {
            if (find.compareTo(node.getData()) > 0) { // if current node data is less than passed in data
                node = node.getRight();
            } else if (find.compareTo(node.getData()) < 0) { // if current node data is greater than passed in data
                node = node.getLeft();
            } else { // if current node data is equal to passed in data
                return true;
            }
        }
        return false;
    }

    /**
     * Helper method to size() method, assists with the traversal of the collection to count each node
     * @param root root value of binary search tree, used to traverse through entire collection
     * @return the total number of values in the collection
     */
    private int sizeHelper(BinaryNode<T> root) {
        if (root == null) {
            return 0;
        }

        return sizeHelper(root.getLeft()) + sizeHelper(root.getRight()) + 1;
    }

    /**
     * Counts the number of values in the collection, with each duplicate value
     * being counted separately within the value returned.
     * @return the number of values in the collection, including duplicates
     */
    public int size() {
       return sizeHelper(this.root);
    }

    /**
     * Checks if the collection is empty.
     * @return true if the collection contains 0 values, false otherwise
     */
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Removes all values and duplicates from the collection.
     */
    public void clear() {
        root = null;
    }

    /**
     * Tests size method when BST is empty and full
     * Tests insert method when data is normal, null, and contains duplicates
     * @return true if all tests are passed, false is at least one fails
     */
    public boolean test1() { // tests the insert method and size method
        // tests the insert method with Integer data
        BinarySearchTree bst1 = new BinarySearchTree();

        if (bst1.size() != 0) {
            System.out.println("Binary search tree should have a size of 0 upon initialization, instead has a size of " + bst1.size());
            return false;
        }

        bst1.insert(20);
        bst1.insert(10);
        bst1.insert(7);
        bst1.insert(15);
        bst1.insert(27);

        String toCompare = bst1.root.toLevelOrderString();

        if (!toCompare.equals("[ 20, 10, 27, 7, 15 ]")) {
            System.out.println("Order of insertion does not match expected binary search tree. BST traversed in level order should be"
                    + " [ 20, 10, 27, 7, 15 ]. Instead is " + toCompare);
            return false;
        }

        if (bst1.size() != 5) {
            System.out.println("Size should be 5 but instead is " + bst1.size());
            return false;
        }

        // tests the insert method with null data
        BinarySearchTree bst2 = new BinarySearchTree();

        try {
            bst2.insert("hey");
            bst2.insert("hello");
            bst2.insert(null);
            System.out.println("Inserting null data should have thrown NullPointerException");
            return false;
        } catch (NullPointerException e) {
            System.out.print("");
        } catch (Exception e) {
            System.out.println("Inserting null data should have thrown NullPointerException but instead threw "
                    + e.getMessage());
            return false;
        }

        // tests the insert method with duplicate data
        BinarySearchTree bst3 = new BinarySearchTree();
        bst3.insert("kiwi");
        bst3.insert("cherry");
        bst3.insert("strawberry");
        bst3.insert("lemon");
        bst3.insert("blueberry");
        bst3.insert("cherry");

        toCompare = bst3.root.toLevelOrderString();

        if (!toCompare.equals("[ kiwi, cherry, strawberry, blueberry, lemon, cherry ]")) {
            System.out.println("Order of insertion does not match expected binary search tree. BST traversed in level order should be"
                    + " [ kiwi, cherry, strawberry, blueberry, lemon, cherry ]. Instead is " + toCompare);
            return false;
        }

        if (bst3.size() != 6) {
            System.out.println("Size should be 6 but instead is " + bst1.size());
            return false;
        }

        return true;
    }

    /**
     * Tests contains method when looking for root node, internal node, left & right leaf node, and a node
     * that doesn't exist
     * @return true if all tests are passed, false is at least one fails
     */
    public boolean test2() { // tests the contains method
        // tests the contains method with String data -- searches for the root node
        BinarySearchTree bst1 = new BinarySearchTree();
        bst1.insert(20);
        bst1.insert(10);
        bst1.insert(7);
        bst1.insert(15);
        bst1.insert(27);

        boolean contains = bst1.contains(20);

        if (!contains) {
            System.out.println("Binary search tree contains value 20, yet contains method returns false.");
            return false;
        }

        // tests the contains method with Double data -- searches for a right leaf node
        BinarySearchTree bst4 = new BinarySearchTree();
        bst4.insert(6.8);
        bst4.insert(1.9);
        bst4.insert(3.2);
        bst4.insert(10.9);
        bst4.insert(0.3);
        bst4.insert(0.3);

        contains = bst4.contains(10.9);

        if (!contains) {
            System.out.println("Binary search tree contains value 10.9, yet contains method returns false.");
            return false;
        }

        // tests the contains method with Double data -- searched for a left leaf node
        contains = bst4.contains(0.3);

        if (!contains) {
            System.out.println("Binary search tree contains value 0.3, yet contains method returns false.");
            return false;
        }

        // tests the contains method with Character data -- searches for internal node
        BinarySearchTree bst5 = new BinarySearchTree();
        bst5.insert('J');
        bst5.insert('B');
        bst5.insert('X');
        bst5.insert('C');
        bst5.insert('A');
        bst5.insert('Z');

        contains = bst5.contains('C');

        if (!contains) {
            System.out.println("Binary search tree contains 'C', yet contains method returns false.");
            return false;
        }

        // tests the contains method by searching for String not in BST
        BinarySearchTree bst3 = new BinarySearchTree();
        bst3.insert("kiwi");
        bst3.insert("cherry");
        bst3.insert("strawberry");
        bst3.insert("lemon");
        bst3.insert("blueberry");
        bst3.insert("cherry");

        contains = bst3.contains("apple");

        if (contains) {
            System.out.println("Binary search tree does not contain \"apple\" yet contains method returns true");
        }

        return true;
    }

    /**
     * Tests clear method against full BST
     * @return true if all tests are passed, false is at least one fails
     */
    public boolean test3() { // tests the clear method
        BinarySearchTree bst1 = new BinarySearchTree();
        bst1.insert(20);
        bst1.insert(10);
        bst1.insert(7);
        bst1.insert(15);
        bst1.insert(27);

        bst1.clear();

        if (!isEmpty()) {
            System.out.println("Clear method should return 0 as size, however size is " + bst1.size());
            return false;
        }

        return true;
    }

    /**
     * Outputs statements indicating whether tester methods have passed or not
     * @param args command line arguments (not used)
     */
    public static void main(String[] args){
        BinarySearchTree bst = new BinarySearchTree();
        System.out.println("test1: " + (bst.test1() ? "PASS" : "FAIL"));
        System.out.println("test2: " + (bst.test2() ? "PASS" : "FAIL"));
        System.out.println("test3: " + (bst.test3() ? "PASS" : "FAIL"));
    }
}