package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum q extends java.lang.Enum<Gj.q> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Gj.q[] $VALUES = null;
    public static final Gj.q CANON_EQ = null;
    public static final Gj.q COMMENTS = null;
    public static final Gj.q DOT_MATCHES_ALL = null;
    public static final Gj.q IGNORE_CASE = null;
    public static final Gj.q LITERAL = null;
    public static final Gj.q MULTILINE = null;
    public static final Gj.q UNIX_LINES = null;
    private final int mask;
    private final int value;

    static {
            Gj.q r0 = new Gj.q
            java.lang.String r1 = "IGNORE_CASE"
            r2 = 0
            r3 = 2
            r0.<init>(r1, r2, r3)
            Gj.q.IGNORE_CASE = r0
            Gj.q r1 = new Gj.q
            r2 = 8
            java.lang.String r4 = "MULTILINE"
            r5 = 1
            r1.<init>(r4, r5, r2)
            Gj.q.MULTILINE = r1
            Gj.q r2 = new Gj.q
            java.lang.String r4 = "LITERAL"
            r6 = 16
            r2.<init>(r4, r3, r6)
            Gj.q.LITERAL = r2
            Gj.q r3 = new Gj.q
            java.lang.String r4 = "UNIX_LINES"
            r6 = 3
            r3.<init>(r4, r6, r5)
            Gj.q.UNIX_LINES = r3
            Gj.q r4 = new Gj.q
            java.lang.String r5 = "COMMENTS"
            r6 = 4
            r4.<init>(r5, r6, r6)
            Gj.q.COMMENTS = r4
            Gj.q r5 = new Gj.q
            r6 = 5
            r7 = 32
            java.lang.String r8 = "DOT_MATCHES_ALL"
            r5.<init>(r8, r6, r7)
            Gj.q.DOT_MATCHES_ALL = r5
            Gj.q r6 = new Gj.q
            r7 = 6
            r8 = 128(0x80, float:1.8E-43)
            java.lang.String r9 = "CANON_EQ"
            r6.<init>(r9, r7, r8)
            Gj.q.CANON_EQ = r6
            Gj.q[] r0 = new Gj.q[]{r0, r1, r2, r3, r4, r5, r6}
            Gj.q.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Gj.q.$ENTRIES = r0
            return
    }

    public q() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public q(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            r0.mask = r3
            return
    }

    public static Gj.q valueOf(java.lang.String r1) {
            java.lang.Class<Gj.q> r0 = Gj.q.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Gj.q r1 = (Gj.q) r1
            return r1
    }

    public static Gj.q[] values() {
            Gj.q[] r0 = Gj.q.$VALUES
            java.lang.Object r0 = r0.clone()
            Gj.q[] r0 = (Gj.q[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
