package M6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum b extends java.lang.Enum<M6.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ M6.b[] $VALUES = null;
    public static final M6.b ASSET = null;
    public static final M6.b LYRICS = null;

    static {
            M6.b r0 = new M6.b
            java.lang.String r1 = "ASSET"
            r2 = 0
            r0.<init>(r1, r2)
            M6.b.ASSET = r0
            M6.b r1 = new M6.b
            java.lang.String r2 = "LYRICS"
            r3 = 1
            r1.<init>(r2, r3)
            M6.b.LYRICS = r1
            M6.b[] r0 = new M6.b[]{r0, r1}
            M6.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            M6.b.$ENTRIES = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static M6.b valueOf(java.lang.String r1) {
            java.lang.Class<M6.b> r0 = M6.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            M6.b r1 = (M6.b) r1
            return r1
    }

    public static M6.b[] values() {
            M6.b[] r0 = M6.b.$VALUES
            java.lang.Object r0 = r0.clone()
            M6.b[] r0 = (M6.b[]) r0
            return r0
    }
}
