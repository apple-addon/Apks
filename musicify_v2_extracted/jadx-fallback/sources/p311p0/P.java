package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum P extends java.lang.Enum<p311p0.P> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p311p0.P[] $VALUES = null;
    public static final p311p0.P Left = null;
    public static final p311p0.P Middle = null;
    public static final p311p0.P Right = null;

    static {
            p0.P r0 = new p0.P
            java.lang.String r1 = "Left"
            r2 = 0
            r0.<init>(r1, r2)
            p311p0.P.Left = r0
            p0.P r1 = new p0.P
            java.lang.String r2 = "Middle"
            r3 = 1
            r1.<init>(r2, r3)
            p311p0.P.Middle = r1
            p0.P r2 = new p0.P
            java.lang.String r3 = "Right"
            r4 = 2
            r2.<init>(r3, r4)
            p311p0.P.Right = r2
            p0.P[] r0 = new p311p0.P[]{r0, r1, r2}
            p311p0.P.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p311p0.P.$ENTRIES = r0
            return
    }

    public P() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p311p0.P valueOf(java.lang.String r1) {
            java.lang.Class<p0.P> r0 = p311p0.P.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            p0.P r1 = (p311p0.P) r1
            return r1
    }

    public static p311p0.P[] values() {
            p0.P[] r0 = p311p0.P.$VALUES
            java.lang.Object r0 = r0.clone()
            p0.P[] r0 = (p311p0.P[]) r0
            return r0
    }
}
