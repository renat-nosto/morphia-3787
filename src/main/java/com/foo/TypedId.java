package com.foo;

import org.bson.types.ObjectId;
import org.jspecify.annotations.NonNull;

public abstract class TypedId<T extends TypedId<T>> implements Comparable<T> {
    private final ObjectId id;


    protected TypedId(ObjectId id) {
        this.id = id;
    }

    public ObjectId getId() {
        return id;
    }

    @Override
    public int compareTo(@NonNull T o) {
        return id.compareTo(o.getId());
    }
}
