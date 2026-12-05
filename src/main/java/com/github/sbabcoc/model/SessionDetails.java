package com.github.sbabcoc.model;

import java.util.Date;
import java.util.Map;

import org.openqa.selenium.By;
import com.nordstrom.automation.selenium.model.ComponentContainer;
import com.nordstrom.automation.selenium.model.ShadowRoot;

/**
 * This class models the session details shadow DOM component.
 */
public class SessionDetails extends ShadowRoot {

    /**
     * Constructor for component by locator
     *
     * @param locator component context element locator
     * @param parent component parent container
     */
    public SessionDetails(By locator, ComponentContainer parent) {
        super(locator, parent);
    }

    /** This enumeration defines element locator constants for this component. */
    protected enum Using implements ByEnum {
        /** session title */
        CLASS_TITLE(By.cssSelector("h2")),
        /** session time */
        CLASS_TIME(By.cssSelector("p.time")),
        /** session room */
        CLASS_ROOM(By.cssSelector("p.room")),
        /** session abstract */
        ABSTRACT(By.cssSelector("div.abstract")),
        /** session speaker cards */
        SPEAKER(By.cssSelector("div.speaker-list my-speaker-card"));
        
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
     * Get the title for this session.
     * 
     * @return session title
     */
    public String getTitle() {
        return findElement(Using.CLASS_TITLE).getText();
    }
    
    /**
     * Get the time for this session.
     * 
     * @return session time
     */
    public Date getTime() {
        return ClassTimeFormat.parse(findElement(Using.CLASS_TIME).getText());
    }
    
    /**
     * Get the room for this session.
     * 
     * @return session room
     */
    public String getRoom() {
        return findElement(Using.CLASS_ROOM).getText();
    }
    
    /**
     * Get the mapped collection of speakers for this session.
     * 
     * @return speaker map
     */
    public Map<Object, SpeakerCard> getSpeakerMap() {
        return newComponentMap(SpeakerCard.class, Using.SPEAKER.locator);
    }
    
}
