package com.github.sbabcoc.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.nordstrom.automation.selenium.model.ComponentContainer;
import com.nordstrom.automation.selenium.model.PageComponent;
import com.nordstrom.automation.selenium.model.RobustWebElement;

/**
 * This class defines a page component that models a single class session in
 * the session list.
 */
public class ClassSession extends PageComponent {

    /**
     * Constructor for component by locator
     *
     * @param locator component context element locator
     * @param parent component parent container
     */
    public ClassSession(By locator, ComponentContainer parent) {
        super(locator, parent);
    }
    
    /**
     * Constructor for component by context element
     *
     * @param element component context element
     * @param parent component parent container
     */
    public ClassSession(RobustWebElement element, ComponentContainer parent) {
        super(element, parent);
    }
    
    /** This enumeration defines element locator constants for this component. */
    protected enum Using implements ByEnum {
        /** class session title */
        CLASS_TITLE(By.cssSelector("p.title")),
        /** class session time */
        CLASS_TIME(By.cssSelector("p.time")),
        /** class session room */
        CLASS_ROOM(By.cssSelector("p.room")),
        /** class session speaker pictures */
        SPEAKER(By.cssSelector("div.speaker-pictures img"));
        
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
     * Get the title for this class session.
     * 
     * @return class session title
     */
    public String getTitle() {
        return (String) getKey((RobustWebElement) getWrappedElement());
    }
    
    /**
     * Get the time for this class session.
     * 
     * @return class session time
     */
    public Date getTime() {
        return ClassTimeFormat.parse(findElement(Using.CLASS_TIME).getText());
    }
    
    /**
     * Get the room for this class session.
     * 
     * @return class session room
     */
    public String getRoom() {
        return findElement(Using.CLASS_ROOM).getText();
    }
    
    /**
     * Get the list of speakers for this class session.
     * 
     * @return class session speakers list
     */
    public List<String> getSpeakers() {
        List<String> speakerList = new ArrayList<>();
        for (WebElement thisSpeaker : findElements(Using.SPEAKER)) {
            speakerList.add(thisSpeaker.getAttribute("alt"));
        }
        return speakerList;
    }
    
    /**
     * Get the unique key for the class session with the specified context.
     * <p>
     * <b>NOTE</b>: The class session title serves as the unique key.
     * 
     * @param context class session component context
     * @return class session key
     */
    public static Object getKey(RobustWebElement context) {
        return context.findElement(Using.CLASS_TITLE.locator).getText();
    }

}
