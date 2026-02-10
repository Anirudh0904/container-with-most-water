public class containerwithmostwater {
    public int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;

        while (left < right) {
            int width = right - left;
            int currentHeight = Math.min(height[left], height[right]);
            int currentArea = width * currentHeight;

            maxArea = Math.max(maxArea, currentArea);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }

    public static void main(String[] args) {
        containerwithmostwater solution = new containerwithmostwater();
        
        // Test Case 1
        int[] height1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("Test 1: " + solution.maxArea(height1));  // 49
        
        // Test Case 2  
        int[] height2 = {1, 1};
        System.out.println("Test 2: " + solution.maxArea(height2));  // 1
        
        // Test Case 3
        int[] height3 = {4, 3, 2, 1, 4};
        System.out.println("Test 3: " + solution.maxArea(height3));  // 16
    }
}
