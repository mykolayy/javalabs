package com.ztu.edu;

import java.util.Comparator;
public class ParticipantComparators {
    public static Comparator<Participant> byAge() {
        return Comparator.comparingInt(Participant::getAge);
    }
    public static Comparator<Participant> byNameThenAge() {
        return Comparator.comparing(Participant::getName).thenComparing(Participant::getAge);
    }
}