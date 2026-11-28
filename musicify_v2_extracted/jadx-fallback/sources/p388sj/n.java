package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum n extends java.lang.Enum<p388sj.n> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p388sj.n[] $VALUES = null;
    public static final p388sj.n STABLE = null;
    public static final p388sj.n UNSTABLE = null;

    static {
            sj.n r0 = new sj.n
            java.lang.String r1 = "STABLE"
            r2 = 0
            r0.<init>(r1, r2)
            p388sj.n.STABLE = r0
            sj.n r1 = new sj.n
            java.lang.String r2 = "UNSTABLE"
            r3 = 1
            r1.<init>(r2, r3)
            p388sj.n.UNSTABLE = r1
            sj.n[] r0 = new p388sj.n[]{r0, r1}
            p388sj.n.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p388sj.n.$ENTRIES = r0
            return
    }

    public n() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p388sj.n valueOf(java.lang.String r1) {
            java.lang.Class<sj.n> r0 = p388sj.n.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            sj.n r1 = (p388sj.n) r1
            return r1
    }

    public static p388sj.n[] values() {
            sj.n[] r0 = p388sj.n.$VALUES
            java.lang.Object r0 = r0.clone()
            sj.n[] r0 = (p388sj.n[]) r0
            return r0
    }
}
