package p211jj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum b extends java.lang.Enum<p211jj.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p211jj.b[] $VALUES = null;
    public static final p211jj.b ERROR = null;
    public static final p211jj.b HIDDEN = null;
    public static final p211jj.b WARNING = null;

    static {
            jj.b r0 = new jj.b
            java.lang.String r1 = "WARNING"
            r2 = 0
            r0.<init>(r1, r2)
            p211jj.b.WARNING = r0
            jj.b r1 = new jj.b
            java.lang.String r2 = "ERROR"
            r3 = 1
            r1.<init>(r2, r3)
            p211jj.b.ERROR = r1
            jj.b r2 = new jj.b
            java.lang.String r3 = "HIDDEN"
            r4 = 2
            r2.<init>(r3, r4)
            p211jj.b.HIDDEN = r2
            jj.b[] r0 = new p211jj.b[]{r0, r1, r2}
            p211jj.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p211jj.b.$ENTRIES = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p211jj.b valueOf(java.lang.String r1) {
            java.lang.Class<jj.b> r0 = p211jj.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            jj.b r1 = (p211jj.b) r1
            return r1
    }

    public static p211jj.b[] values() {
            jj.b[] r0 = p211jj.b.$VALUES
            java.lang.Object r0 = r0.clone()
            jj.b[] r0 = (p211jj.b[]) r0
            return r0
    }
}
