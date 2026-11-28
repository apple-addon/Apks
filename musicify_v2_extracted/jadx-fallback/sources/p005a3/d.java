package p005a3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum d extends java.lang.Enum<p005a3.d> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p005a3.d[] $VALUES = null;
    public static final p005a3.d ACTIVITY = null;
    public static final p005a3.d BROADCAST = null;
    public static final p005a3.d CALLBACK = null;
    public static final p005a3.d FOREGROUND_SERVICE = null;
    public static final p005a3.d SERVICE = null;

    static {
            a3.d r0 = new a3.d
            java.lang.String r1 = "ACTIVITY"
            r2 = 0
            r0.<init>(r1, r2)
            p005a3.d.ACTIVITY = r0
            a3.d r1 = new a3.d
            java.lang.String r2 = "BROADCAST"
            r3 = 1
            r1.<init>(r2, r3)
            p005a3.d.BROADCAST = r1
            a3.d r2 = new a3.d
            java.lang.String r3 = "SERVICE"
            r4 = 2
            r2.<init>(r3, r4)
            p005a3.d.SERVICE = r2
            a3.d r3 = new a3.d
            java.lang.String r4 = "FOREGROUND_SERVICE"
            r5 = 3
            r3.<init>(r4, r5)
            p005a3.d.FOREGROUND_SERVICE = r3
            a3.d r4 = new a3.d
            java.lang.String r5 = "CALLBACK"
            r6 = 4
            r4.<init>(r5, r6)
            p005a3.d.CALLBACK = r4
            a3.d[] r0 = new p005a3.d[]{r0, r1, r2, r3, r4}
            p005a3.d.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p005a3.d.$ENTRIES = r0
            return
    }

    public d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p005a3.d valueOf(java.lang.String r1) {
            java.lang.Class<a3.d> r0 = p005a3.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            a3.d r1 = (p005a3.d) r1
            return r1
    }

    public static p005a3.d[] values() {
            a3.d[] r0 = p005a3.d.$VALUES
            java.lang.Object r0 = r0.clone()
            a3.d[] r0 = (p005a3.d[]) r0
            return r0
    }
}
