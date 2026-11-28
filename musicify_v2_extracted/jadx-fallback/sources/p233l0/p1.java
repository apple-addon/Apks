package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum p1 extends java.lang.Enum<p233l0.p1> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p233l0.p1[] $VALUES = null;
    public static final p233l0.p1 End = null;
    public static final p233l0.p1 Start = null;

    static {
            l0.p1 r0 = new l0.p1
            java.lang.String r1 = "Start"
            r2 = 0
            r0.<init>(r1, r2)
            p233l0.p1.Start = r0
            l0.p1 r1 = new l0.p1
            java.lang.String r2 = "End"
            r3 = 1
            r1.<init>(r2, r3)
            p233l0.p1.End = r1
            l0.p1[] r0 = new p233l0.p1[]{r0, r1}
            p233l0.p1.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p233l0.p1.$ENTRIES = r0
            return
    }

    public p1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p233l0.p1 valueOf(java.lang.String r1) {
            java.lang.Class<l0.p1> r0 = p233l0.p1.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            l0.p1 r1 = (p233l0.p1) r1
            return r1
    }

    public static p233l0.p1[] values() {
            l0.p1[] r0 = p233l0.p1.$VALUES
            java.lang.Object r0 = r0.clone()
            l0.p1[] r0 = (p233l0.p1[]) r0
            return r0
    }
}
