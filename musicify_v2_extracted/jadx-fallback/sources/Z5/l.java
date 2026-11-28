package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum l extends java.lang.Enum<Z5.l> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Z5.l[] $VALUES = null;
    public static final Z5.l IGNORE = null;
    public static final Z5.l RESPECT_ALL = null;
    public static final Z5.l RESPECT_PERFORMANCE = null;

    static {
            Z5.l r0 = new Z5.l
            java.lang.String r1 = "IGNORE"
            r2 = 0
            r0.<init>(r1, r2)
            Z5.l.IGNORE = r0
            Z5.l r1 = new Z5.l
            java.lang.String r2 = "RESPECT_PERFORMANCE"
            r3 = 1
            r1.<init>(r2, r3)
            Z5.l.RESPECT_PERFORMANCE = r1
            Z5.l r2 = new Z5.l
            java.lang.String r3 = "RESPECT_ALL"
            r4 = 2
            r2.<init>(r3, r4)
            Z5.l.RESPECT_ALL = r2
            Z5.l[] r0 = new Z5.l[]{r0, r1, r2}
            Z5.l.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Z5.l.$ENTRIES = r0
            return
    }

    public l() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Z5.l valueOf(java.lang.String r1) {
            java.lang.Class<Z5.l> r0 = Z5.l.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Z5.l r1 = (Z5.l) r1
            return r1
    }

    public static Z5.l[] values() {
            Z5.l[] r0 = Z5.l.$VALUES
            java.lang.Object r0 = r0.clone()
            Z5.l[] r0 = (Z5.l[]) r0
            return r0
    }
}
