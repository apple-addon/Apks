package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum Q3 extends java.lang.Enum<p446w0.Q3> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p446w0.Q3[] $VALUES = null;
    public static final p446w0.Q3 BottomBar = null;
    public static final p446w0.Q3 Fab = null;
    public static final p446w0.Q3 MainContent = null;
    public static final p446w0.Q3 Snackbar = null;
    public static final p446w0.Q3 TopBar = null;

    static {
            w0.Q3 r0 = new w0.Q3
            java.lang.String r1 = "TopBar"
            r2 = 0
            r0.<init>(r1, r2)
            p446w0.Q3.TopBar = r0
            w0.Q3 r1 = new w0.Q3
            java.lang.String r2 = "MainContent"
            r3 = 1
            r1.<init>(r2, r3)
            p446w0.Q3.MainContent = r1
            w0.Q3 r2 = new w0.Q3
            java.lang.String r3 = "Snackbar"
            r4 = 2
            r2.<init>(r3, r4)
            p446w0.Q3.Snackbar = r2
            w0.Q3 r3 = new w0.Q3
            java.lang.String r4 = "Fab"
            r5 = 3
            r3.<init>(r4, r5)
            p446w0.Q3.Fab = r3
            w0.Q3 r4 = new w0.Q3
            java.lang.String r5 = "BottomBar"
            r6 = 4
            r4.<init>(r5, r6)
            p446w0.Q3.BottomBar = r4
            w0.Q3[] r0 = new p446w0.Q3[]{r0, r1, r2, r3, r4}
            p446w0.Q3.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p446w0.Q3.$ENTRIES = r0
            return
    }

    public Q3() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p446w0.Q3 valueOf(java.lang.String r1) {
            java.lang.Class<w0.Q3> r0 = p446w0.Q3.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            w0.Q3 r1 = (p446w0.Q3) r1
            return r1
    }

    public static p446w0.Q3[] values() {
            w0.Q3[] r0 = p446w0.Q3.$VALUES
            java.lang.Object r0 = r0.clone()
            w0.Q3[] r0 = (p446w0.Q3[]) r0
            return r0
    }
}
