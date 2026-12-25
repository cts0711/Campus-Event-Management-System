package cems.model;

import java.util.*;
// 活動類別
public class Event {
    private String id, title, location, time;
    private int capacity;
    private Organizer organizer;
    private List<Student> participants;
}