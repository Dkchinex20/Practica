package edu.pe.gymtracker.tasks;

import edu.pe.gymtracker.ui.ExerciseForm;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class DeleteExercise implements Task {
    private final String name;

    public DeleteExercise(String name) { this.name = name; }
    public static DeleteExercise named(String name) { return new DeleteExercise(name); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ExerciseForm.exerciseInList(name)),
                Click.on(ExerciseForm.ELIMINAR_BUTTON)
        );
    }
}