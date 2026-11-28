package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum i2 extends java.lang.Enum<p242la.i2> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p242la.i2[] $VALUES = null;
    public static final p242la.i2 Landscape = null;
    public static final p242la.i2 Portrait = null;

    static {
            la.i2 r0 = new la.i2
            java.lang.String r1 = "Portrait"
            r2 = 0
            r0.<init>(r1, r2)
            p242la.i2.Portrait = r0
            la.i2 r1 = new la.i2
            java.lang.String r2 = "Landscape"
            r3 = 1
            r1.<init>(r2, r3)
            p242la.i2.Landscape = r1
            la.i2[] r0 = new p242la.i2[]{r0, r1}
            p242la.i2.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p242la.i2.$ENTRIES = r0
            return
    }

    public i2() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p242la.i2 valueOf(java.lang.String r1) {
            java.lang.Class<la.i2> r0 = p242la.i2.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            la.i2 r1 = (p242la.i2) r1
            return r1
    }

    public static p242la.i2[] values() {
            la.i2[] r0 = p242la.i2.$VALUES
            java.lang.Object r0 = r0.clone()
            la.i2[] r0 = (p242la.i2[]) r0
            return r0
    }
}
