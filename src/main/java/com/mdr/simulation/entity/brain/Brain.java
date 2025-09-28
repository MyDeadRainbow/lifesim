package com.mdr.simulation.entity.brain;

import java.util.List;

public class Brain {
    List<Goal> goals;

    public Brain(Goal... goals) {
        this.goals = List.of(goals);        
    }
}
