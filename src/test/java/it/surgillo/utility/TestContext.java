package it.surgillo.utility;

import org.openqa.selenium.WebDriver;
import it.surgillo.hooks.HooksInterface;
import it.surgillo.pages.PageObjectManager;

public class TestContext {
    private WebDriver driver;
    private HooksInterface hooks;
    private PageObjectManager pageObjectManager;

    public TestContext(HooksInterface hooks) {
        this.hooks = hooks;
        this.driver = hooks.getDriver();
    }

    public PageObjectManager getPageObjectManager() {
        if (this.pageObjectManager == null) {
            this.pageObjectManager = new PageObjectManager(this.driver);
        }
        return this.pageObjectManager;
    }
}
