package com.github.sbabcoc.model;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * This class models the root page of the <b>Lightning Conference</b> example site.
 */
public class LightningConferenceRoot extends AppPage {
    
    private SessionList sessionList;

    /**
     * Constructor for main view context
     *
     * @param driver driver object
     */
    public LightningConferenceRoot(WebDriver driver) {
        super(driver);
    }
    
    /** This enumeration defines element locator constants for this page. */
    protected enum Using implements ByEnum {
        /** session list component */
        SESSION_LIST(By.cssSelector("my-session-list"));
        
        private By locator;
        
        Using(By locator) {
            this.locator = locator;
        }

        @Override
        public By locator() {
            return locator;
        }
    }
    
    /**
     * Get the session list page component.
     * 
     * @return session list component
     */
    public SessionList getSessionList() {
        if (sessionList == null) {
            sessionList = new SessionList(Using.SESSION_LIST.locator, getAppRoot());
        }
        return sessionList;
    }

}
