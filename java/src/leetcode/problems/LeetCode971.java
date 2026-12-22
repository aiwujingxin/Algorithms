package leetcode.problems;

import common.TreeNode;

import java.util.*;
import java.util.List;
import java.util.Stack;

/**
 * @author wujingxinit@outlook.com
 * @date 2023/8/10 18:12
 */
public class LeetCode971 {

    public List<Integer> flipMatchVoyage(TreeNode root, int[] voyage) {
        List<Integer> res = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        int i = 0;
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                if (cur.val != voyage[i]) {
                    return List.of(-1);
                }
                i++;
                if (cur.left != null && i < voyage.length && cur.left.val != voyage[i]) {
                    res.add(cur.val);
                    TreeNode temp = cur.left;
                    cur.left = cur.right;
                    cur.right = temp;
                }
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            cur = cur.right;
        }
        if (i != voyage.length) {
            return List.of(-1);
        }
        return res;
    }

}
