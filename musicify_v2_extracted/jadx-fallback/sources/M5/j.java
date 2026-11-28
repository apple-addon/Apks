package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum j extends java.lang.Enum<M5.j> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ M5.j[] $VALUES = null;
    public static final M5.j APPEND = null;
    public static final M5.j APPEND_OR_REPLACE = null;
    public static final M5.j KEEP = null;
    public static final M5.j REPLACE = null;

    static {
            M5.j r0 = new M5.j
            java.lang.String r1 = "REPLACE"
            r2 = 0
            r0.<init>(r1, r2)
            M5.j.REPLACE = r0
            M5.j r1 = new M5.j
            java.lang.String r2 = "KEEP"
            r3 = 1
            r1.<init>(r2, r3)
            M5.j.KEEP = r1
            M5.j r2 = new M5.j
            java.lang.String r3 = "APPEND"
            r4 = 2
            r2.<init>(r3, r4)
            M5.j.APPEND = r2
            M5.j r3 = new M5.j
            java.lang.String r4 = "APPEND_OR_REPLACE"
            r5 = 3
            r3.<init>(r4, r5)
            M5.j.APPEND_OR_REPLACE = r3
            M5.j[] r0 = new M5.j[]{r0, r1, r2, r3}
            M5.j.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            M5.j.$ENTRIES = r0
            return
    }

    public j() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static M5.j valueOf(java.lang.String r1) {
            java.lang.Class<M5.j> r0 = M5.j.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            M5.j r1 = (M5.j) r1
            return r1
    }

    public static M5.j[] values() {
            M5.j[] r0 = M5.j.$VALUES
            java.lang.Object r0 = r0.clone()
            M5.j[] r0 = (M5.j[]) r0
            return r0
    }
}
