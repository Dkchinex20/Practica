package edu.pe.gymtracker.tasks;

import edu.pe.gymtracker.ui.ExerciseForm;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class EditExercise implements Task {
    private final String oldName;
    private String newName;

    public EditExercise(String oldName) { this.oldName = oldName; }
    public static EditExercise named(String oldName) { return new EditExercise(oldName); }
    public EditExercise to(String newName) { this.newName = newName; return this; }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ExerciseForm.exerciseInList(oldName)),
                Click.on(ExerciseForm.NOMBRE_INPUT),
                Enter.theValue(newName).into(ExerciseForm.NOMBRE_INPUT),
                Click.on(ExerciseForm.GUARDAR_BUTTON)
        );
    }
}