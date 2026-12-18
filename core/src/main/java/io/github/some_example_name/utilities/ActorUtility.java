package io.github.some_example_name.utilities;

import com.badlogic.gdx.scenes.scene2d.Actor;


public class ActorUtility {

    public static <T extends Actor> T findParentHelper(
        Actor actor,
        Class<T> targetActorClass
    ) {
        while (actor != null) {

            if (targetActorClass.isInstance(actor)) {
                return targetActorClass.cast(actor);
            }

            actor = actor.getParent();
        }

        return null;
    }
    //soitmoves hitactor up until it matches the target
    public static Actor findAnyParent(Actor actor, Class<? extends Actor>... targetClasses) {
        while (actor != null) {
            for (Class<? extends Actor> targetClass : targetClasses) {
                if (targetClass.isInstance(actor)) {
                    return actor;
                }
            }

            actor = actor.getParent();
        }

        return null;
    }

}





