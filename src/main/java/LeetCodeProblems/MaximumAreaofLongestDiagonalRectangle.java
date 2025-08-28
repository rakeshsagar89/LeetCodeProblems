package LeetCodeProblems;

public class MaximumAreaofLongestDiagonalRectangle {

    public int longestDiagonal(int[][] dimensions) {
        int maxArea = 0;
        int maxDqSquare = 0;
        for (int[] data : dimensions) {
            int k = data[0];
            int l = data[1];
            int dqSqaure = k*k + l*l;
            int area = k * l;
            if(dqSqaure > maxDqSquare){
                maxDqSquare = dqSqaure;
                maxArea = area;
            }else if(dqSqaure == maxDqSquare){
                maxArea = Math.max(maxArea, area);
            }
        }
        return maxArea;
    }

    public static void main(String[] args){
        MaximumAreaofLongestDiagonalRectangle maximumAreaofLongestDiagonalRectangle = new MaximumAreaofLongestDiagonalRectangle();
        int[][] dimensions = {{9,3}, {8,6}};
        int result = maximumAreaofLongestDiagonalRectangle.longestDiagonal(dimensions);
        System.out.println(result);

    }
}
