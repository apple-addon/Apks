package p087dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum k extends java.lang.Enum<p087dj.k> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p087dj.k[] $VALUES = null;
    public static final p087dj.k AFTER_DOT = null;
    public static final p087dj.k BEGINNING = null;
    public static final p087dj.k MIDDLE = null;

    static {
            dj.k r0 = new dj.k
            java.lang.String r1 = "BEGINNING"
            r2 = 0
            r0.<init>(r1, r2)
            p087dj.k.BEGINNING = r0
            dj.k r1 = new dj.k
            java.lang.String r2 = "MIDDLE"
            r3 = 1
            r1.<init>(r2, r3)
            p087dj.k.MIDDLE = r1
            dj.k r2 = new dj.k
            java.lang.String r3 = "AFTER_DOT"
            r4 = 2
            r2.<init>(r3, r4)
            p087dj.k.AFTER_DOT = r2
            dj.k[] r0 = new p087dj.k[]{r0, r1, r2}
            p087dj.k.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p087dj.k.$ENTRIES = r0
            return
    }

    public k() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p087dj.k valueOf(java.lang.String r1) {
            java.lang.Class<dj.k> r0 = p087dj.k.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            dj.k r1 = (p087dj.k) r1
            return r1
    }

    public static p087dj.k[] values() {
            dj.k[] r0 = p087dj.k.$VALUES
            java.lang.Object r0 = r0.clone()
            dj.k[] r0 = (p087dj.k[]) r0
            return r0
    }
}
