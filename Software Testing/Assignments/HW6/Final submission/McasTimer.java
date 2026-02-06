package mcas;

public class McasTimer
{
	public static Boolean isExpiredDesiredValue = null;
	public static Boolean isTimerSet = null;
    // Declare member variables
    private long lastSetTimeMs;
    private long timeIntervalMs;

    // Constructor
    public McasTimer(long timeIntervalMs)
    {
        // Initialize the lastSetTimeMs to an arbitrarily long
        // time ago. This causes the timer to start out in the
        // expired state (that is, an initial call to
        // isExpired() will return TRUE.
        lastSetTimeMs = 0; 
        this.timeIntervalMs = timeIntervalMs;
    }

    public void set()
    {
        // Set the timer to the current system time.
        lastSetTimeMs = System.currentTimeMillis();
        isTimerSet = true;
    }

    public boolean isExpired()
    {
        // If the current system time is >= the last set time
        // plus the interval then return TRUE, otherwise
        // return FALSE. Note that an initial call to
        // isExpired() without first calling set() will
        // return TRUE.
    	if(isExpiredDesiredValue!=null) return isExpiredDesiredValue;
    	
    	if(System.currentTimeMillis() >= (lastSetTimeMs + timeIntervalMs)) {
    		isTimerSet = false;
    	}
  		
    return System.currentTimeMillis() >= (lastSetTimeMs + timeIntervalMs);
    }
}