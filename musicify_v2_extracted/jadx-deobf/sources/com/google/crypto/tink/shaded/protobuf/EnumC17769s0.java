package com.google.crypto.tink.shaded.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC17769s0 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(AbstractC17746h.f56916b),
    ENUM(null),
    MESSAGE(null);

    private final Object defaultDefault;

    EnumC17769s0(Serializable serializable) {
        this.defaultDefault = serializable;
    }
}
