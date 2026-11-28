package p696ig;

import com.google.crypto.tink.shaded.protobuf.C17776y;

/* JADX INFO: renamed from: ig.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC19207u implements C17776y.a {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    UNRECOGNIZED(-1);

    public static final int SHA1_VALUE = 1;
    public static final int SHA256_VALUE = 3;
    public static final int SHA384_VALUE = 2;
    public static final int SHA512_VALUE = 4;
    public static final int UNKNOWN_HASH_VALUE = 0;
    private static final C17776y.b<EnumC19207u> internalValueMap = new a();
    private final int value;

    /* JADX INFO: renamed from: ig.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C17776y.b<EnumC19207u> {
    }

    EnumC19207u(int i10) {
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
