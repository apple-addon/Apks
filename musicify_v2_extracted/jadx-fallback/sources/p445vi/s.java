package p445vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum s extends java.lang.Enum<p445vi.s> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p445vi.s[] $VALUES = null;
    public static final p445vi.s IN = null;
    public static final p445vi.s INVARIANT = null;
    public static final p445vi.s OUT = null;

    static {
            vi.s r0 = new vi.s
            java.lang.String r1 = "INVARIANT"
            r2 = 0
            r0.<init>(r1, r2)
            p445vi.s.INVARIANT = r0
            vi.s r1 = new vi.s
            java.lang.String r2 = "IN"
            r3 = 1
            r1.<init>(r2, r3)
            p445vi.s.IN = r1
            vi.s r2 = new vi.s
            java.lang.String r3 = "OUT"
            r4 = 2
            r2.<init>(r3, r4)
            p445vi.s.OUT = r2
            vi.s[] r0 = new p445vi.s[]{r0, r1, r2}
            p445vi.s.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p445vi.s.$ENTRIES = r0
            return
    }

    public s() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p445vi.s valueOf(java.lang.String r1) {
            java.lang.Class<vi.s> r0 = p445vi.s.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            vi.s r1 = (p445vi.s) r1
            return r1
    }

    public static p445vi.s[] values() {
            vi.s[] r0 = p445vi.s.$VALUES
            java.lang.Object r0 = r0.clone()
            vi.s[] r0 = (p445vi.s[]) r0
            return r0
    }
}
