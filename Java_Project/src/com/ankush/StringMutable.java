package com.ankush;

public class StringMutable {
public static void main (String [] args) {
	StringBuilder sb = new StringBuilder("Java");
	sb.append("Programming");
	System.out.println(sb);
	
	StringBuffer sb2 = new StringBuffer("Java");
	sb2.append("Programming");
	System.out.println(sb2);
}
}
