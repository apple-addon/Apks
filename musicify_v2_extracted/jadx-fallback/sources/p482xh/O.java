package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum O extends java.lang.Enum<p482xh.O> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p482xh.O[] $VALUES = null;
    public static final p482xh.O Body = null;
    public static final p482xh.O Sheet = null;
    public static final p482xh.O Snackbar = null;
    public static final p482xh.O TopBar = null;

    static {
            xh.O r0 = new xh.O
            java.lang.String r1 = "TopBar"
            r2 = 0
            r0.<init>(r1, r2)
            p482xh.O.TopBar = r0
            xh.O r1 = new xh.O
            java.lang.String r2 = "Body"
            r3 = 1
            r1.<init>(r2, r3)
            p482xh.O.Body = r1
            xh.O r2 = new xh.O
            java.lang.String r3 = "Sheet"
            r4 = 2
            r2.<init>(r3, r4)
            p482xh.O.Sheet = r2
            xh.O r3 = new xh.O
            java.lang.String r4 = "Snackbar"
            r5 = 3
            r3.<init>(r4, r5)
            p482xh.O.Snackbar = r3
            xh.O[] r0 = new p482xh.O[]{r0, r1, r2, r3}
            p482xh.O.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p482xh.O.$ENTRIES = r0
            return
    }

    public O() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p482xh.O valueOf(java.lang.String r1) {
            java.lang.Class<xh.O> r0 = p482xh.O.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            xh.O r1 = (p482xh.O) r1
            return r1
    }

    public static p482xh.O[] values() {
            xh.O[] r0 = p482xh.O.$VALUES
            java.lang.Object r0 = r0.clone()
            xh.O[] r0 = (p482xh.O[]) r0
            return r0
    }
}
