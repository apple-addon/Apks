package Vi;

/* JADX INFO: renamed from: Vi.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC2614k extends java.lang.Enum<Vi.EnumC2614k> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Vi.EnumC2614k[] $VALUES = null;
    public static final Vi.EnumC2614k FORCE_FLEXIBILITY = null;
    public static final Vi.EnumC2614k NOT_NULL = null;
    public static final Vi.EnumC2614k NULLABLE = null;

    static {
            Vi.k r0 = new Vi.k
            java.lang.String r1 = "FORCE_FLEXIBILITY"
            r2 = 0
            r0.<init>(r1, r2)
            Vi.EnumC2614k.FORCE_FLEXIBILITY = r0
            Vi.k r1 = new Vi.k
            java.lang.String r2 = "NULLABLE"
            r3 = 1
            r1.<init>(r2, r3)
            Vi.EnumC2614k.NULLABLE = r1
            Vi.k r2 = new Vi.k
            java.lang.String r3 = "NOT_NULL"
            r4 = 2
            r2.<init>(r3, r4)
            Vi.EnumC2614k.NOT_NULL = r2
            Vi.k[] r0 = new Vi.EnumC2614k[]{r0, r1, r2}
            Vi.EnumC2614k.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Vi.EnumC2614k.$ENTRIES = r0
            return
    }

    public EnumC2614k() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Vi.EnumC2614k valueOf(java.lang.String r1) {
            java.lang.Class<Vi.k> r0 = Vi.EnumC2614k.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Vi.k r1 = (Vi.EnumC2614k) r1
            return r1
    }

    public static Vi.EnumC2614k[] values() {
            Vi.k[] r0 = Vi.EnumC2614k.$VALUES
            java.lang.Object r0 = r0.clone()
            Vi.k[] r0 = (Vi.EnumC2614k[]) r0
            return r0
    }
}
