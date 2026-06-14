package testscript;

public class Browser extends Base{
	public void BrowserCommandmethod() {
		String title = driver.getTitle();
		System.out.println(title);
		String url = driver.getCurrentUrl();
		System.out.println(url);
		String pagesource = driver.getPageSource();
		System.out.println(pagesource);
	}

	public static void main(String[] args) {
		Browser bc = new Browser();
		bc.browserinitialization();
		bc.BrowserCommandmethod();
		bc.browserQuitAndClose();
		// TODO Auto-generated method stub

	}
	

}
