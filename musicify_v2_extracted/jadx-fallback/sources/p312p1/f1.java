package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum f1 extends java.lang.Enum<p312p1.f1> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p312p1.f1[] $VALUES = null;
    public static final p312p1.f1 Hidden = null;
    public static final p312p1.f1 Shown = null;

    static {
            p1.f1 r0 = new p1.f1
            java.lang.String r1 = "Shown"
            r2 = 0
            r0.<init>(r1, r2)
            p312p1.f1.Shown = r0
            p1.f1 r1 = new p1.f1
            java.lang.String r2 = "Hidden"
            r3 = 1
            r1.<init>(r2, r3)
            p312p1.f1.Hidden = r1
            p1.f1[] r0 = new p312p1.f1[]{r0, r1}
            p312p1.f1.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p312p1.f1.$ENTRIES = r0
            return
    }

    public f1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p312p1.f1 valueOf(java.lang.String r1) {
            java.lang.Class<p1.f1> r0 = p312p1.f1.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            p1.f1 r1 = (p312p1.f1) r1
            return r1
    }

    public static p312p1.f1[] values() {
            p1.f1[] r0 = p312p1.f1.$VALUES
            java.lang.Object r0 = r0.clone()
            p1.f1[] r0 = (p312p1.f1[]) r0
            return r0
    }
}
