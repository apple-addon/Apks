package p049c3;

import androidx.glance.appwidget.protobuf.C2902z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum j implements C2902z.a {
    DEFAULT_IDENTITY(0),
    BACKGROUND_NODE(1),
    UNRECOGNIZED(-1);

    public static final int BACKGROUND_NODE_VALUE = 1;
    public static final int DEFAULT_IDENTITY_VALUE = 0;
    private static final C2902z.b<j> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements C2902z.b<j> {
    }

    j(int i10) {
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
