package p696ig;

import com.google.crypto.tink.shaded.protobuf.C17776y;

/* JADX INFO: renamed from: ig.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC19183I implements C17776y.a {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);

    public static final int CRUNCHY_VALUE = 4;
    public static final int LEGACY_VALUE = 2;
    public static final int RAW_VALUE = 3;
    public static final int TINK_VALUE = 1;
    public static final int UNKNOWN_PREFIX_VALUE = 0;
    private static final C17776y.b<EnumC19183I> internalValueMap = new a();
    private final int value;

    /* JADX INFO: renamed from: ig.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C17776y.b<EnumC19183I> {
    }

    EnumC19183I(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC19183I m25457a(int i10) {
        if (i10 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i10 == 1) {
            return TINK;
        }
        if (i10 == 2) {
            return LEGACY;
        }
        if (i10 == 3) {
            return RAW;
        }
        if (i10 != 4) {
            return null;
        }
        return CRUNCHY;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C17776y.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
