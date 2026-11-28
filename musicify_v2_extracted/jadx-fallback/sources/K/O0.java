package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum O0 extends java.lang.Enum<K.O0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ K.O0[] $VALUES = null;
    public static final K.O0 Default = null;
    public static final K.O0 PreventUserInput = null;
    public static final K.O0 UserInput = null;

    static {
            K.O0 r0 = new K.O0
            java.lang.String r1 = "Default"
            r2 = 0
            r0.<init>(r1, r2)
            K.O0.Default = r0
            K.O0 r1 = new K.O0
            java.lang.String r2 = "UserInput"
            r3 = 1
            r1.<init>(r2, r3)
            K.O0.UserInput = r1
            K.O0 r2 = new K.O0
            java.lang.String r3 = "PreventUserInput"
            r4 = 2
            r2.<init>(r3, r4)
            K.O0.PreventUserInput = r2
            K.O0[] r0 = new K.O0[]{r0, r1, r2}
            K.O0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            K.O0.$ENTRIES = r0
            return
    }

    public O0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static K.O0 valueOf(java.lang.String r1) {
            java.lang.Class<K.O0> r0 = K.O0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            K.O0 r1 = (K.O0) r1
            return r1
    }

    public static K.O0[] values() {
            K.O0[] r0 = K.O0.$VALUES
            java.lang.Object r0 = r0.clone()
            K.O0[] r0 = (K.O0[]) r0
            return r0
    }
}
