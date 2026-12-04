 class Pair{
    TreeNode node;
    int idx;
    Pair(TreeNode node , int idx){
        this.node = node;
        this.idx =idx;
    }
 }
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair>q = new LinkedList<>();
        int max = 0;
        q.offer(new Pair(root , 0));
        while(!q.isEmpty()){
            int size = q.size();
            int f = q.peek().idx;
            int l = 0;
            for(int i = 0; i < size; i++){
                Pair p = q.poll();
                TreeNode curr = p.node;
                int idx =p.idx;
                l = idx;
                if(curr.left!=null) q.offer(new Pair(curr.left , 2 * idx + 1));
                if(curr.right!=null) q.offer(new Pair(curr.right , 2 * idx + 2));
            }
            int w = l- f+1;
        max = Math.max(max , w);
        }
        return max;
    
    }
}