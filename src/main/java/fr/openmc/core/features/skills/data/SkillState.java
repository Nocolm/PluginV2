package fr.openmc.core.features.skills.data;

import lombok.Getter;

public class SkillState<T extends Number> {

    @Getter String stateName;
    @Getter T current;
    T min;
    T max;

    public SkillState(String stateName, T current, T min, T max) {
        this.stateName = stateName;
        this.current = current;
        this.min = min;
        this.max = max;
    }

    public void setCurrent(T current) {
        this.current = current;
    }

    @SuppressWarnings("unchecked")
    public void setCurrent(Object object) {
        if (object == null)
            return;

        if (!(object instanceof Number)) {
            throw new IllegalArgumentException("L'objet doit être un Number, reçu : " + object.getClass().getSimpleName());
        }

        T reference = (this.current != null) ? this.current : (this.min != null ? this.min : this.max);

        if (reference != null && !reference.getClass().isInstance(object)) {
            throw new IllegalArgumentException(
                    "Type incompatible : attendu " + reference.getClass().getSimpleName() +
                            ", reçu " + object.getClass().getSimpleName()
            );
        }

        this.current = (T) object;
    }
}
