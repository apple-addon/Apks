package I;

/* JADX INFO: renamed from: I.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC1232c0 extends java.lang.Enum<I.EnumC1232c0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ I.EnumC1232c0[] $VALUES = null;
    public static final I.EnumC1232c0 Default = null;
    public static final I.EnumC1232c0 PreventUserInput = null;
    public static final I.EnumC1232c0 UserInput = null;

    static {
            I.c0 r0 = new I.c0
            java.lang.String r1 = "Default"
            r2 = 0
            r0.<init>(r1, r2)
            I.EnumC1232c0.Default = r0
            I.c0 r1 = new I.c0
            java.lang.String r2 = "UserInput"
            r3 = 1
            r1.<init>(r2, r3)
            I.EnumC1232c0.UserInput = r1
            I.c0 r2 = new I.c0
            java.lang.String r3 = "PreventUserInput"
            r4 = 2
            r2.<init>(r3, r4)
            I.EnumC1232c0.PreventUserInput = r2
            I.c0[] r0 = new I.EnumC1232c0[]{r0, r1, r2}
            I.EnumC1232c0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            I.EnumC1232c0.$ENTRIES = r0
            return
    }

    public EnumC1232c0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static I.EnumC1232c0 valueOf(java.lang.String r1) {
            java.lang.Class<I.c0> r0 = I.EnumC1232c0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            I.c0 r1 = (I.EnumC1232c0) r1
            return r1
    }

    public static I.EnumC1232c0[] values() {
            I.c0[] r0 = I.EnumC1232c0.$VALUES
            java.lang.Object r0 = r0.clone()
            I.c0[] r0 = (I.EnumC1232c0[]) r0
            return r0
    }
}
