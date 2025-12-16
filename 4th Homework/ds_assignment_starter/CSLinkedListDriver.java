// CSLinkedListDriver.java
// Starter file for the Linked List portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runLL3_CourseWaitlist).

import java.util.Collections;
import java.util.Comparator;

public class CSLinkedListDriver {

    public static void main(String[] args) {
        // TODO: Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        runLL1_Playlist();
        runLL2_TodoList();
        runLL3_CourseWaitlist();
        runLL4_TextEditorLines();
        runLL5_RecentlyContacted();
        runLL6_ShoppingListAddAfter();
        runLL7_BusRouteStops();
        runLL8_EventScheduleSorted();
        runLL9_BugTrackerRemoveById();
        runLL10_PlaylistShuffleCopy();
    }

    // LL1 – Music Playlist Manager
    private static void runLL1_Playlist() {
        // TODO: Implement task LL1 here.
        //Create LinkedList
        CSLinkedList<String> playlist = new CSLinkedList<>();
        //Create Second LinkedList for printing playlist if modified
        CSLinkedList<String> oldplaylist = new CSLinkedList<>();
        //Add songs to it
        playlist.add("I DO IT CUZ IT'S FUNNY");
        playlist.add("Circles");
        playlist.add("Unrivaled Aeons");
        playlist.add("Obedience");
        playlist.add("Chuki-Chuki Poko-Pon");
        playlist.add("Lucky Me");
        //Add song to the top of the playlist
        playlist.add(0, "La Volonté");
        //Remove song in the center
        playlist.remove(4);
        //Print playlist after each change
        if (oldplaylist != playlist) {
            for (int i  = 0; i < playlist.size(); i++) {
                String s = playlist.get(i);
                System.out.println(s);
            }
            oldplaylist = playlist;
        }
    }

    // LL2 – To-Do List with Priorities
    private static void runLL2_TodoList() {
        // TODO: Implement task LL2 here.
        //Create a to-do linked list
        CSLinkedList<String> todo = new CSLinkedList<>();
        CSLinkedList<String> finished = new CSLinkedList<>();
        //Adding regular tasks to the todo list
        todo.add("Wash dishes");
        todo.add("Implement dialogue to project");
        todo.add("Buy christmas gifts");
        todo.add("Watch new episode of show");
        //Insert urgent tasks at index 0
        todo.add(0, "Take out trash");
        todo.add(0, "Finish Final Project");
        System.out.println(todo);
        //Adding to complete list
        finished.add("Take out trash");
        //Remove completed tasks by index
        for (int i = 0; i < todo.size(); i++) {
            String currentfinished;
            for (int j = 0; j < finished.size(); j++) {
                currentfinished = finished.get(j);
                if (todo.get(i).equals(currentfinished)) {
                    todo.remove(i);
                    finished.remove(j);
                    currentfinished = null;
                    System.out.println(todo);
                }
            }
        }
    }

    // LL3 – Course Waitlist (No Duplicates)
    private static void runLL3_CourseWaitlist() {
        // TODO: Implement task LL3 here.
        //Create waitlist linked list
        CSLinkedList<String> waitlist = new CSLinkedList<>();
        //Check with addifAbsent(E item) while adding names to list
        waitlist.addIfAbsent("Potato Jeremy");
        waitlist.addIfAbsent("Potato Jeremy");
        waitlist.addIfAbsent("Potato Jeremy");
        //Print the final waitlist
        System.out.println(waitlist);
        // You may add a helper method addIfAbsent(E item) to CSLinkedList if needed.
    }

    // LL4 – Text Editor Line Manager
    private static void runLL4_TextEditorLines() {
        // TODO: Implement task LL4 here.
        //Created a Linked list
        CSLinkedList<String> lines = new CSLinkedList<>();
        lines.add("CHAPTER I DOWN THE RABBIT HOLE");
        //Breaking a line like if enter was pressed
        // first attempt at breaking a line: lines.remove("DOWN THE RABBIT HOLE");
        //Remembered that substrings existed so I tried this
        String line = (lines.get(0));
        lines.add(line.substring(10, line.length()));
        lines.set(0, line.substring(0,10));
        System.out.println(lines);
        //Deleting a line
        lines.remove(1);
        //Printing lines with line numbers.
        System.out.println(lines);
    }

