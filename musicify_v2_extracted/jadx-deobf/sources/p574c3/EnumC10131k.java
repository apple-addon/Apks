package p574c3;

import androidx.glance.appwidget.protobuf.C9123z;

/* JADX INFO: renamed from: c3.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC10131k implements C9123z.a {
    UNSPECIFIED_VERTICAL_ALIGNMENT(0),
    TOP(1),
    CENTER_VERTICALLY(2),
    BOTTOM(3),
    UNRECOGNIZED(-1);

    public static final int BOTTOM_VALUE = 3;
    public static final int CENTER_VERTICALLY_VALUE = 2;
    public static final int TOP_VALUE = 1;
    public static final int UNSPECIFIED_VERTICAL_ALIGNMENT_VALUE = 0;
    private static final C9123z.b<EnumC10131k> internalValueMap = new a();
    private final int value;

    /* JADX INFO: renamed from: c3.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C9123z.b<EnumC10131k> {
    }

    EnumC10131k(int i10) {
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
