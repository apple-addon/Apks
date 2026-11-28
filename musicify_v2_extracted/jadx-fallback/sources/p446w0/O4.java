package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum O4 extends java.lang.Enum<p446w0.O4> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p446w0.O4[] $VALUES = null;
    public static final p446w0.O4 Indefinite = null;
    public static final p446w0.O4 Long = null;
    public static final p446w0.O4 Short = null;

    static {
            w0.O4 r0 = new w0.O4
            java.lang.String r1 = "Short"
            r2 = 0
            r0.<init>(r1, r2)
            p446w0.O4.Short = r0
            w0.O4 r1 = new w0.O4
            java.lang.String r2 = "Long"
            r3 = 1
            r1.<init>(r2, r3)
            p446w0.O4.Long = r1
            w0.O4 r2 = new w0.O4
            java.lang.String r3 = "Indefinite"
            r4 = 2
            r2.<init>(r3, r4)
            p446w0.O4.Indefinite = r2
            w0.O4[] r0 = new p446w0.O4[]{r0, r1, r2}
            p446w0.O4.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p446w0.O4.$ENTRIES = r0
            return
    }

    public O4() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p446w0.O4 valueOf(java.lang.String r1) {
            java.lang.Class<w0.O4> r0 = p446w0.O4.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            w0.O4 r1 = (p446w0.O4) r1
            return r1
    }

    public static p446w0.O4[] values() {
            w0.O4[] r0 = p446w0.O4.$VALUES
            java.lang.Object r0 = r0.clone()
            w0.O4[] r0 = (p446w0.O4[]) r0
            return r0
    }
}
