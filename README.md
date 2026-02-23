# graph-based-labyrinth-solver
Overview

The graph-based-labyrinth-solver is a Java project I built independently to practice applying concepts learned in my data structures and algorithms coursework. The goal was to reinforce graph theory, traversal algorithms, and object-oriented design by implementing a complete pathfinding system from scratch. The program models a constrained maze environment as an undirected graph and determines whether a valid path exists from an entrance node to an exit node. Some connections are freely traversable, while others represent obstacles that require limited resources to bypass. The solver must determine whether a path exists without exceeding those constraints.This project was developed for personal learning and skill reinforcement purposes.


Motivation

After learning about graphs, depth-first search, and recursive backtracking in class, I wanted to build something that required applying those concepts in a structured and practical way. Instead of solving isolated textbook problems, I designed a system that:

Models a real scenario using graph abstraction,
Applies traversal algorithms with state constraints,
Enforces object-oriented design principles,
Incorporates exception handling and encapsulation,
The project helped strengthen my understanding of how theoretical concepts translate into full implementations.

Architecture

The system is structured into four main components:

Node

Represents a location in the graph.
Stores:
A unique identifier,
A traversal marker used during search

Edge

Represents a connection between two nodes.
Each edge contains:
Two endpoints,
A connection type (open connection or constrained obstacle)

UndirectedGraph

Implements the graph data structure using an adjacency representation.
Responsibilities:
Managing nodes and edges,
Inserting and validating connections,
Checking adjacency relationships,
Returning incident edges,
Throwing exceptions for invalid operations,
This class follows strict information-hiding principles and exposes only necessary public methods.

Solver

Responsible for:
Parsing structured input,
Constructing the graph representation,
Identifying entrance and exit nodes,
Executing a modified depth-first search,
Enforcing resource constraints,
Backtracking correctly when necessary,
Returning an iterator representing the solution path,

Algorithm Overview

The solver uses a modified depth-first search (DFS) with backtracking.
The entrance node is used as the starting point.
Each traversal decision considers resource constraints.
If constraints are exceeded, the algorithm backtracks.
Nodes are unmarked during backtracking to allow alternative exploration paths.
If the exit node is reached, the path is returned.
If all paths are exhausted, no solution is reported.
This required maintaining traversal state, resource tracking, and careful restoration of state during recursion.

Technologies Used

Java,
Object-oriented programming,
Graph data structures,
Recursive algorithms

Concepts Practiced

Graph modeling and abstraction,
Adjacency list implementation,
Depth-first search traversal,
Backtracking and state restoration,
Iterator usage,
Custom exception handling,
Encapsulation and clean class design
