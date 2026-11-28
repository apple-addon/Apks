package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum A0 extends java.lang.Enum<p331q0.A0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p331q0.A0[] $VALUES = null;
    public static final p331q0.A0 BottomBar = null;
    public static final p331q0.A0 Fab = null;
    public static final p331q0.A0 MainContent = null;
    public static final p331q0.A0 Snackbar = null;
    public static final p331q0.A0 TopBar = null;

    static {
            q0.A0 r0 = new q0.A0
            java.lang.String r1 = "TopBar"
            r2 = 0
            r0.<init>(r1, r2)
            p331q0.A0.TopBar = r0
            q0.A0 r1 = new q0.A0
            java.lang.String r2 = "MainContent"
            r3 = 1
            r1.<init>(r2, r3)
            p331q0.A0.MainContent = r1
            q0.A0 r2 = new q0.A0
            java.lang.String r3 = "Snackbar"
            r4 = 2
            r2.<init>(r3, r4)
            p331q0.A0.Snackbar = r2
            q0.A0 r3 = new q0.A0
            java.lang.String r4 = "Fab"
            r5 = 3
            r3.<init>(r4, r5)
            p331q0.A0.Fab = r3
            q0.A0 r4 = new q0.A0
            java.lang.String r5 = "BottomBar"
            r6 = 4
            r4.<init>(r5, r6)
            p331q0.A0.BottomBar = r4
            q0.A0[] r0 = new p331q0.A0[]{r0, r1, r2, r3, r4}
            p331q0.A0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p331q0.A0.$ENTRIES = r0
            return
    }

    public A0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p331q0.A0 valueOf(java.lang.String r1) {
            java.lang.Class<q0.A0> r0 = p331q0.A0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            q0.A0 r1 = (p331q0.A0) r1
            return r1
    }

    public static p331q0.A0[] values() {
            q0.A0[] r0 = p331q0.A0.$VALUES
            java.lang.Object r0 = r0.clone()
            q0.A0[] r0 = (p331q0.A0[]) r0
            return r0
    }
}
