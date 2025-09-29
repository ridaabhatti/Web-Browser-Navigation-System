import java.awt.Desktop;
import java.io.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.EmptyStackException;
import java.util.Iterator;

// Browser navigation 
// Handles visit, back, forward, history, save, and restore

public class BrowserNavigation implements Serializable {
    private static final long serialVersionUID = 1L;

    private String currentPage;
    private final BrowserStack<String> backStack = new BrowserStack<>();
    private final BrowserStack<String> forwardStack = new BrowserStack<>();
    private final BrowserQueue<String> history = new BrowserQueue<>();
    private final boolean launchOnVisit;
    private final File sessionFile = new File("session_data.txt");

    public BrowserNavigation() { this(false); }
    public BrowserNavigation(boolean launchOnVisit) {
        this.launchOnVisit = launchOnVisit;
    }

    // Visit new website
    public String visitWebsite(String url) {
        if (url == null || url.trim().isEmpty()) return "Invalid URL.";
        if (currentPage != null) {
            backStack.push(currentPage);
        }
        currentPage = url;
        history.enqueue(url);
        forwardStack.clear();
        maybeLaunch(url);
        return "Now at [" + url + "]";
    }

    // Go back to previous page
    public String goBack() {
        try {
            if (backStack.isEmpty()) throw new EmptyStackException();
            if (currentPage != null) forwardStack.push(currentPage);
            currentPage = backStack.pop();
            maybeLaunch(currentPage);
            return "Now at [" + currentPage + "]";
        } catch (EmptyStackException e) {
            return "No previous page available.";
        }
    }

    // Go forward
    public String goForward() {
        try {
            if (forwardStack.isEmpty()) throw new EmptyStackException();
            if (currentPage != null) backStack.push(currentPage);
            currentPage = forwardStack.pop();
            maybeLaunch(currentPage);
            return "Now at [" + currentPage + "]";
        } catch (EmptyStackException e) {
            return "No forward page available.";
        }
    }

    // Show browsing history
    public String showHistory() {
        if (history.isEmpty()) return "No browsing history available.";
        StringBuilder sb = new StringBuilder("History:\n");
        int i = 1;
        for (String h : history) {
            sb.append(i++).append(". ").append(h).append("\n");
        }
        return sb.toString().trim();
    }

    // Clear history
    public String clearHistory() {
        history.clear();
        return "Browsing history cleared.";
    }

    // Save session 
    public String closeBrowser() {
        try {
            SessionState state = new SessionState();
            state.currentPage = this.currentPage;

            // Save back stack
            state.backCount = backStack.size();
            state.back = new String[state.backCount];
            int bi = 0;
            for (Iterator<String> it = backStack.iterator(); it.hasNext();) {
                state.back[bi++] = it.next();
            }

            // Save forward stack
            state.forwardCount = forwardStack.size();
            state.forward = new String[state.forwardCount];
            int fi = 0;
            for (Iterator<String> it = forwardStack.iterator(); it.hasNext();) {
                state.forward[fi++] = it.next();
            }

            // Save history
            state.histCount = history.size();
            state.history = new String[state.histCount];
            int hi = 0;
            for (String h : history) {
                state.history[hi++] = h;
            }

            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(sessionFile))) {
                oos.writeObject(state);
            }
            return "Browser session saved.";
        } catch (IOException ioe) {
            return "Failed to save session: " + ioe.getMessage();
        }
    }

    // Restore session 
    public String restoreLastSession() {
        if (!sessionFile.exists()) return "No previous session found.";
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(sessionFile))) {
            SessionState state = (SessionState) ois.readObject();
            backStack.clear();
            forwardStack.clear();
            history.clear();
            currentPage = null;

            // Rebuild stacks and history
            for (int i = state.backCount - 1; i >= 0; i--) backStack.push(state.back[i]);
            for (int i = state.forwardCount - 1; i >= 0; i--) forwardStack.push(state.forward[i]);
            for (int i = 0; i < state.histCount; i++) history.enqueue(state.history[i]);

            currentPage = state.currentPage;
            return "Previous session restored.";
        } catch (IOException | ClassNotFoundException e) {
            return "Failed to restore session: " + e.getMessage();
        }
    }

    // Bonus: open in default browser
    private void maybeLaunch(String url) {
        if (!launchOnVisit) return;
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI(url));
            }
        } catch (IOException | URISyntaxException ignore) {}
            // Intentionally ignored
    }

    // Class to hold saved session data
    private static final class SessionState implements Serializable {
        private static final long serialVersionUID = 1L;
        String currentPage;
        String[] back;
        int backCount;
        String[] forward;
        int forwardCount;
        String[] history;
        int histCount;
    }
}
