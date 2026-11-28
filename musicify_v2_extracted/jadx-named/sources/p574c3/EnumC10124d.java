package p574c3;

import androidx.glance.appwidget.protobuf.C9123z;

/* JADX INFO: renamed from: c3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC10124d implements C9123z.a {
    UNKNOWN_DIMENSION_TYPE(0),
    EXACT(1),
    WRAP(2),
    FILL(3),
    EXPAND(4),
    UNRECOGNIZED(-1);

    public static final int EXACT_VALUE = 1;
    public static final int EXPAND_VALUE = 4;
    public static final int FILL_VALUE = 3;
    public static final int UNKNOWN_DIMENSION_TYPE_VALUE = 0;
    public static final int WRAP_VALUE = 2;
    private static final C9123z.b<EnumC10124d> internalValueMap = new a();
    private final int value;

    /* JADX INFO: renamed from: c3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C9123z.b<EnumC10124d> {
    }

    EnumC10124d(int i10) {
        this.value = i10;
    }

    @Override // androidx.glance.appwidget.protobuf.C9123z.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
