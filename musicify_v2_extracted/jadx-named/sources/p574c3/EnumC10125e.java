package p574c3;

import androidx.glance.appwidget.protobuf.C9123z;

/* JADX INFO: renamed from: c3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC10125e implements C9123z.a {
    UNSPECIFIED_HORIZONTAL_ALIGNMENT(0),
    START(1),
    CENTER_HORIZONTALLY(2),
    END(3),
    UNRECOGNIZED(-1);

    public static final int CENTER_HORIZONTALLY_VALUE = 2;
    public static final int END_VALUE = 3;
    public static final int START_VALUE = 1;
    public static final int UNSPECIFIED_HORIZONTAL_ALIGNMENT_VALUE = 0;
    private static final C9123z.b<EnumC10125e> internalValueMap = new a();
    private final int value;

    /* JADX INFO: renamed from: c3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C9123z.b<EnumC10125e> {
    }

    EnumC10125e(int i10) {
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
