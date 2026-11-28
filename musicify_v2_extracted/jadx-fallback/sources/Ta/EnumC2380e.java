package Ta;

/* JADX INFO: renamed from: Ta.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC2380e extends java.lang.Enum<Ta.EnumC2380e> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ta.EnumC2380e[] $VALUES = null;
    public static final Ta.EnumC2380e GENERATION = null;
    public static final Ta.EnumC2380e IDLE = null;
    public static final Ta.EnumC2380e PRE_INPUT_INPUT = null;
    public static final Ta.EnumC2380e TRACK = null;

    static {
            Ta.e r0 = new Ta.e
            java.lang.String r1 = "GENERATION"
            r2 = 0
            r0.<init>(r1, r2)
            Ta.EnumC2380e.GENERATION = r0
            Ta.e r1 = new Ta.e
            java.lang.String r2 = "PRE_INPUT_INPUT"
            r3 = 1
            r1.<init>(r2, r3)
            Ta.EnumC2380e.PRE_INPUT_INPUT = r1
            Ta.e r2 = new Ta.e
            java.lang.String r3 = "IDLE"
            r4 = 2
            r2.<init>(r3, r4)
            Ta.EnumC2380e.IDLE = r2
            Ta.e r3 = new Ta.e
            java.lang.String r4 = "TRACK"
            r5 = 3
            r3.<init>(r4, r5)
            Ta.EnumC2380e.TRACK = r3
            Ta.e[] r0 = new Ta.EnumC2380e[]{r0, r1, r2, r3}
            Ta.EnumC2380e.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ta.EnumC2380e.$ENTRIES = r0
            return
    }

    public EnumC2380e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ta.EnumC2380e valueOf(java.lang.String r1) {
            java.lang.Class<Ta.e> r0 = Ta.EnumC2380e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ta.e r1 = (Ta.EnumC2380e) r1
            return r1
    }

    public static Ta.EnumC2380e[] values() {
            Ta.e[] r0 = Ta.EnumC2380e.$VALUES
            java.lang.Object r0 = r0.clone()
            Ta.e[] r0 = (Ta.EnumC2380e[]) r0
            return r0
    }
}
