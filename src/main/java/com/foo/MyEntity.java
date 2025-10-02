package com.foo;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;

@Entity("myEntity")
public class MyEntity {
    @Id
    public MyEntityId id;
    public String name = "Test name";
}
