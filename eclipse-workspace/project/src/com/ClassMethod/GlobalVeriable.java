package com.ClassMethod;

public class GlobalVeriable {
	static int value = 3;
	int num = 45;// global variable

	void run() {
		System.out.println("non static run method");
	}

	static void execute() {
		System.out.println(" static run method");

	}

	public static void main(String[] args) {
		int num = 3;// local variable
		System.out.println("local value: n=" + num);
		System.out.println("===================");
		System.out.println("global static value:=" + value);
		execute();
		System.out.println("========================");

		// object creation
		GlobalVeriable g = new GlobalVeriable();
		System.out.println("non static num=" + g.num);
		g.run();

	}

}
