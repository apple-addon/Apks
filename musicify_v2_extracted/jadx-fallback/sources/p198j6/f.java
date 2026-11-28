package p198j6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum f extends java.lang.Enum<p198j6.f> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p198j6.f[] $VALUES = null;
    public static final p198j6.f FILL = null;
    public static final p198j6.f FIT = null;

    static {
            j6.f r0 = new j6.f
            java.lang.String r1 = "FILL"
            r2 = 0
            r0.<init>(r1, r2)
            p198j6.f.FILL = r0
            j6.f r1 = new j6.f
            java.lang.String r2 = "FIT"
            r3 = 1
            r1.<init>(r2, r3)
            p198j6.f.FIT = r1
            j6.f[] r0 = new p198j6.f[]{r0, r1}
            p198j6.f.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p198j6.f.$ENTRIES = r0
            return
    }

    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p198j6.f valueOf(java.lang.String r1) {
            java.lang.Class<j6.f> r0 = p198j6.f.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            j6.f r1 = (p198j6.f) r1
            return r1
    }

    public static p198j6.f[] values() {
            j6.f[] r0 = p198j6.f.$VALUES
            java.lang.Object r0 = r0.clone()
            j6.f[] r0 = (p198j6.f[]) r0
            return r0
    }
}
