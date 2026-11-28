package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum F extends java.lang.Enum<p443vg.F> {
    private static final /* synthetic */ p443vg.F[] $VALUES = null;
    public static final p443vg.F APP_STORE = null;
    public static final p443vg.F DEVELOPER = null;
    public static final p443vg.F TEST_DISTRIBUTION = null;
    public static final p443vg.F USER_SIDELOAD = null;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f77764id;

    static {
            vg.F r0 = new vg.F
            java.lang.String r1 = "DEVELOPER"
            r2 = 0
            r3 = 1
            r0.<init>(r1, r2, r3)
            p443vg.F.DEVELOPER = r0
            vg.F r1 = new vg.F
            java.lang.String r2 = "USER_SIDELOAD"
            r4 = 2
            r1.<init>(r2, r3, r4)
            p443vg.F.USER_SIDELOAD = r1
            vg.F r2 = new vg.F
            java.lang.String r3 = "TEST_DISTRIBUTION"
            r5 = 3
            r2.<init>(r3, r4, r5)
            p443vg.F.TEST_DISTRIBUTION = r2
            vg.F r3 = new vg.F
            java.lang.String r4 = "APP_STORE"
            r6 = 4
            r3.<init>(r4, r5, r6)
            p443vg.F.APP_STORE = r3
            vg.F[] r0 = new p443vg.F[]{r0, r1, r2, r3}
            p443vg.F.$VALUES = r0
            return
    }

    public F(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f77764id = r3
            return
    }

    public static p443vg.F valueOf(java.lang.String r1) {
            java.lang.Class<vg.F> r0 = p443vg.F.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            vg.F r1 = (p443vg.F) r1
            return r1
    }

    public static p443vg.F[] values() {
            vg.F[] r0 = p443vg.F.$VALUES
            java.lang.Object r0 = r0.clone()
            vg.F[] r0 = (p443vg.F[]) r0
            return r0
    }

    public final int getId() {
            r0 = this;
            int r0 = r0.f77764id
            return r0
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            int r0 = r0.f77764id
            java.lang.String r0 = java.lang.Integer.toString(r0)
            return r0
    }
}
