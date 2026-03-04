# Tic Tac Toe AI Agent

This project implements a Tic Tac Toe game where a human player competes against an AI agent.
The AI uses concepts from Markov Decision Processes (MDPs) and Reinforcement Learning to determine the optimal move based on the current game state.
The agent learns how to play the game by interacting with the environment (the game board) and improving its decisions based on rewards and penalties.

## Project Overview
Tic Tac Toe can be modeled as a sequential decision-making problem where each board configuration represents a state.
The AI agent evaluates these states and selects actions (moves) that maximize expected rewards over time.

Using reinforcement learning principles, the agent learns:
Which board states are advantageous
Which actions increase the probability of winning
How to avoid losing states
The result is an AI that improves its gameplay strategy and competes against a human player.

## Features
Human vs AI gameplay
AI agent based on Markov Decision Process
Reinforcement learning for decision making
State-based evaluation of the Tic Tac Toe board
Dynamic move selection by the AI agent
Automatic detection of wins, losses, and draws
Console-based interaction
AI Concepts Implemented
This project demonstrates several important Artificial Intelligence concepts:

### Markov Decision Process (MDP)
The Tic Tac Toe environment is modeled as an MDP consisting of:
States: All possible board configurations
Actions: Available moves in each state
Transitions: Moving from one board state to another
Rewards: Positive or negative outcomes depending on the game result

### Reinforcement Learning
The agent learns a strategy by:
Exploring different moves
Receiving rewards for winning states
Receiving penalties for losing states
Updating its decision policy based on experience
Over time, the agent learns which actions lead to better outcomes.

## Technologies Used

Java
Artificial Intelligence (AI) concepts
Markov Decision Processes
Reinforcement Learning
Object-Oriented Programming

### How the Game Works

The game starts with an empty 3×3 board.
The human player selects a position to place their symbol.
The AI agent observes the current state of the board.
Using reinforcement learning and the learned policy, the AI selects the best possible action.
The board updates, and the process repeats until:
A player wins
The board is full (draw)
