package p445vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum t extends java.lang.Enum<p445vi.t> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p445vi.t[] $VALUES = null;
    public static final p445vi.t INTERNAL = null;
    public static final p445vi.t PRIVATE = null;
    public static final p445vi.t PROTECTED = null;
    public static final p445vi.t PUBLIC = null;

    static {
            vi.t r0 = new vi.t
            java.lang.String r1 = "PUBLIC"
            r2 = 0
            r0.<init>(r1, r2)
            p445vi.t.PUBLIC = r0
            vi.t r1 = new vi.t
            java.lang.String r2 = "PROTECTED"
            r3 = 1
            r1.<init>(r2, r3)
            p445vi.t.PROTECTED = r1
            vi.t r2 = new vi.t
            java.lang.String r3 = "INTERNAL"
            r4 = 2
            r2.<init>(r3, r4)
            p445vi.t.INTERNAL = r2
            vi.t r3 = new vi.t
            java.lang.String r4 = "PRIVATE"
            r5 = 3
            r3.<init>(r4, r5)
            p445vi.t.PRIVATE = r3
            vi.t[] r0 = new p445vi.t[]{r0, r1, r2, r3}
            p445vi.t.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p445vi.t.$ENTRIES = r0
            return
    }

    public t() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p445vi.t valueOf(java.lang.String r1) {
            java.lang.Class<vi.t> r0 = p445vi.t.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            vi.t r1 = (p445vi.t) r1
            return r1
    }

    public static p445vi.t[] values() {
            vi.t[] r0 = p445vi.t.$VALUES
            java.lang.Object r0 = r0.clone()
            vi.t[] r0 = (p445vi.t[]) r0
            return r0
    }
}
