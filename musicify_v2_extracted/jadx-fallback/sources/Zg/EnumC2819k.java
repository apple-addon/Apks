package Zg;

/* JADX INFO: renamed from: Zg.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC2819k extends java.lang.Enum<Zg.EnumC2819k> implements Kg.f {
    private static final /* synthetic */ Zg.EnumC2819k[] $VALUES = null;
    public static final Zg.EnumC2819k EVENT_TYPE_UNKNOWN = null;
    public static final Zg.EnumC2819k SESSION_START = null;
    private final int number;

    static {
            Zg.k r0 = new Zg.k
            java.lang.String r1 = "EVENT_TYPE_UNKNOWN"
            r2 = 0
            r0.<init>(r1, r2, r2)
            Zg.EnumC2819k.EVENT_TYPE_UNKNOWN = r0
            Zg.k r1 = new Zg.k
            java.lang.String r2 = "SESSION_START"
            r3 = 1
            r1.<init>(r2, r3, r3)
            Zg.EnumC2819k.SESSION_START = r1
            Zg.k[] r0 = new Zg.EnumC2819k[]{r0, r1}
            Zg.EnumC2819k.$VALUES = r0
            return
    }

    public EnumC2819k(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.number = r3
            return
    }

    public static Zg.EnumC2819k valueOf(java.lang.String r1) {
            java.lang.Class<Zg.k> r0 = Zg.EnumC2819k.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Zg.k r1 = (Zg.EnumC2819k) r1
            return r1
    }

    public static Zg.EnumC2819k[] values() {
            Zg.k[] r0 = Zg.EnumC2819k.$VALUES
            java.lang.Object r0 = r0.clone()
            Zg.k[] r0 = (Zg.EnumC2819k[]) r0
            return r0
    }

    @Override // Kg.f
    public final int getNumber() {
            r0 = this;
            int r0 = r0.number
            return r0
    }
}
