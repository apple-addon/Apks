package p187ig;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum I extends java.lang.Enum<p187ig.I> implements com.google.crypto.tink.shaded.protobuf.C4873y.a {
    private static final /* synthetic */ p187ig.I[] $VALUES = null;
    public static final p187ig.I CRUNCHY = null;
    public static final int CRUNCHY_VALUE = 4;
    public static final p187ig.I LEGACY = null;
    public static final int LEGACY_VALUE = 2;
    public static final p187ig.I RAW = null;
    public static final int RAW_VALUE = 3;
    public static final p187ig.I TINK = null;
    public static final int TINK_VALUE = 1;
    public static final p187ig.I UNKNOWN_PREFIX = null;
    public static final int UNKNOWN_PREFIX_VALUE = 0;
    public static final p187ig.I UNRECOGNIZED = null;
    private static final com.google.crypto.tink.shaded.protobuf.C4873y.b<p187ig.I> internalValueMap = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.google.crypto.tink.shaded.protobuf.C4873y.b<p187ig.I> {
    }

    static {
            ig.I r0 = new ig.I
            java.lang.String r1 = "UNKNOWN_PREFIX"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p187ig.I.UNKNOWN_PREFIX = r0
            ig.I r1 = new ig.I
            java.lang.String r2 = "TINK"
            r3 = 1
            r1.<init>(r2, r3, r3)
            p187ig.I.TINK = r1
            ig.I r2 = new ig.I
            java.lang.String r3 = "LEGACY"
            r4 = 2
            r2.<init>(r3, r4, r4)
            p187ig.I.LEGACY = r2
            ig.I r3 = new ig.I
            java.lang.String r4 = "RAW"
            r5 = 3
            r3.<init>(r4, r5, r5)
            p187ig.I.RAW = r3
            ig.I r4 = new ig.I
            java.lang.String r5 = "CRUNCHY"
            r6 = 4
            r4.<init>(r5, r6, r6)
            p187ig.I.CRUNCHY = r4
            ig.I r5 = new ig.I
            r6 = -1
            java.lang.String r7 = "UNRECOGNIZED"
            r8 = 5
            r5.<init>(r7, r8, r6)
            p187ig.I.UNRECOGNIZED = r5
            ig.I[] r0 = new p187ig.I[]{r0, r1, r2, r3, r4, r5}
            p187ig.I.$VALUES = r0
            ig.I$a r0 = new ig.I$a
            r0.<init>()
            p187ig.I.internalValueMap = r0
            return
    }

    public I(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p187ig.I a(int r1) {
            if (r1 == 0) goto L1c
            r0 = 1
            if (r1 == r0) goto L19
            r0 = 2
            if (r1 == r0) goto L16
            r0 = 3
            if (r1 == r0) goto L13
            r0 = 4
            if (r1 == r0) goto L10
            r1 = 0
            return r1
        L10:
            ig.I r1 = p187ig.I.CRUNCHY
            return r1
        L13:
            ig.I r1 = p187ig.I.RAW
            return r1
        L16:
            ig.I r1 = p187ig.I.LEGACY
            return r1
        L19:
            ig.I r1 = p187ig.I.TINK
            return r1
        L1c:
            ig.I r1 = p187ig.I.UNKNOWN_PREFIX
            return r1
    }

    public static p187ig.I valueOf(java.lang.String r1) {
            java.lang.Class<ig.I> r0 = p187ig.I.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ig.I r1 = (p187ig.I) r1
            return r1
    }

    public static p187ig.I[] values() {
            ig.I[] r0 = p187ig.I.$VALUES
            java.lang.Object r0 = r0.clone()
            ig.I[] r0 = (p187ig.I[]) r0
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.a
    public final int getNumber() {
            r1 = this;
            ig.I r0 = p187ig.I.UNRECOGNIZED
            if (r1 == r0) goto L7
            int r1 = r1.value
            return r1
        L7:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Can't get the number of an unknown enum value."
            r1.<init>(r0)
            throw r1
    }
}
