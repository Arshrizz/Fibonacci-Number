import java.util.Scanner;
class Solution 
{
  public int fib(int n)
  {
    if (n==0) return 0;
    if (n==1) return 1;
    int first = 0, second = 1, sum = 0;
    System.out.print("Fibonacci Series: ");
    for (int i = 1; i <= n-1; i++) 
    {
      System.out.print(first + " ");
      int next = first + second;
      sum = first + second;
      first = second;
      second = next;
    }
    return sum;
  }
  public static void main(String args[]) 
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number of Fibonacci terms: ");
    int n = sc.nextInt();
    Solution sol = new Solution();
    System.out.println(sol.fib(n));
  }
}
