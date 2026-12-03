/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
 
public class BFS {
	//https://leetcode.com/problems/binary-tree-level-order-traversal/
	public List<List<Integer>> levelOrder(TreeNode root) {
		List<List<Integer>>	result = new ArrayList<>();
		
		if(root == null) {
			return result;
		}	
		
		Queue<TreeNode> queue = new LinkedList<>();
		queue.offer(root);
		
		while(!queue.isEmpty()) {
			int levelSize = queue.size();
			List<Integer> currentLevel = new ArrayList<>(levelSize);
			
			for(int i = 0; i < levelSize; i++) {
				TreeNode currentNode = queue.poll();
				currentLevel.add(currentNode.val);
				
				if(currentNode.left != null) {
					queue.offer(currentNode.left);
				}
				
				if(currentNode.right != null) {
					queue.offer(currentNode.right);
				}
			}
			result.add(currentLevel);
		}
		
		return result;
    }
	
	//https://leetcode.com/problems/average-of-levels-in-binary-tree/
	public List<Double> averageOfLevels(TreeNode root) {
        
		List<Double> ans = new ArrayList<>();
		
		if(root == null) {
			return ans;
		}
		
		Queue<TreeNode> queue = new LinkedList<>();
		queue.offer(root);
		
		while(!queue.isEmpty()) {
			int levelSize = queue.size();
			double levelSum = 0.0;
			
			for(int i = 0; i < levelSize; i++) {
				TreeNode currentNode = queue.poll();
				levelSum += currentNode.val;
				
				if(currentNode.left != null) {
					queue.offer(currentNode.left);
				}
				
				if(currentNode.right != null) {
					queue.offer(currentNode.right);
				}
			}
			
			Double avg = levelSum / levelSize;
			ans.add(avg);
		}
		
		return ans;
    }

	//https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/description/?envType=problem-list-v2&envId=egdfqalg
	public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
		
		if(root == null) {
			return ans;
		}
		
		Deque<TreeNode> deque = new LinkedList<>();
		deque.offer(root);	
        
        boolean rev = false;

		while(!deque.isEmpty()) {
			int size = deque.size();
			List<Integer> currentLevel = new ArrayList<>(size);

			for(int i = 0; i < size; i++) {
				if(rev){
					TreeNode currentNode = deque.pollLast();
					currentLevel.add(currentNode.val);
					if(currentNode.right != null) {
						deque.offerFirst(currentNode.right);
					}
					if(currentNode.left != null) {
						deque.offerFirst(currentNode.left);
					}
				}
				else{
					TreeNode currentNode = deque.pollFirst();
					currentLevel.add(currentNode.val);
					if(currentNode.left != null) {
						deque.offerLast(currentNode.left);
					}
					if(currentNode.right != null) {
						deque.offerLast(currentNode.right);
					}
				}
			}
			rev = !rev;	
			ans.add(currentLevel);
		}
		return ans;
    }
	
	
} 
