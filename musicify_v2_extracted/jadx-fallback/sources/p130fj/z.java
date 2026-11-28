package p130fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum z extends java.lang.Enum<p130fj.z> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p130fj.z[] $VALUES = null;
    public static final p130fj.z RENDER_OPEN = null;
    public static final p130fj.z RENDER_OPEN_OVERRIDE = null;
    public static final p130fj.z RENDER_OVERRIDE = null;

    static {
            fj.z r0 = new fj.z
            java.lang.String r1 = "RENDER_OVERRIDE"
            r2 = 0
            r0.<init>(r1, r2)
            p130fj.z.RENDER_OVERRIDE = r0
            fj.z r1 = new fj.z
            java.lang.String r2 = "RENDER_OPEN"
            r3 = 1
            r1.<init>(r2, r3)
            p130fj.z.RENDER_OPEN = r1
            fj.z r2 = new fj.z
            java.lang.String r3 = "RENDER_OPEN_OVERRIDE"
            r4 = 2
            r2.<init>(r3, r4)
            p130fj.z.RENDER_OPEN_OVERRIDE = r2
            fj.z[] r0 = new p130fj.z[]{r0, r1, r2}
            p130fj.z.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p130fj.z.$ENTRIES = r0
            return
    }

    public z() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p130fj.z valueOf(java.lang.String r1) {
            java.lang.Class<fj.z> r0 = p130fj.z.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            fj.z r1 = (p130fj.z) r1
            return r1
    }

    public static p130fj.z[] values() {
            fj.z[] r0 = p130fj.z.$VALUES
            java.lang.Object r0 = r0.clone()
            fj.z[] r0 = (p130fj.z[]) r0
            return r0
    }
}
