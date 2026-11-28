package I;

/* JADX INFO: renamed from: I.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC1243i extends java.lang.Enum<I.EnumC1243i> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ I.EnumC1243i[] $VALUES = null;
    public static final I.EnumC1243i BoundReached = null;
    public static final I.EnumC1243i Finished = null;

    static {
            I.i r0 = new I.i
            java.lang.String r1 = "BoundReached"
            r2 = 0
            r0.<init>(r1, r2)
            I.EnumC1243i.BoundReached = r0
            I.i r1 = new I.i
            java.lang.String r2 = "Finished"
            r3 = 1
            r1.<init>(r2, r3)
            I.EnumC1243i.Finished = r1
            I.i[] r0 = new I.EnumC1243i[]{r0, r1}
            I.EnumC1243i.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            I.EnumC1243i.$ENTRIES = r0
            return
    }

    public EnumC1243i() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static I.EnumC1243i valueOf(java.lang.String r1) {
            java.lang.Class<I.i> r0 = I.EnumC1243i.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            I.i r1 = (I.EnumC1243i) r1
            return r1
    }

    public static I.EnumC1243i[] values() {
            I.i[] r0 = I.EnumC1243i.$VALUES
            java.lang.Object r0 = r0.clone()
            I.i[] r0 = (I.EnumC1243i[]) r0
            return r0
    }
}
