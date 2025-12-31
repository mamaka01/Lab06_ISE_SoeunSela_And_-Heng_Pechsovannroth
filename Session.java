package testing;

/**
 * Lab 06 - Coding Standards
 * AIECS Year 2 Program
 * 
 * Class: Session
 * Description: Represents a study session in a day.
 * 
 * @author [Soeun Sela] & [Heng Pechsovannroth]
 * @version 1.0
 * @since 2025-12-30
 */
public class Session {
    
    // Constants
    public static final int MIN_DURATION = 1; // in hours
    
    // Instance variables
    private String sessionId;
    private String topic;
    private int startTime; // in 24-hour format, e.g., 13 for 1 PM
    private int endTime;
    
    // Constructor
    public Session(String sessionId, String topic, int startTime, int endTime) {
        this.sessionId = sessionId;
        this.topic = topic;
        setDuration(startTime, endTime);
    }
    
    // Task 8: setDuration with exception
    public void setDuration(int startTime, int endTime) throws IllegalArgumentException {
        if (startTime >= endTime) {
            throw new IllegalArgumentException("Start time must be less than end time.");
        }
        this.startTime = startTime;
        this.endTime = endTime;
    }
    
    // Getters and Setters
    public String getSessionId() {
        return sessionId;
    }
    
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    
    public String getTopic() {
        return topic;
    }
    
    public void setTopic(String topic) {
        this.topic = topic;
    }
    
    public int getStartTime() {
        return startTime;
    }
    
    public int getEndTime() {
        return endTime;
    }
    
    public int getDuration() {
        return endTime - startTime;
    }
    
    @Override
    public String toString() {
        return "Session [ID: " + sessionId + ", Topic: " + topic + ", Time: " + startTime + ":00 - " + endTime + ":00]";
    }
}
