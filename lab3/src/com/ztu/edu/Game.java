package com.ztu.edu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Game {
    public static void main(String[] args) {
        Schoolar schoolar1 = new Schoolar("Ivan", 13);
        Schoolar schoolar2 = new Schoolar("Mariya", 15);
        Schoolar schoolar3 = new Schoolar("Sergey", 12);
        Schoolar schoolar4 = new Schoolar("Olga", 14);
        Team<Schoolar> scollarTeam1 = new Team<>("Dragon");
        scollarTeam1.addNewParticipant(schoolar1);
        scollarTeam1.addNewParticipant(schoolar2);
        Team<Schoolar> scollarTeam2 = new Team<>("Rozumnyky");
        scollarTeam2.addNewParticipant(schoolar3);
        scollarTeam2.addNewParticipant(schoolar4);
        scollarTeam1.playWith(scollarTeam2);
        Team<Schoolar> clonedTeam = scollarTeam1.deepClone();
        System.out.println("Cloned team: " + clonedTeam);
        List<Participant> participants = new ArrayList<>();
        participants.add(schoolar1);
        participants.add(schoolar2);
        participants.add(schoolar3);
        participants.add(schoolar4);
        Collections.sort(participants);
        System.out.println("Sorted by name: " + participants);
        participants.sort(ParticipantComparators.byAge());
        System.out.println("Sorted by age: " + participants);
        participants.sort(ParticipantComparators.byNameThenAge());
        System.out.println("Sorted by name, then age: " + participants);
    }
}
