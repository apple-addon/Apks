package p435v7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum G extends java.lang.Enum<p435v7.G> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p435v7.G[] $VALUES = null;
    public static final p435v7.G Compact = null;
    public static final p435v7.G Wide = null;

    static {
            v7.G r0 = new v7.G
            java.lang.String r1 = "Compact"
            r2 = 0
            r0.<init>(r1, r2)
            p435v7.G.Compact = r0
            v7.G r1 = new v7.G
            java.lang.String r2 = "Wide"
            r3 = 1
            r1.<init>(r2, r3)
            p435v7.G.Wide = r1
            v7.G[] r0 = new p435v7.G[]{r0, r1}
            p435v7.G.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p435v7.G.$ENTRIES = r0
            return
    }

    public G() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p435v7.G valueOf(java.lang.String r1) {
            java.lang.Class<v7.G> r0 = p435v7.G.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            v7.G r1 = (p435v7.G) r1
            return r1
    }

    public static p435v7.G[] values() {
            v7.G[] r0 = p435v7.G.$VALUES
            java.lang.Object r0 = r0.clone()
            v7.G[] r0 = (p435v7.G[]) r0
            return r0
    }
}
