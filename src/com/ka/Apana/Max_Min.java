package com.ka.Apana;

import java.util.Iterator;

public class Max_Min {

public static int setMini (int [] A  ) {
	
	int mini=A[0];
	for(int i=0; i<A.length; i++) {
		if(A[i] < mini) {
			mini=A[i];
		}
			
	}
	return mini;
	
}
	


public static int setMax(int A[] ) {
	int max=A[0];
	for(int i=0; i<A.length; i++) {
		if(A[i]>max) {
			max=A[i];
		}
	}
	return max;
	
}
	
	public static void main(String[] args) {
		
		int[] A= {4,9,6,5,2,3};
		
		
		System.out.println("Minimum element is "+ setMini(A));
		System.out.println("Maxmium element is "+ setMax(A));
	}
}
