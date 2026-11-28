package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum b extends java.lang.Enum<p178i6.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p178i6.b[] $VALUES = null;
    public static final p178i6.b DISABLED = null;
    public static final p178i6.b ENABLED = null;
    public static final p178i6.b READ_ONLY = null;
    public static final p178i6.b WRITE_ONLY = null;
    private final boolean readEnabled;
    private final boolean writeEnabled;

    static {
            i6.b r0 = new i6.b
            java.lang.String r1 = "ENABLED"
            r2 = 0
            r3 = 1
            r0.<init>(r2, r1, r3, r3)
            p178i6.b.ENABLED = r0
            i6.b r1 = new i6.b
            java.lang.String r4 = "READ_ONLY"
            r1.<init>(r3, r4, r3, r2)
            p178i6.b.READ_ONLY = r1
            i6.b r4 = new i6.b
            java.lang.String r5 = "WRITE_ONLY"
            r6 = 2
            r4.<init>(r6, r5, r2, r3)
            p178i6.b.WRITE_ONLY = r4
            i6.b r3 = new i6.b
            java.lang.String r5 = "DISABLED"
            r6 = 3
            r3.<init>(r6, r5, r2, r2)
            p178i6.b.DISABLED = r3
            i6.b[] r0 = new p178i6.b[]{r0, r1, r4, r3}
            p178i6.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p178i6.b.$ENTRIES = r0
            return
    }

    public b(int r1, java.lang.String r2, boolean r3, boolean r4) {
            r0 = this;
            r0.<init>(r2, r1)
            r0.readEnabled = r3
            r0.writeEnabled = r4
            return
    }

    public static p178i6.b valueOf(java.lang.String r1) {
            java.lang.Class<i6.b> r0 = p178i6.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            i6.b r1 = (p178i6.b) r1
            return r1
    }

    public static p178i6.b[] values() {
            i6.b[] r0 = p178i6.b.$VALUES
            java.lang.Object r0 = r0.clone()
            i6.b[] r0 = (p178i6.b[]) r0
            return r0
    }

    public final boolean a() {
            r0 = this;
            boolean r0 = r0.readEnabled
            return r0
    }

    public final boolean e() {
            r0 = this;
            boolean r0 = r0.writeEnabled
            return r0
    }
}
