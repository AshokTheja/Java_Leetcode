package com.solved_Medium;

public class Ugly_Number_3_1201 {

	public static void main(String[] args) {

		Ugly_Number_3_1201 un3 = new Ugly_Number_3_1201();
		System.out.println(un3.nthUglyNumber(1000000000, 2, 217983653, 336916467));

	}

	public int nthUglyNumber(int n, int a, int b, int c) {

		int multiplesofA = n / a;
		int multiplesofB = n / b;
		int multiplesofC = n / c;
		
		System.out.println("A " + multiplesofA);
		System.out.println("B " + multiplesofB);
		System.out.println("C " + multiplesofC);
		
		int x = n /a + n / b + n / c;

		return 0;
	}
}
