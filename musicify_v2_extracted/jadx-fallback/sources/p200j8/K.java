package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum K extends java.lang.Enum<p200j8.K> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p200j8.K[] $VALUES = null;
    public static final p200j8.K ADMINISTRATIVE_AREA = null;
    public static final p200j8.K LOCALITY = null;

    static {
            j8.K r0 = new j8.K
            java.lang.String r1 = "LOCALITY"
            r2 = 0
            r0.<init>(r1, r2)
            p200j8.K.LOCALITY = r0
            j8.K r1 = new j8.K
            java.lang.String r2 = "ADMINISTRATIVE_AREA"
            r3 = 1
            r1.<init>(r2, r3)
            p200j8.K.ADMINISTRATIVE_AREA = r1
            j8.K[] r0 = new p200j8.K[]{r0, r1}
            p200j8.K.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p200j8.K.$ENTRIES = r0
            return
    }

    public K() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p169hi.a<p200j8.K> a() {
            hi.a r0 = p200j8.K.$ENTRIES
            return r0
    }

    public static p200j8.K valueOf(java.lang.String r1) {
            java.lang.Class<j8.K> r0 = p200j8.K.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            j8.K r1 = (p200j8.K) r1
            return r1
    }

    public static p200j8.K[] values() {
            j8.K[] r0 = p200j8.K.$VALUES
            java.lang.Object r0 = r0.clone()
            j8.K[] r0 = (p200j8.K[]) r0
            return r0
    }
}
