package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum p extends java.lang.Enum<Zg.p> implements Kg.f {
    private static final /* synthetic */ Zg.p[] $VALUES = null;
    public static final Zg.p LOG_ENVIRONMENT_AUTOPUSH = null;
    public static final Zg.p LOG_ENVIRONMENT_PROD = null;
    public static final Zg.p LOG_ENVIRONMENT_STAGING = null;
    public static final Zg.p LOG_ENVIRONMENT_UNKNOWN = null;
    private final int number;

    static {
            Zg.p r0 = new Zg.p
            java.lang.String r1 = "LOG_ENVIRONMENT_UNKNOWN"
            r2 = 0
            r0.<init>(r1, r2, r2)
            Zg.p.LOG_ENVIRONMENT_UNKNOWN = r0
            Zg.p r1 = new Zg.p
            java.lang.String r2 = "LOG_ENVIRONMENT_AUTOPUSH"
            r3 = 1
            r1.<init>(r2, r3, r3)
            Zg.p.LOG_ENVIRONMENT_AUTOPUSH = r1
            Zg.p r2 = new Zg.p
            java.lang.String r3 = "LOG_ENVIRONMENT_STAGING"
            r4 = 2
            r2.<init>(r3, r4, r4)
            Zg.p.LOG_ENVIRONMENT_STAGING = r2
            Zg.p r3 = new Zg.p
            java.lang.String r4 = "LOG_ENVIRONMENT_PROD"
            r5 = 3
            r3.<init>(r4, r5, r5)
            Zg.p.LOG_ENVIRONMENT_PROD = r3
            Zg.p[] r0 = new Zg.p[]{r0, r1, r2, r3}
            Zg.p.$VALUES = r0
            return
    }

    public p(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.number = r3
            return
    }

    public static Zg.p valueOf(java.lang.String r1) {
            java.lang.Class<Zg.p> r0 = Zg.p.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Zg.p r1 = (Zg.p) r1
            return r1
    }

    public static Zg.p[] values() {
            Zg.p[] r0 = Zg.p.$VALUES
            java.lang.Object r0 = r0.clone()
            Zg.p[] r0 = (Zg.p[]) r0
            return r0
    }

    @Override // Kg.f
    public final int getNumber() {
            r0 = this;
            int r0 = r0.number
            return r0
    }
}
