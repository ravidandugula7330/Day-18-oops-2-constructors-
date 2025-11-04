package com.codegnan.oopexamples;

public class Box {
	// Instance variables
	double width;
	double height;
	double depth;

	// Default constructure.
	public Box() {
		System.out.println("Box constructure");
		width = 20;
		depth = 2.0;
		height = 3.0;

	}

	// parameterised constructor.
	public Box(double width, double height, double depth) {
		this.width = width;
		this.height = height;
		this.depth = depth;
	}

	// copy constructor
	public Box(Box obj) {
		this.width = obj.width;
		this.height = obj.height;
		this.depth = obj.depth;
	}

	public double volume() {
		return width * height * depth;
	}

	// main method
	public static void main(String[] args) {
		Box mybox1 = new Box();
		System.out.println(mybox1.volume());
		mybox1.width = 5.0;
		mybox1.height = 2.0;
		mybox1.depth = 3.0;
		System.out.println(mybox1.volume());

		Box mybox2 = new Box();
		mybox2.width = 50.0;
		mybox1.height = 20.0;
		mybox1.depth = 30.0;
		System.out.println(mybox2.volume());

		// parameterised constructor
		Box mybox3 = new Box(2.5, 2.0, 3.0);
		System.out.println(mybox3.volume());

		// copy constructor
		Box mybox4 = new Box(mybox3);
		System.out.println("copy constructor :" + mybox4.volume());
	}
}
