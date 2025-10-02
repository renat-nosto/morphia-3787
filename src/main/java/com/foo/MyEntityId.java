package com.foo;

import org.bson.types.ObjectId;

public class MyEntityId extends TypedId<MyEntityId> {
    protected MyEntityId(ObjectId id) {
        super(id);
    }
}
