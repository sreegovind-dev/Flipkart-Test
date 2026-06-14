package testscript;

public class NavigationCommands extends Base{
	public void navigationCommand() {
		driver.navigate().to("https://www.flipkart.com/mobile-phones-sasa-lele-2026-ab-inline-at-store?pageUID=1781446411833");
		driver.navigate().to("https://www.flipkart.com/aw-base-new-inline-2025-at-store?pageUID=1781446411833");
		driver.navigate().to("https://www.flipkart.com/bpc-bau-new-inline-at-store?pageUID=1781446411833");
		driver.navigate().to("https://www.flipkart.com/new-elec-clp-march-at-store?pageUID=1781446411833");
		driver.navigate().to("https://www.flipkart.com/home-kitchen-25-at-store?pageUID=1781446411833");
		driver.navigate().to("https://www.flipkart.com/tv-and-appliances-inline-ab-at-store?pageUID=1781446411833");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
	}
	public static void main(String[] args) {
		NavigationCommands nc = new NavigationCommands();
		nc.browserinitialization();
		nc.navigationCommand();
		nc.browserQuitAndClose();
		// TODO Auto-generated method stub

	}

}
