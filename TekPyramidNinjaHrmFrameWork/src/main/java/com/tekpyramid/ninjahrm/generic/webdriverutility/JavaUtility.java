package com.tekpyramid.ninjahrm.generic.webdriverutility;

import java.util.Random;

public class JavaUtility {
	public int getrandomNum() {
		Random random = new Random();
		int ranNum = random.nextInt(2500);
		return ranNum;
	}

}
