package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum s extends java.lang.Enum<M5.s> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ M5.s[] $VALUES = null;
    public static final M5.s CONNECTED = null;
    public static final M5.s METERED = null;
    public static final M5.s NOT_REQUIRED = null;
    public static final M5.s NOT_ROAMING = null;
    public static final M5.s TEMPORARILY_UNMETERED = null;
    public static final M5.s UNMETERED = null;

    static {
            M5.s r0 = new M5.s
            java.lang.String r1 = "NOT_REQUIRED"
            r2 = 0
            r0.<init>(r1, r2)
            M5.s.NOT_REQUIRED = r0
            M5.s r1 = new M5.s
            java.lang.String r2 = "CONNECTED"
            r3 = 1
            r1.<init>(r2, r3)
            M5.s.CONNECTED = r1
            M5.s r2 = new M5.s
            java.lang.String r3 = "UNMETERED"
            r4 = 2
            r2.<init>(r3, r4)
            M5.s.UNMETERED = r2
            M5.s r3 = new M5.s
            java.lang.String r4 = "NOT_ROAMING"
            r5 = 3
            r3.<init>(r4, r5)
            M5.s.NOT_ROAMING = r3
            M5.s r4 = new M5.s
            java.lang.String r5 = "METERED"
            r6 = 4
            r4.<init>(r5, r6)
            M5.s.METERED = r4
            M5.s r5 = new M5.s
            java.lang.String r6 = "TEMPORARILY_UNMETERED"
            r7 = 5
            r5.<init>(r6, r7)
            M5.s.TEMPORARILY_UNMETERED = r5
            M5.s[] r0 = new M5.s[]{r0, r1, r2, r3, r4, r5}
            M5.s.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            M5.s.$ENTRIES = r0
            return
    }

    public s() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static M5.s valueOf(java.lang.String r1) {
            java.lang.Class<M5.s> r0 = M5.s.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            M5.s r1 = (M5.s) r1
            return r1
    }

    public static M5.s[] values() {
            M5.s[] r0 = M5.s.$VALUES
            java.lang.Object r0 = r0.clone()
            M5.s[] r0 = (M5.s[]) r0
            return r0
    }
}
