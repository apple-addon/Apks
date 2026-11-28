package com.google.crypto.tink.shaded.protobuf;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum s0 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(AbstractC4857h.f55442b),
    ENUM(null),
    MESSAGE(null);

    private final Object defaultDefault;

    s0(Serializable serializable) {
        this.defaultDefault = serializable;
    }
}
