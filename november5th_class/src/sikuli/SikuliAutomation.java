package sikuli;

import org.sikuli.script.FindFailed;
import org.sikuli.script.Screen;
import org.testng.annotations.Test;

public class SikuliAutomation {
	Screen s = new Screen();
  @Test
  public void f() throws FindFailed {
	  //s.wait("D:\\Sikuli\\Demo.PNG", 5); // wait up to 10 sec
	  //s.click("D:\\Sikuli\\Demo.PNG");
	  
	
	  s.click("D:\\Sikuli\\Windows.PNG");  
  }
}
