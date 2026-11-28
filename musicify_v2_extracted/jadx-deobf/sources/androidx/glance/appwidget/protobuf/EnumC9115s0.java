package androidx.glance.appwidget.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC9115s0 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(AbstractC9094i.f31752b),
    ENUM(null),
    MESSAGE(null);

    private final Object defaultDefault;

    EnumC9115s0(Serializable serializable) {
        this.defaultDefault = serializable;
    }
}
