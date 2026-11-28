package p397t7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum a extends java.lang.Enum<p397t7.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p397t7.a[] $VALUES = null;
    public static final p397t7.a Standard = null;
    public static final p397t7.a Uber = null;
    private final float end;
    private final float start;

    static {
            t7.a r0 = new t7.a
            java.lang.String r1 = "Uber"
            r2 = 0
            r3 = 1044851458(0x3e472b02, float:0.1945)
            r4 = 1056655907(0x3efb4a23, float:0.4908)
            r0.<init>(r1, r2, r3, r4)
            p397t7.a.Uber = r0
            t7.a r1 = new t7.a
            java.lang.String r2 = "Standard"
            r3 = 1
            r4 = 1040241079(0x3e00d1b7, float:0.1258)
            r5 = 1054850679(0x3edfbe77, float:0.437)
            r1.<init>(r2, r3, r4, r5)
            p397t7.a.Standard = r1
            t7.a[] r0 = new p397t7.a[]{r0, r1}
            p397t7.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p397t7.a.$ENTRIES = r0
            return
    }

    public a(java.lang.String r1, int r2, float r3, float r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.start = r3
            r0.end = r4
            return
    }

    public static p397t7.a valueOf(java.lang.String r1) {
            java.lang.Class<t7.a> r0 = p397t7.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            t7.a r1 = (p397t7.a) r1
            return r1
    }

    public static p397t7.a[] values() {
            t7.a[] r0 = p397t7.a.$VALUES
            java.lang.Object r0 = r0.clone()
            t7.a[] r0 = (p397t7.a[]) r0
            return r0
    }

    public final float a() {
            r0 = this;
            float r0 = r0.end
            return r0
    }

    public final float e() {
            r0 = this;
            float r0 = r0.start
            return r0
    }
}
