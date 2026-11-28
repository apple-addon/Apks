package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum H0 extends java.lang.Enum<p466x0.H0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p466x0.H0[] $VALUES = null;
    public static final p466x0.H0 Filled = null;
    public static final p466x0.H0 Outlined = null;

    static {
            x0.H0 r0 = new x0.H0
            java.lang.String r1 = "Filled"
            r2 = 0
            r0.<init>(r1, r2)
            p466x0.H0.Filled = r0
            x0.H0 r1 = new x0.H0
            java.lang.String r2 = "Outlined"
            r3 = 1
            r1.<init>(r2, r3)
            p466x0.H0.Outlined = r1
            x0.H0[] r0 = new p466x0.H0[]{r0, r1}
            p466x0.H0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p466x0.H0.$ENTRIES = r0
            return
    }

    public H0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p466x0.H0 valueOf(java.lang.String r1) {
            java.lang.Class<x0.H0> r0 = p466x0.H0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            x0.H0 r1 = (p466x0.H0) r1
            return r1
    }

    public static p466x0.H0[] values() {
            x0.H0[] r0 = p466x0.H0.$VALUES
            java.lang.Object r0 = r0.clone()
            x0.H0[] r0 = (p466x0.H0[]) r0
            return r0
    }
}
