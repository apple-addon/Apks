package p187ig;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum u extends java.lang.Enum<p187ig.u> implements com.google.crypto.tink.shaded.protobuf.C4873y.a {
    private static final /* synthetic */ p187ig.u[] $VALUES = null;
    public static final p187ig.u SHA1 = null;
    public static final int SHA1_VALUE = 1;
    public static final p187ig.u SHA256 = null;
    public static final int SHA256_VALUE = 3;
    public static final p187ig.u SHA384 = null;
    public static final int SHA384_VALUE = 2;
    public static final p187ig.u SHA512 = null;
    public static final int SHA512_VALUE = 4;
    public static final p187ig.u UNKNOWN_HASH = null;
    public static final int UNKNOWN_HASH_VALUE = 0;
    public static final p187ig.u UNRECOGNIZED = null;
    private static final com.google.crypto.tink.shaded.protobuf.C4873y.b<p187ig.u> internalValueMap = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.google.crypto.tink.shaded.protobuf.C4873y.b<p187ig.u> {
    }

    static {
            ig.u r0 = new ig.u
            java.lang.String r1 = "UNKNOWN_HASH"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p187ig.u.UNKNOWN_HASH = r0
            ig.u r1 = new ig.u
            java.lang.String r2 = "SHA1"
            r3 = 1
            r1.<init>(r2, r3, r3)
            p187ig.u.SHA1 = r1
            ig.u r2 = new ig.u
            java.lang.String r3 = "SHA384"
            r4 = 2
            r2.<init>(r3, r4, r4)
            p187ig.u.SHA384 = r2
            ig.u r3 = new ig.u
            java.lang.String r4 = "SHA256"
            r5 = 3
            r3.<init>(r4, r5, r5)
            p187ig.u.SHA256 = r3
            ig.u r4 = new ig.u
            java.lang.String r5 = "SHA512"
            r6 = 4
            r4.<init>(r5, r6, r6)
            p187ig.u.SHA512 = r4
            ig.u r5 = new ig.u
            r6 = -1
            java.lang.String r7 = "UNRECOGNIZED"
            r8 = 5
            r5.<init>(r7, r8, r6)
            p187ig.u.UNRECOGNIZED = r5
            ig.u[] r0 = new p187ig.u[]{r0, r1, r2, r3, r4, r5}
            p187ig.u.$VALUES = r0
            ig.u$a r0 = new ig.u$a
            r0.<init>()
            p187ig.u.internalValueMap = r0
            return
    }

    public u(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p187ig.u valueOf(java.lang.String r1) {
            java.lang.Class<ig.u> r0 = p187ig.u.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ig.u r1 = (p187ig.u) r1
            return r1
    }

    public static p187ig.u[] values() {
            ig.u[] r0 = p187ig.u.$VALUES
            java.lang.Object r0 = r0.clone()
            ig.u[] r0 = (p187ig.u[]) r0
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.a
    public final int getNumber() {
            r1 = this;
            ig.u r0 = p187ig.u.UNRECOGNIZED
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
