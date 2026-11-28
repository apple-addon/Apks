package I;

/* JADX INFO: renamed from: I.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC1242h0 extends java.lang.Enum<I.EnumC1242h0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ I.EnumC1242h0[] $VALUES = null;
    public static final I.EnumC1242h0 Restart = null;
    public static final I.EnumC1242h0 Reverse = null;

    static {
            I.h0 r0 = new I.h0
            java.lang.String r1 = "Restart"
            r2 = 0
            r0.<init>(r1, r2)
            I.EnumC1242h0.Restart = r0
            I.h0 r1 = new I.h0
            java.lang.String r2 = "Reverse"
            r3 = 1
            r1.<init>(r2, r3)
            I.EnumC1242h0.Reverse = r1
            I.h0[] r0 = new I.EnumC1242h0[]{r0, r1}
            I.EnumC1242h0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            I.EnumC1242h0.$ENTRIES = r0
            return
    }

    public EnumC1242h0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static I.EnumC1242h0 valueOf(java.lang.String r1) {
            java.lang.Class<I.h0> r0 = I.EnumC1242h0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            I.h0 r1 = (I.EnumC1242h0) r1
            return r1
    }

    public static I.EnumC1242h0[] values() {
            I.h0[] r0 = I.EnumC1242h0.$VALUES
            java.lang.Object r0 = r0.clone()
            I.h0[] r0 = (I.EnumC1242h0[]) r0
            return r0
    }
}
