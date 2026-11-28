package p486y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum A extends java.lang.Enum<p486y0.A> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p486y0.A[] $VALUES = null;
    public static final p486y0.A DefaultEffects = null;
    public static final p486y0.A DefaultSpatial = null;
    public static final p486y0.A FastEffects = null;
    public static final p486y0.A FastSpatial = null;
    public static final p486y0.A SlowEffects = null;
    public static final p486y0.A SlowSpatial = null;

    static {
            y0.A r0 = new y0.A
            java.lang.String r1 = "DefaultSpatial"
            r2 = 0
            r0.<init>(r1, r2)
            p486y0.A.DefaultSpatial = r0
            y0.A r1 = new y0.A
            java.lang.String r2 = "FastSpatial"
            r3 = 1
            r1.<init>(r2, r3)
            p486y0.A.FastSpatial = r1
            y0.A r2 = new y0.A
            java.lang.String r3 = "SlowSpatial"
            r4 = 2
            r2.<init>(r3, r4)
            p486y0.A.SlowSpatial = r2
            y0.A r3 = new y0.A
            java.lang.String r4 = "DefaultEffects"
            r5 = 3
            r3.<init>(r4, r5)
            p486y0.A.DefaultEffects = r3
            y0.A r4 = new y0.A
            java.lang.String r5 = "FastEffects"
            r6 = 4
            r4.<init>(r5, r6)
            p486y0.A.FastEffects = r4
            y0.A r5 = new y0.A
            java.lang.String r6 = "SlowEffects"
            r7 = 5
            r5.<init>(r6, r7)
            p486y0.A.SlowEffects = r5
            y0.A[] r0 = new p486y0.A[]{r0, r1, r2, r3, r4, r5}
            p486y0.A.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p486y0.A.$ENTRIES = r0
            return
    }

    public A() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p486y0.A valueOf(java.lang.String r1) {
            java.lang.Class<y0.A> r0 = p486y0.A.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            y0.A r1 = (p486y0.A) r1
            return r1
    }

    public static p486y0.A[] values() {
            y0.A[] r0 = p486y0.A.$VALUES
            java.lang.Object r0 = r0.clone()
            y0.A[] r0 = (p486y0.A[]) r0
            return r0
    }
}
