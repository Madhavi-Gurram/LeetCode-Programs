import java.util.Scanner;
public class BestTimeToBuyAndSellStocks {
	static int maxPrice(int[]prices){
		int minPrice = prices[0];
		int maxProfit = 0;
		for(int i=1;i<prices.length;i++) {
			if(prices[i]<minPrice) {
				minPrice = prices[i];
			}
			else {
				int profit = prices[i]-minPrice;
				if(profit>maxProfit) {
					maxProfit = profit;
				}
				
			}
		}
		return maxProfit;
	}
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n= scan.nextInt();
		int[]prices = new int[n];
		for(int i=0;i<prices.length;i++) {
			prices[i] = scan.nextInt();
		}
		int res = maxPrice(prices);
		System.out.println(res);
	}
}
