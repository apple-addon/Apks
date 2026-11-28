package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum y {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(c.f57350a),
    ENUM(null),
    MESSAGE(null);

    private final Object defaultDefault;

    y(Object obj) {
        this.defaultDefault = obj;
    }
}
