package p484xj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum b extends java.lang.Enum<p484xj.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p484xj.b[] $VALUES = null;
    public static final p484xj.b FOR_INCORPORATION = null;
    public static final p484xj.b FOR_SUBTYPING = null;
    public static final p484xj.b FROM_EXPRESSION = null;

    static {
            xj.b r0 = new xj.b
            java.lang.String r1 = "FOR_SUBTYPING"
            r2 = 0
            r0.<init>(r1, r2)
            p484xj.b.FOR_SUBTYPING = r0
            xj.b r1 = new xj.b
            java.lang.String r2 = "FOR_INCORPORATION"
            r3 = 1
            r1.<init>(r2, r3)
            p484xj.b.FOR_INCORPORATION = r1
            xj.b r2 = new xj.b
            java.lang.String r3 = "FROM_EXPRESSION"
            r4 = 2
            r2.<init>(r3, r4)
            p484xj.b.FROM_EXPRESSION = r2
            xj.b[] r0 = new p484xj.b[]{r0, r1, r2}
            p484xj.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p484xj.b.$ENTRIES = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p484xj.b valueOf(java.lang.String r1) {
            java.lang.Class<xj.b> r0 = p484xj.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            xj.b r1 = (p484xj.b) r1
            return r1
    }

    public static p484xj.b[] values() {
            xj.b[] r0 = p484xj.b.$VALUES
            java.lang.Object r0 = r0.clone()
            xj.b[] r0 = (p484xj.b[]) r0
            return r0
    }
}
