package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum G extends java.lang.Enum<S.G> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ S.G[] $VALUES = null;
    public static final S.G Both = null;
    public static final S.G Horizontal = null;
    public static final S.G Vertical = null;

    static {
            S.G r0 = new S.G
            java.lang.String r1 = "Vertical"
            r2 = 0
            r0.<init>(r1, r2)
            S.G.Vertical = r0
            S.G r1 = new S.G
            java.lang.String r2 = "Horizontal"
            r3 = 1
            r1.<init>(r2, r3)
            S.G.Horizontal = r1
            S.G r2 = new S.G
            java.lang.String r3 = "Both"
            r4 = 2
            r2.<init>(r3, r4)
            S.G.Both = r2
            S.G[] r0 = new S.G[]{r0, r1, r2}
            S.G.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            S.G.$ENTRIES = r0
            return
    }

    public G() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static S.G valueOf(java.lang.String r1) {
            java.lang.Class<S.G> r0 = S.G.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            S.G r1 = (S.G) r1
            return r1
    }

    public static S.G[] values() {
            S.G[] r0 = S.G.$VALUES
            java.lang.Object r0 = r0.clone()
            S.G[] r0 = (S.G[]) r0
            return r0
    }
}
