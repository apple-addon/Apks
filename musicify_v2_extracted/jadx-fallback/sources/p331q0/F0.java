package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum F0 extends java.lang.Enum<p331q0.F0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p331q0.F0[] $VALUES = null;
    public static final p331q0.F0 Indefinite = null;
    public static final p331q0.F0 Long = null;
    public static final p331q0.F0 Short = null;

    static {
            q0.F0 r0 = new q0.F0
            java.lang.String r1 = "Short"
            r2 = 0
            r0.<init>(r1, r2)
            p331q0.F0.Short = r0
            q0.F0 r1 = new q0.F0
            java.lang.String r2 = "Long"
            r3 = 1
            r1.<init>(r2, r3)
            p331q0.F0.Long = r1
            q0.F0 r2 = new q0.F0
            java.lang.String r3 = "Indefinite"
            r4 = 2
            r2.<init>(r3, r4)
            p331q0.F0.Indefinite = r2
            q0.F0[] r0 = new p331q0.F0[]{r0, r1, r2}
            p331q0.F0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p331q0.F0.$ENTRIES = r0
            return
    }

    public F0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p331q0.F0 valueOf(java.lang.String r1) {
            java.lang.Class<q0.F0> r0 = p331q0.F0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            q0.F0 r1 = (p331q0.F0) r1
            return r1
    }

    public static p331q0.F0[] values() {
            q0.F0[] r0 = p331q0.F0.$VALUES
            java.lang.Object r0 = r0.clone()
            q0.F0[] r0 = (p331q0.F0[]) r0
            return r0
    }
}
