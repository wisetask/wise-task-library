package ru.leti.wise.task.plugin.graph;

import ru.leti.wise.task.graph.model.Graph;

public interface GraphInterpretation extends GraphPlugin {
    String run(Graph graph);
}
