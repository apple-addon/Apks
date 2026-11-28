package Ta;

/* JADX INFO: renamed from: Ta.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC2382g extends java.lang.Enum<Ta.EnumC2382g> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ta.EnumC2382g[] $VALUES = null;
    public static final Ta.EnumC2382g CANCEL = null;
    public static final Ta.EnumC2382g ENTRY = null;
    public static final Ta.EnumC2382g EXIT = null;
    public static final Ta.EnumC2382g INPUT = null;
    public static final Ta.EnumC2382g NONE = null;
    public static final Ta.EnumC2382g PRE_INPUT = null;
    public static final Ta.EnumC2382g REFINEMENT = null;
    public static final Ta.EnumC2382g WAIT = null;

    static {
            Ta.g r0 = new Ta.g
            java.lang.String r1 = "NONE"
            r2 = 0
            r0.<init>(r1, r2)
            Ta.EnumC2382g.NONE = r0
            Ta.g r1 = new Ta.g
            java.lang.String r2 = "PRE_INPUT"
            r3 = 1
            r1.<init>(r2, r3)
            Ta.EnumC2382g.PRE_INPUT = r1
            Ta.g r2 = new Ta.g
            java.lang.String r3 = "INPUT"
            r4 = 2
            r2.<init>(r3, r4)
            Ta.EnumC2382g.INPUT = r2
            Ta.g r3 = new Ta.g
            java.lang.String r4 = "ENTRY"
            r5 = 3
            r3.<init>(r4, r5)
            Ta.EnumC2382g.ENTRY = r3
            Ta.g r4 = new Ta.g
            java.lang.String r5 = "WAIT"
            r6 = 4
            r4.<init>(r5, r6)
            Ta.EnumC2382g.WAIT = r4
            Ta.g r5 = new Ta.g
            java.lang.String r6 = "EXIT"
            r7 = 5
            r5.<init>(r6, r7)
            Ta.EnumC2382g.EXIT = r5
            Ta.g r6 = new Ta.g
            java.lang.String r7 = "CANCEL"
            r8 = 6
            r6.<init>(r7, r8)
            Ta.EnumC2382g.CANCEL = r6
            Ta.g r7 = new Ta.g
            java.lang.String r8 = "REFINEMENT"
            r9 = 7
            r7.<init>(r8, r9)
            Ta.EnumC2382g.REFINEMENT = r7
            Ta.g[] r0 = new Ta.EnumC2382g[]{r0, r1, r2, r3, r4, r5, r6, r7}
            Ta.EnumC2382g.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ta.EnumC2382g.$ENTRIES = r0
            return
    }

    public EnumC2382g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ta.EnumC2382g valueOf(java.lang.String r1) {
            java.lang.Class<Ta.g> r0 = Ta.EnumC2382g.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ta.g r1 = (Ta.EnumC2382g) r1
            return r1
    }

    public static Ta.EnumC2382g[] values() {
            Ta.g[] r0 = Ta.EnumC2382g.$VALUES
            java.lang.Object r0 = r0.clone()
            Ta.g[] r0 = (Ta.EnumC2382g[]) r0
            return r0
    }
}
