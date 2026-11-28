package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum b0 extends java.lang.Enum<Vi.b0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Vi.b0[] $VALUES = null;
    public static final Vi.b0 FLEXIBLE_LOWER = null;
    public static final Vi.b0 FLEXIBLE_UPPER = null;
    public static final Vi.b0 INFLEXIBLE = null;

    static {
            Vi.b0 r0 = new Vi.b0
            java.lang.String r1 = "FLEXIBLE_LOWER"
            r2 = 0
            r0.<init>(r1, r2)
            Vi.b0.FLEXIBLE_LOWER = r0
            Vi.b0 r1 = new Vi.b0
            java.lang.String r2 = "FLEXIBLE_UPPER"
            r3 = 1
            r1.<init>(r2, r3)
            Vi.b0.FLEXIBLE_UPPER = r1
            Vi.b0 r2 = new Vi.b0
            java.lang.String r3 = "INFLEXIBLE"
            r4 = 2
            r2.<init>(r3, r4)
            Vi.b0.INFLEXIBLE = r2
            Vi.b0[] r0 = new Vi.b0[]{r0, r1, r2}
            Vi.b0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Vi.b0.$ENTRIES = r0
            return
    }

    public b0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Vi.b0 valueOf(java.lang.String r1) {
            java.lang.Class<Vi.b0> r0 = Vi.b0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Vi.b0 r1 = (Vi.b0) r1
            return r1
    }

    public static Vi.b0[] values() {
            Vi.b0[] r0 = Vi.b0.$VALUES
            java.lang.Object r0 = r0.clone()
            Vi.b0[] r0 = (Vi.b0[]) r0
            return r0
    }
}
