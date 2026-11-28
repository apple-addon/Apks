package p187ig;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum z extends java.lang.Enum<p187ig.z> implements com.google.crypto.tink.shaded.protobuf.C4873y.a {
    private static final /* synthetic */ p187ig.z[] $VALUES = null;
    public static final p187ig.z DESTROYED = null;
    public static final int DESTROYED_VALUE = 3;
    public static final p187ig.z DISABLED = null;
    public static final int DISABLED_VALUE = 2;
    public static final p187ig.z ENABLED = null;
    public static final int ENABLED_VALUE = 1;
    public static final p187ig.z UNKNOWN_STATUS = null;
    public static final int UNKNOWN_STATUS_VALUE = 0;
    public static final p187ig.z UNRECOGNIZED = null;
    private static final com.google.crypto.tink.shaded.protobuf.C4873y.b<p187ig.z> internalValueMap = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.google.crypto.tink.shaded.protobuf.C4873y.b<p187ig.z> {
    }

    static {
            ig.z r0 = new ig.z
            java.lang.String r1 = "UNKNOWN_STATUS"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p187ig.z.UNKNOWN_STATUS = r0
            ig.z r1 = new ig.z
            java.lang.String r2 = "ENABLED"
            r3 = 1
            r1.<init>(r2, r3, r3)
            p187ig.z.ENABLED = r1
            ig.z r2 = new ig.z
            java.lang.String r3 = "DISABLED"
            r4 = 2
            r2.<init>(r3, r4, r4)
            p187ig.z.DISABLED = r2
            ig.z r3 = new ig.z
            java.lang.String r4 = "DESTROYED"
            r5 = 3
            r3.<init>(r4, r5, r5)
            p187ig.z.DESTROYED = r3
            ig.z r4 = new ig.z
            r5 = -1
            java.lang.String r6 = "UNRECOGNIZED"
            r7 = 4
            r4.<init>(r6, r7, r5)
            p187ig.z.UNRECOGNIZED = r4
            ig.z[] r0 = new p187ig.z[]{r0, r1, r2, r3, r4}
            p187ig.z.$VALUES = r0
            ig.z$a r0 = new ig.z$a
            r0.<init>()
            p187ig.z.internalValueMap = r0
            return
    }

    public z(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p187ig.z valueOf(java.lang.String r1) {
            java.lang.Class<ig.z> r0 = p187ig.z.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ig.z r1 = (p187ig.z) r1
            return r1
    }

    public static p187ig.z[] values() {
            ig.z[] r0 = p187ig.z.$VALUES
            java.lang.Object r0 = r0.clone()
            ig.z[] r0 = (p187ig.z[]) r0
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.a
    public final int getNumber() {
            r1 = this;
            ig.z r0 = p187ig.z.UNRECOGNIZED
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
