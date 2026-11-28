package Vi;

/* JADX INFO: renamed from: Vi.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC2612i extends java.lang.Enum<Vi.EnumC2612i> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Vi.EnumC2612i[] $VALUES = null;
    public static final Vi.EnumC2612i MUTABLE = null;
    public static final Vi.EnumC2612i READ_ONLY = null;

    static {
            Vi.i r0 = new Vi.i
            java.lang.String r1 = "READ_ONLY"
            r2 = 0
            r0.<init>(r1, r2)
            Vi.EnumC2612i.READ_ONLY = r0
            Vi.i r1 = new Vi.i
            java.lang.String r2 = "MUTABLE"
            r3 = 1
            r1.<init>(r2, r3)
            Vi.EnumC2612i.MUTABLE = r1
            Vi.i[] r0 = new Vi.EnumC2612i[]{r0, r1}
            Vi.EnumC2612i.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Vi.EnumC2612i.$ENTRIES = r0
            return
    }

    public EnumC2612i() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Vi.EnumC2612i valueOf(java.lang.String r1) {
            java.lang.Class<Vi.i> r0 = Vi.EnumC2612i.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Vi.i r1 = (Vi.EnumC2612i) r1
            return r1
    }

    public static Vi.EnumC2612i[] values() {
            Vi.i[] r0 = Vi.EnumC2612i.$VALUES
            java.lang.Object r0 = r0.clone()
            Vi.i[] r0 = (Vi.EnumC2612i[]) r0
            return r0
    }
}
