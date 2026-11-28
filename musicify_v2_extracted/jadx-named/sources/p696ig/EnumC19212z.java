package p696ig;

import com.google.crypto.tink.shaded.protobuf.C17776y;

/* JADX INFO: renamed from: ig.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC19212z implements C17776y.a {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);

    public static final int DESTROYED_VALUE = 3;
    public static final int DISABLED_VALUE = 2;
    public static final int ENABLED_VALUE = 1;
    public static final int UNKNOWN_STATUS_VALUE = 0;
    private static final C17776y.b<EnumC19212z> internalValueMap = new a();
    private final int value;

    /* JADX INFO: renamed from: ig.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C17776y.b<EnumC19212z> {
    }

    EnumC19212z(int i10) {
        this.value = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C17776y.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
