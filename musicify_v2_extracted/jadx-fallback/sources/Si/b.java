package Si;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum b extends java.lang.Enum<Si.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Si.b[] $VALUES = null;
    public static final Si.b FLEXIBLE_LOWER_BOUND = null;
    public static final Si.b FLEXIBLE_UPPER_BOUND = null;
    public static final Si.b INFLEXIBLE = null;

    static {
            Si.b r0 = new Si.b
            java.lang.String r1 = "INFLEXIBLE"
            r2 = 0
            r0.<init>(r1, r2)
            Si.b.INFLEXIBLE = r0
            Si.b r1 = new Si.b
            java.lang.String r2 = "FLEXIBLE_UPPER_BOUND"
            r3 = 1
            r1.<init>(r2, r3)
            Si.b.FLEXIBLE_UPPER_BOUND = r1
            Si.b r2 = new Si.b
            java.lang.String r3 = "FLEXIBLE_LOWER_BOUND"
            r4 = 2
            r2.<init>(r3, r4)
            Si.b.FLEXIBLE_LOWER_BOUND = r2
            Si.b[] r0 = new Si.b[]{r0, r1, r2}
            Si.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Si.b.$ENTRIES = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Si.b valueOf(java.lang.String r1) {
            java.lang.Class<Si.b> r0 = Si.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Si.b r1 = (Si.b) r1
            return r1
    }

    public static Si.b[] values() {
            Si.b[] r0 = Si.b.$VALUES
            java.lang.Object r0 = r0.clone()
            Si.b[] r0 = (Si.b[]) r0
            return r0
    }
}
