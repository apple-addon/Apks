package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum G extends java.lang.Enum<X2.G> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ X2.G[] $VALUES = null;
    public static final X2.G Gone = null;
    public static final X2.G Invisible = null;
    public static final X2.G Visible = null;

    static {
            X2.G r0 = new X2.G
            java.lang.String r1 = "Visible"
            r2 = 0
            r0.<init>(r1, r2)
            X2.G.Visible = r0
            X2.G r1 = new X2.G
            java.lang.String r2 = "Invisible"
            r3 = 1
            r1.<init>(r2, r3)
            X2.G.Invisible = r1
            X2.G r2 = new X2.G
            java.lang.String r3 = "Gone"
            r4 = 2
            r2.<init>(r3, r4)
            X2.G.Gone = r2
            X2.G[] r0 = new X2.G[]{r0, r1, r2}
            X2.G.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            X2.G.$ENTRIES = r0
            return
    }

    public G() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static X2.G valueOf(java.lang.String r1) {
            java.lang.Class<X2.G> r0 = X2.G.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            X2.G r1 = (X2.G) r1
            return r1
    }

    public static X2.G[] values() {
            X2.G[] r0 = X2.G.$VALUES
            java.lang.Object r0 = r0.clone()
            X2.G[] r0 = (X2.G[]) r0
            return r0
    }
}
