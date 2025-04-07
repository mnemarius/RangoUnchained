package io.github.RangoUnchained.Model.PowerUps;

import io.github.RangoUnchained.Model.Entities.Entity;

public interface PowerUpStrategy {
    void apply(Entity entity);
    void remove(Entity entity);
}
