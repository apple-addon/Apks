package p251m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum L extends java.lang.Enum<p251m0.L> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p251m0.L[] $VALUES = null;
    public static final p251m0.L Cursor = null;
    public static final p251m0.L None = null;
    public static final p251m0.L Selection = null;

    static {
            m0.L r0 = new m0.L
            java.lang.String r1 = "None"
            r2 = 0
            r0.<init>(r1, r2)
            p251m0.L.None = r0
            m0.L r1 = new m0.L
            java.lang.String r2 = "Cursor"
            r3 = 1
            r1.<init>(r2, r3)
            p251m0.L.Cursor = r1
            m0.L r2 = new m0.L
            java.lang.String r3 = "Selection"
            r4 = 2
            r2.<init>(r3, r4)
            p251m0.L.Selection = r2
            m0.L[] r0 = new p251m0.L[]{r0, r1, r2}
            p251m0.L.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p251m0.L.$ENTRIES = r0
            return
    }

    public L() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p251m0.L valueOf(java.lang.String r1) {
            java.lang.Class<m0.L> r0 = p251m0.L.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            m0.L r1 = (p251m0.L) r1
            return r1
    }

    public static p251m0.L[] values() {
            m0.L[] r0 = p251m0.L.$VALUES
            java.lang.Object r0 = r0.clone()
            m0.L[] r0 = (p251m0.L[]) r0
            return r0
    }
}
