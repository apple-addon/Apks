package p049c3;

import androidx.glance.appwidget.protobuf.C2902z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum c implements C2902z.a {
    UNSPECIFIED_CONTENT_SCALE(0),
    FIT(1),
    CROP(2),
    FILL_BOUNDS(3),
    UNRECOGNIZED(-1);

    public static final int CROP_VALUE = 2;
    public static final int FILL_BOUNDS_VALUE = 3;
    public static final int FIT_VALUE = 1;
    public static final int UNSPECIFIED_CONTENT_SCALE_VALUE = 0;
    private static final C2902z.b<c> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements C2902z.b<c> {
    }

    c(int i10) {
        this.value = i10;
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
