package M5;

/* JADX INFO: renamed from: M5.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC1649i extends java.lang.Enum<M5.EnumC1649i> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ M5.EnumC1649i[] $VALUES = null;
    public static final M5.EnumC1649i CANCEL_AND_REENQUEUE = null;
    public static final M5.EnumC1649i KEEP = null;

    @p020ai.InterfaceC2824d
    public static final M5.EnumC1649i REPLACE = null;
    public static final M5.EnumC1649i UPDATE = null;

    static {
            M5.i r0 = new M5.i
            java.lang.String r1 = "REPLACE"
            r2 = 0
            r0.<init>(r1, r2)
            M5.EnumC1649i.REPLACE = r0
            M5.i r1 = new M5.i
            java.lang.String r2 = "KEEP"
            r3 = 1
            r1.<init>(r2, r3)
            M5.EnumC1649i.KEEP = r1
            M5.i r2 = new M5.i
            java.lang.String r3 = "UPDATE"
            r4 = 2
            r2.<init>(r3, r4)
            M5.EnumC1649i.UPDATE = r2
            M5.i r3 = new M5.i
            java.lang.String r4 = "CANCEL_AND_REENQUEUE"
            r5 = 3
            r3.<init>(r4, r5)
            M5.EnumC1649i.CANCEL_AND_REENQUEUE = r3
            M5.i[] r0 = new M5.EnumC1649i[]{r0, r1, r2, r3}
            M5.EnumC1649i.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            M5.EnumC1649i.$ENTRIES = r0
            return
    }

    public EnumC1649i() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static M5.EnumC1649i valueOf(java.lang.String r1) {
            java.lang.Class<M5.i> r0 = M5.EnumC1649i.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            M5.i r1 = (M5.EnumC1649i) r1
            return r1
    }

    public static M5.EnumC1649i[] values() {
            M5.i[] r0 = M5.EnumC1649i.$VALUES
            java.lang.Object r0 = r0.clone()
            M5.i[] r0 = (M5.EnumC1649i[]) r0
            return r0
    }
}
