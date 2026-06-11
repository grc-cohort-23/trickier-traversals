import java.util.*;

public class Traversals {

  /**
   * Returns the sum of the values of all leaf nodes in the given tree of integers.
   * A leaf node is defined as a node with no children.
   * If node is null, this method returns 0.
   *
   * @param node the node of the tree
   * @return the sum of leaf node values, or 0 if the tree is null
   */
  public static int sumLeafNodes(TreeNode<Integer> node) {
    if(node==null) return 0;
    if(sumLeafNodes(node.left) + sumLeafNodes(node.right) == 0) return node.value;
    return sumLeafNodes(node.left) + sumLeafNodes(node.right);
  }

  /**
   * Counts the number of internal nodes (non-leaf nodes) in the given tree of integers.
   * An internal node has at least one child.
   * If node is null, this method returns 0.
   *
   * @param node the node of the tree
   * @return the count of internal nodes, or 0 if the tree is null
   */
  public static int countInternalNodes(TreeNode<Integer> node) {
    return node == null || (node.left==null && node.right ==null) ? 0 : 1 + countInternalNodes(node.right) + countInternalNodes(node.left);
  }

  /**
   * Creates a string by concatenating the string representation of each node's value
   * in a post-order traversal of the tree. For example, if the post-order visitation
   * encounters values "a", "b", and "c" in that order, the result is "abc".
   * If node is null, returns an empty string.
   *
   * @param node the node of the tree
   * @param <T>  the type of values stored in the tree
   * @return a post-order traversal string, or an empty string if the tree is null
   */
  public static <T> String buildPostOrderString(TreeNode<T> node) {
    return node == null ? "" : buildPostOrderString(node.left) + buildPostOrderString(node.right)+ node.value;
  }

  /**
   * Collects the values of all nodes in the tree level by level, from top to bottom.
   * If node is null, returns an empty list.
   *
   * @param node the node of the tree
   * @param <T>  the type of values stored in the tree
   * @return a list of node values in a top-to-bottom order, or an empty list if the tree is null
   */
  public static <T> List<T> collectLevelOrderValues(TreeNode<T> node) {
    List<T> toBeReturned = new ArrayList<>();
    if (node == null) return toBeReturned;
    Queue<TreeNode<T>> queue = new LinkedList<>();
    queue.add(node);
    while (!queue.isEmpty()) {
        TreeNode<T> current = queue.poll();
        toBeReturned.add(current.value);
        if (current.left != null)  queue.add(current.left);
        if (current.right != null) queue.add(current.right);
    }
    return toBeReturned;
}

  /**
   * Counts the distinct values in the given tree.
   * If node is null, returns 0.
   *
   * @param node the node of the tree
   * @return the number of unique values in the tree, or 0 if the tree is null
   */
  public static int countDistinctValues(TreeNode<Integer> node) {
    Set<Integer> seen = new HashSet<>();
    collectValues(node, seen);
    return seen.size();
}

  public static void collectValues(TreeNode<Integer> node, Set<Integer> seen) {
      if (node == null) return;
      seen.add(node.value);
      collectValues(node.left, seen);
      collectValues(node.right, seen);
  }

  /**
   * Determines whether there is at least one root-to-leaf path in the tree
   * where each successive node's value is strictly greater than the previous node's value.
   * If node is null, returns false.
   *
   * @param node the node of the tree
   * @return true if there exists a strictly increasing root-to-leaf path, false otherwise
   */
  public static boolean hasStrictlyIncreasingPath(TreeNode<Integer> node) {
    if (node == null) return false;
    return isMore(node, Integer.MIN_VALUE);
}

  public static boolean isMore(TreeNode<Integer> node, int prevValue) {
      if (node.value <= prevValue) return false;
      if (node.left == null && node.right == null) return true;
      return isMore(node.left, node.value)|| isMore(node.right, node.value);
  }
}
