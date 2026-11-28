package Zg;

/* JADX INFO: renamed from: Zg.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC2817i extends java.lang.Enum<Zg.EnumC2817i> implements Kg.f {
    private static final /* synthetic */ Zg.EnumC2817i[] $VALUES = null;
    public static final Zg.EnumC2817i COLLECTION_DISABLED = null;
    public static final Zg.EnumC2817i COLLECTION_DISABLED_REMOTE = null;
    public static final Zg.EnumC2817i COLLECTION_ENABLED = null;
    public static final Zg.EnumC2817i COLLECTION_SAMPLED = null;
    public static final Zg.EnumC2817i COLLECTION_SDK_NOT_INSTALLED = null;
    public static final Zg.EnumC2817i COLLECTION_UNKNOWN = null;
    private final int number;

    static {
            Zg.i r0 = new Zg.i
            java.lang.String r1 = "COLLECTION_UNKNOWN"
            r2 = 0
            r0.<init>(r1, r2, r2)
            Zg.EnumC2817i.COLLECTION_UNKNOWN = r0
            Zg.i r1 = new Zg.i
            java.lang.String r2 = "COLLECTION_SDK_NOT_INSTALLED"
            r3 = 1
            r1.<init>(r2, r3, r3)
            Zg.EnumC2817i.COLLECTION_SDK_NOT_INSTALLED = r1
            Zg.i r2 = new Zg.i
            java.lang.String r3 = "COLLECTION_ENABLED"
            r4 = 2
            r2.<init>(r3, r4, r4)
            Zg.EnumC2817i.COLLECTION_ENABLED = r2
            Zg.i r3 = new Zg.i
            java.lang.String r4 = "COLLECTION_DISABLED"
            r5 = 3
            r3.<init>(r4, r5, r5)
            Zg.EnumC2817i.COLLECTION_DISABLED = r3
            Zg.i r4 = new Zg.i
            java.lang.String r5 = "COLLECTION_DISABLED_REMOTE"
            r6 = 4
            r4.<init>(r5, r6, r6)
            Zg.EnumC2817i.COLLECTION_DISABLED_REMOTE = r4
            Zg.i r5 = new Zg.i
            java.lang.String r6 = "COLLECTION_SAMPLED"
            r7 = 5
            r5.<init>(r6, r7, r7)
            Zg.EnumC2817i.COLLECTION_SAMPLED = r5
            Zg.i[] r0 = new Zg.EnumC2817i[]{r0, r1, r2, r3, r4, r5}
            Zg.EnumC2817i.$VALUES = r0
            return
    }

    public EnumC2817i(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.number = r3
            return
    }

    public static Zg.EnumC2817i valueOf(java.lang.String r1) {
            java.lang.Class<Zg.i> r0 = Zg.EnumC2817i.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Zg.i r1 = (Zg.EnumC2817i) r1
            return r1
    }

    public static Zg.EnumC2817i[] values() {
            Zg.i[] r0 = Zg.EnumC2817i.$VALUES
            java.lang.Object r0 = r0.clone()
            Zg.i[] r0 = (Zg.EnumC2817i[]) r0
            return r0
    }

    @Override // Kg.f
    public final int getNumber() {
            r0 = this;
            int r0 = r0.number
            return r0
    }
}
