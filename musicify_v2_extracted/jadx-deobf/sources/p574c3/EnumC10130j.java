package p574c3;

import androidx.glance.appwidget.protobuf.C9123z;

/* JADX INFO: renamed from: c3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC10130j implements C9123z.a {
    DEFAULT_IDENTITY(0),
    BACKGROUND_NODE(1),
    UNRECOGNIZED(-1);

    public static final int BACKGROUND_NODE_VALUE = 1;
    public static final int DEFAULT_IDENTITY_VALUE = 0;
    private static final C9123z.b<EnumC10130j> internalValueMap = new a();
    private final int value;

    /* JADX INFO: renamed from: c3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C9123z.b<EnumC10130j> {
    }

    EnumC10130j(int i10) {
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
