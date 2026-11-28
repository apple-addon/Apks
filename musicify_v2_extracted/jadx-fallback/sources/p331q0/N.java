package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum N extends java.lang.Enum<p331q0.N> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p331q0.N[] $VALUES = null;
    public static final p331q0.N Closed = null;
    public static final p331q0.N Open = null;

    static {
            q0.N r0 = new q0.N
            java.lang.String r1 = "Closed"
            r2 = 0
            r0.<init>(r1, r2)
            p331q0.N.Closed = r0
            q0.N r1 = new q0.N
            java.lang.String r2 = "Open"
            r3 = 1
            r1.<init>(r2, r3)
            p331q0.N.Open = r1
            q0.N[] r0 = new p331q0.N[]{r0, r1}
            p331q0.N.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p331q0.N.$ENTRIES = r0
            return
    }

    public N() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p331q0.N valueOf(java.lang.String r1) {
            java.lang.Class<q0.N> r0 = p331q0.N.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            q0.N r1 = (p331q0.N) r1
            return r1
    }

    public static p331q0.N[] values() {
            q0.N[] r0 = p331q0.N.$VALUES
            java.lang.Object r0 = r0.clone()
            q0.N[] r0 = (p331q0.N[]) r0
            return r0
    }
}
