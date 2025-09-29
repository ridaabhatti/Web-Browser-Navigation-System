// Program to test the Web Browser Navigation System.
// Demonstrates visiting sites, back/forward, show/clear history, and session save/restore


public class Main {
    public static void main(String[] args) {
        
        // Create a new BrowserNavigation object
        BrowserNavigation nav = new BrowserNavigation(false);

        // Try to restore last session 
        System.out.println(nav.restoreLastSession());

        // Visit a few websites 
        System.out.println(nav.visitWebsite("https://example.com"));
        System.out.println(nav.visitWebsite("https://utdallas.edu"));
        System.out.println(nav.visitWebsite("https://cs.stackexchange.com"));

        // Go back twice 
        System.out.println(nav.goBack());
        System.out.println(nav.goBack());

        // Go forward once 
        System.out.println(nav.goForward());

        // Show full browsing history
        System.out.println(nav.showHistory());

        // Clear history completely
        System.out.println(nav.clearHistory());

        // Show history again 
        System.out.println(nav.showHistory());

        // Save the session before closing
        System.out.println(nav.closeBrowser());
    }
}
