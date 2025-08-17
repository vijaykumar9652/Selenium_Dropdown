package ASSIGNMEMNT;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class sa {
	@Test
	public void call() {
		Reporter.log("calls:",true);
	}
	@Test
	public void msg() {
		Reporter.log("messages:",false);
	}
	
}
