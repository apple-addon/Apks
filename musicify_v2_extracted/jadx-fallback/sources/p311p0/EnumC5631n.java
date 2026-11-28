package p311p0;

/* JADX INFO: renamed from: p0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC5631n extends java.lang.Enum<p311p0.EnumC5631n> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p311p0.EnumC5631n[] $VALUES = null;
    public static final p311p0.EnumC5631n COLLAPSED = null;
    public static final p311p0.EnumC5631n CROSSED = null;
    public static final p311p0.EnumC5631n NOT_CROSSED = null;

    static {
            p0.n r0 = new p0.n
            java.lang.String r1 = "CROSSED"
            r2 = 0
            r0.<init>(r1, r2)
            p311p0.EnumC5631n.CROSSED = r0
            p0.n r1 = new p0.n
            java.lang.String r2 = "NOT_CROSSED"
            r3 = 1
            r1.<init>(r2, r3)
            p311p0.EnumC5631n.NOT_CROSSED = r1
            p0.n r2 = new p0.n
            java.lang.String r3 = "COLLAPSED"
            r4 = 2
            r2.<init>(r3, r4)
            p311p0.EnumC5631n.COLLAPSED = r2
            p0.n[] r0 = new p311p0.EnumC5631n[]{r0, r1, r2}
            p311p0.EnumC5631n.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p311p0.EnumC5631n.$ENTRIES = r0
            return
    }

    public EnumC5631n() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p311p0.EnumC5631n valueOf(java.lang.String r1) {
            java.lang.Class<p0.n> r0 = p311p0.EnumC5631n.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            p0.n r1 = (p311p0.EnumC5631n) r1
            return r1
    }

    public static p311p0.EnumC5631n[] values() {
            p0.n[] r0 = p311p0.EnumC5631n.$VALUES
            java.lang.Object r0 = r0.clone()
            p0.n[] r0 = (p311p0.EnumC5631n[]) r0
            return r0
    }
}
