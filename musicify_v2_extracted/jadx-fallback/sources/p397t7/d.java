package p397t7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum d extends java.lang.Enum<p397t7.d> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p397t7.d[] $VALUES = null;
    public static final p397t7.d Artwork = null;
    public static final p397t7.d ExtendGradient = null;
    public static final p397t7.d PageBackground = null;

    static {
            t7.d r0 = new t7.d
            java.lang.String r1 = "PageBackground"
            r2 = 0
            r0.<init>(r1, r2)
            p397t7.d.PageBackground = r0
            t7.d r1 = new t7.d
            java.lang.String r2 = "Artwork"
            r3 = 1
            r1.<init>(r2, r3)
            p397t7.d.Artwork = r1
            t7.d r2 = new t7.d
            java.lang.String r3 = "ExtendGradient"
            r4 = 2
            r2.<init>(r3, r4)
            p397t7.d.ExtendGradient = r2
            t7.d[] r0 = new p397t7.d[]{r0, r1, r2}
            p397t7.d.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p397t7.d.$ENTRIES = r0
            return
    }

    public d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p397t7.d valueOf(java.lang.String r1) {
            java.lang.Class<t7.d> r0 = p397t7.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            t7.d r1 = (p397t7.d) r1
            return r1
    }

    public static p397t7.d[] values() {
            t7.d[] r0 = p397t7.d.$VALUES
            java.lang.Object r0 = r0.clone()
            t7.d[] r0 = (p397t7.d[]) r0
            return r0
    }
}
