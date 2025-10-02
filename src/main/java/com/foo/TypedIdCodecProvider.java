package com.foo;

import dev.morphia.mapping.codec.Conversions;
import org.bson.codecs.Codec;
import org.bson.codecs.configuration.CodecProvider;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.types.ObjectId;

import javax.annotation.Nullable;

public class TypedIdCodecProvider  implements CodecProvider {

    static {
        Conversions.register(ObjectId.class, MyEntityId.class, MyEntityId::new);
    }

    @Nullable
    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        return TypedId.class.isAssignableFrom(clazz) ? new TypedIdConverter(clazz) : null;
    }
}
