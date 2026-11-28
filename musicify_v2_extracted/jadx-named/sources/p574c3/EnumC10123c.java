package p574c3;

import androidx.glance.appwidget.protobuf.C9123z;

/* JADX INFO: renamed from: c3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC10123c implements C9123z.a {
    UNSPECIFIED_CONTENT_SCALE(0),
    FIT(1),
    CROP(2),
    FILL_BOUNDS(3),
    UNRECOGNIZED(-1);

    public static final int CROP_VALUE = 2;
    public static final int FILL_BOUNDS_VALUE = 3;
    public static final int FIT_VALUE = 1;
    public static final int UNSPECIFIED_CONTENT_SCALE_VALUE = 0;
    private static final C9123z.b<EnumC10123c> internalValueMap = new a();
    private final int value;

    /* JADX INFO: renamed from: c3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C9123z.b<EnumC10123c> {
    }

    EnumC10123c(int i10) {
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
