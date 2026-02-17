package com.ClassMethod;

public class Communication {
	public static void main(String[] args) {
		Communication.call("anushka", "kartikeya");
		Communication.call("rashmika", "sujan");
	}

	private static void call(String heroine, String hero) {
		System.out.println("heroine" + heroine + "is continuously talking in call to" + hero);

	}

}
