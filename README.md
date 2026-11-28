# Java-Advanced-Topics-Exam-2025-2026-javafx-todo-list
JavaFX To-Do List application developed for the Advanced Topics in Programming – JavaFX examination (Department of Informatics and Telecommunications, University of Peloponnese), held in July 2026. Features a TableView task manager with priority ordering, a modal add/edit dialog, unsaved-change tracking, and file persistence

# Advanced Topics in Programming – JavaFX (July 2026 Exam)

This repository contains the solution developed as part of the **Advanced Topics in Programming – JavaFX** (*Προηγμένα Θέματα Προγραμματισμού – JavaFX*) examination at the Department of Informatics and Telecommunications, **University of Peloponnese**, held in **July 2026** (7/7/2026).

## Repository Structure

```text
Q1/
├── pom.xml
├── todo.txt
└── src/
    └── main/
        └── java/
            ├── module-info.java
            └── gr/
                └── uop/
                    ├── App.java
                    ├── ItemDialog.java
                    └── TodoItem.java

A desktop To-Do List application built with JavaFX and Maven where each task includes a description and a priority (Urgent, Important, Normal, Later):

    Main Window & Layout (App.java):

        Displays tasks in a two-column TableView (Task and Priority) with placeholder text "All done!" when empty, minimum size 500 x 350, and padding/spacing layout requirements.

        Includes a menu bar with File (Save, separator, Exit) and Help (About), along with action buttons (Up, Down, Edit, Delete on the right and full-width New at the bottom).

    Selection & Action Controls:

        Supports multi-row selection (Ctrl / Shift) and updates button states dynamically (Up and Down enabled only when a single task is selected and can move; Edit enabled on single selection; Delete enabled on one or more selected items).

        Moving items with Up / Down clears active table sorting so row order remains clear and consistent.

    Add / Edit Modal Dialog (ItemDialog.java):

        Opens as a modal dialog for adding a new task (New) or editing an existing one (Edit), with a ComboBox containing Urgent, Important, Normal, and Later.

        Disables the OK button when the description field is empty and applies or discards changes based on OK vs. Cancel / window close.

    Priority Sorting & Unsaved Changes:

        Sorts the Priority column by priority order (Urgent > Important > Normal > Later) rather than alphabetically, re-sorts after editing an item, and marks the state as modified after changes or sorting.

        Saves tasks to file (Save) and prompts with "There are unsaved changes. Do you want to save the ToDo list?" (Yes / No / Cancel) on File -> Exit or window close when unsaved changes exist.

Running the Project: mvn clean javafx:run
Alternatively, build with Maven: mvn clean package
