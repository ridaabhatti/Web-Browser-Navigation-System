# Web Browser Navigation System

**Name:** Ridaa Bhatti
**NetID:** RMB220004 
**Section:** CS 3345.501

## Implementation Overview:

This project implements a web browser navigation system using custom data structures. The system allows visiting websites, navigating backward/forward, displaying/clearing browsing history, and saving/restoring sessions.

## Structure:

**BrowserLinkedList:** Custom doubly linked list, used to build the stack.

**BrowserArrayList:** Custom circular dynamic array, used to build the queue.

**BrowserStack:** Stack implementation using BrowserLinkedList.

**BrowserQueue:** Queue implementation using BrowserArrayList.

**StackIterator:** Iterator that traverses the stack from top to bottom, used to save stack contents during session close.

**BrowserNavigation:** Logic for visiting, back/forward, history, save/restore.

**Main:** Driver program that demonstrates system functionality.

## Test Cases:

The following scenarios were tested and confirmed to work:

**Visiting Websites**

visitWebsite("https://example.com")
visitWebsite("https://utdallas.edu")
visitWebsite("https://cs.stackexchange.com")


Output:

Now at [https://example.com]
Now at [https://utdallas.edu]
Now at [https://cs.stackexchange.com]


**Going Back and Forward**

goBack() twice → moves back in history.

goForward() once → moves forward again.

Output:

Now at [https://utdallas.edu]
Now at [https://example.com]
Now at [https://utdallas.edu]


**Show and Clear History**

Output before clear:

History:
1. https://example.com
2. https://utdallas.edu
3. https://cs.stackexchange.com


Output after clear:

Browsing history cleared.

No browsing history available.

**Save and Restore Session**

On first run: No previous session found.

On second run: Previous session restored.

Session data reloads correctly from session_data.txt.

## Bonus Test:

Running with new BrowserNavigation(true) automatically launches visited websites in the system’s default browser.

## Complexity Analysis:

### BrowserLinkedList

**addLast(): O(1)**
Maintain reference to last node

**removeLast(): O(1)**
Directly unlink the last node

**peekLast(): O(1)**
Returns data stored in tail node

### BrowserArrayList

**addLast(): O(1)**
Resizing requires O(n), but this is rare, average complexity is O(1)

**removeFirst(): O(1)**
Head index moved forward, no shifting

**get(i): O(1)**
Direct access

### BrowserStack

**push(): O(1)**
Appends a node to tail of list

**pop(): O(1)**
Directly removes last node

**peek(): O(1)**
Reads data from tail node

### BrowserQueue

**enqueue(): O(1)** 
Insertion at tail index, occasional resize

**dequeue(): O(1)**
Only pointer adjusted, no shifting 

### BrowserNavigation

**visitWebsite(): O(1)**
Each step constant-time

**goBack() / goForward(): O(1)**
Involves one pop and one push between stacks

**showHistory(): O(n)**
Traverses all entries in the browsing history queue

**clearHistory(): O(n)**
Sets all queue entries to null

**closeBrowser(): O(n)**
Iterates through stacks and history queue

**restoreLastSession(): O(n)**
Rebuilds stacks and queue
