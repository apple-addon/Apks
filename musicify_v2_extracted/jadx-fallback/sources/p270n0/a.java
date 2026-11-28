package p270n0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum a extends java.lang.Enum<p270n0.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p270n0.a[] $VALUES = null;
    public static final p270n0.a End = null;
    public static final p270n0.a Inner = null;
    public static final p270n0.a NotByUser = null;
    public static final p270n0.a Start = null;

    static {
            n0.a r0 = new n0.a
            java.lang.String r1 = "Start"
            r2 = 0
            r0.<init>(r1, r2)
            p270n0.a.Start = r0
            n0.a r1 = new n0.a
            java.lang.String r2 = "End"
            r3 = 1
            r1.<init>(r2, r3)
            p270n0.a.End = r1
            n0.a r2 = new n0.a
            java.lang.String r3 = "Inner"
            r4 = 2
            r2.<init>(r3, r4)
            p270n0.a.Inner = r2
            n0.a r3 = new n0.a
            java.lang.String r4 = "NotByUser"
            r5 = 3
            r3.<init>(r4, r5)
            p270n0.a.NotByUser = r3
            n0.a[] r0 = new p270n0.a[]{r0, r1, r2, r3}
            p270n0.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p270n0.a.$ENTRIES = r0
            return
    }

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p270n0.a valueOf(java.lang.String r1) {
            java.lang.Class<n0.a> r0 = p270n0.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            n0.a r1 = (p270n0.a) r1
            return r1
    }

    public static p270n0.a[] values() {
            n0.a[] r0 = p270n0.a.$VALUES
            java.lang.Object r0 = r0.clone()
            n0.a[] r0 = (p270n0.a[]) r0
            return r0
    }
}
