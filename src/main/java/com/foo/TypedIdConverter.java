package com.foo;

import org.bson.BsonReader;
import org.bson.BsonWriter;
import org.bson.codecs.Codec;
import org.bson.codecs.DecoderContext;
import org.bson.codecs.EncoderContext;

public class TypedIdConverter<T extends TypedId<T>> implements Codec<T> {

    private final Class<T> type;

    public TypedIdConverter(Class<T> type) {
        this.type = type;
    }

    @Override
    public Class<T> getEncoderClass() {
        return type;
    }

    private T createWithObjectIdConstructor(Object fromDocument) {
        try {
            return type.getConstructor(fromDocument.getClass())
                    .newInstance(fromDocument);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Error decoding Typed Identifier " + type.getSimpleName(), e);
        }
    }

    @Override
    public T decode(BsonReader reader, DecoderContext decoderContext) {
        return switch (reader.getCurrentBsonType()) {
            case STRING -> createWithObjectIdConstructor(reader.readString());
            case OBJECT_ID -> createWithObjectIdConstructor(reader.readObjectId());
            default -> throw new IllegalStateException(
                    "Error trying to deserialize " + type.getSimpleName() + " from bson type " + reader.getCurrentBsonType());
        };
    }

    @Override
    public void encode(BsonWriter writer, T value, EncoderContext encoderContext) {
        writer.writeObjectId(value.getId());
    }

}