    // LL5 – Recently Contacted Friends (Move to Front)
    private static void runLL5_RecentlyContacted() {
        // TODO: Implement task LL5 here.
        //Create Linked List to test
        CSLinkedList<String> recentlyContacted = new CSLinkedList<>();
        recentlyContacted.moveToFront("Potato Jeremy");
        recentlyContacted.moveToFront("Riddle Rosehearts");
        recentlyContacted.moveToFront("Cody");
        recentlyContacted.moveToFront("Riddle Rosehearts");
        System.out.println(recentlyContacted);
        // You may add a helper method moveToFront(E item) to CSLinkedList if needed.
    }

    // LL6 – Shopping List: Insert After Item
    private static void runLL6_ShoppingListAddAfter() {
        // TODO: Implement task LL6 here.
        CSLinkedList<String> shoppingList = new CSLinkedList<>();
        shoppingList.add("Coffee");
        shoppingList.add("Matcha");
        shoppingList.addAfter("Coffee","Sugar");
        System.out.println(shoppingList);
        // You may add a helper method addAfter(E target, E newItem) to CSLinkedList if needed.
    }

    // LL7 – Bus Route Stops
    private static void runLL7_BusRouteStops() {
        // TODO: Implement task LL7 here.
        CSLinkedList<String> stops = new CSLinkedList<>();
        stops.add("First Street");
        stops.add("Second Street");
        stops.add("Main Street");
        stops.add("Third Street");
        System.out.println(stops);
        stops.add(stops.toArray().length/2,"White Elm Blvd");
        System.out.println(stops);
        stops.remove("Main Street");
        System.out.println(stops);
    }

    // LL8 – Event Schedule (Insert by Time)
    private static void runLL8_EventScheduleSorted() {
        // TODO: Implement task LL8 here.
        CSLinkedList<String> scheduletracker = new CSLinkedList<>();
        scheduletracker.add("09:45 Meet up with friend");
        scheduletracker.add("08:30 Watch latest Episode of Show");
        scheduletracker.add("15:00 Finish Comic Chapter 1");
        //realized using geeksforgeeks.org/java/java-comparator-interface/ I should be using Collections to sort rather than trying to add them in order while adding them
        Collections.sort(scheduletracker);
        System.out.println(scheduletracker);
        // You may add a helper method addInOrder(E item, Comparator<E> cmp) to CSLinkedList if needed.
    }

    // LL9 – Bug Tracker List (Remove by ID)
    private static void runLL9_BugTrackerRemoveById() {
        // TODO: Implement task LL9 here.
        //If you actually want to do ID CSLinkedList would be CSLinkedList<IDN> and you would then get the ids from the system and then remove the firstoccurence of one you wish to delete
        CSLinkedList<String> bugtracker = new CSLinkedList<>();
        bugtracker.add("Error 405");
        bugtracker.add("Error 404");
        bugtracker.add("Error 405");
        System.out.println(bugtracker);
        bugtracker.removeFirstOccurrence("Error 405");
        System.out.println(bugtracker);
        // You may add a helper method removeFirstOccurrence(E item) to CSLinkedList if needed.
    }

    // LL10 – Playlist Shuffle Copy
    private static void runLL10_PlaylistShuffleCopy() {
        // TODO: Implement task LL10 here.
        CSLinkedList<String> playlist = new CSLinkedList<>();
        playlist.add("Jax Toy");
        playlist.add("Golden");
        playlist.add("Unrivaled Aeons");
        playlist.add("Pawprint Panic");
        playlist.add("Clockwork Dancers");
        //this is the shuffled copy of the original playlist
        System.out.println(playlist.copy());
        //this is the original playlist to demonstrate that it does not change the initial playlist
        System.out.println(playlist);
        // You may add a helper method copy() to CSLinkedList if needed.
    }
}
