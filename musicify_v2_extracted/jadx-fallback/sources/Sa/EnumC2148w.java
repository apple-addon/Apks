package Sa;

/* JADX INFO: renamed from: Sa.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC2148w extends java.lang.Enum<Sa.EnumC2148w> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sa.EnumC2148w[] $VALUES = null;
    public static final Sa.EnumC2148w APNS_ENVIRONMENT = null;
    public static final Sa.EnumC2148w ASSET_FLAVOR = null;
    public static final Sa.EnumC2148w CHROMECAST_APP_ID = null;
    public static final Sa.EnumC2148w IDMS_ENV = null;
    public static final Sa.EnumC2148w PRESTO_APP_ID = null;
    private final int labelsRes;
    private final int titleRes;
    private final int valuesRes;

    static {
            Sa.w r0 = new Sa.w
            r2 = 0
            r3 = 2132018107(0x7f1403bb, float:1.9674511E38)
            java.lang.String r1 = "CHROMECAST_APP_ID"
            r4 = 2130903044(0x7f030004, float:1.7412895E38)
            r5 = 2130903045(0x7f030005, float:1.7412897E38)
            r0.<init>(r1, r2, r3, r4, r5)
            Sa.EnumC2148w.CHROMECAST_APP_ID = r0
            Sa.w r1 = new Sa.w
            r3 = 1
            r4 = 2132018133(0x7f1403d5, float:1.9674564E38)
            java.lang.String r2 = "ASSET_FLAVOR"
            r5 = 2130903042(0x7f030002, float:1.741289E38)
            r6 = 2130903042(0x7f030002, float:1.741289E38)
            r1.<init>(r2, r3, r4, r5, r6)
            Sa.EnumC2148w.ASSET_FLAVOR = r1
            Sa.w r2 = new Sa.w
            r4 = 2
            r5 = 2132018130(0x7f1403d2, float:1.9674558E38)
            java.lang.String r3 = "PRESTO_APP_ID"
            r6 = 2130903069(0x7f03001d, float:1.7412946E38)
            r7 = 2130903070(0x7f03001e, float:1.7412948E38)
            r2.<init>(r3, r4, r5, r6, r7)
            Sa.EnumC2148w.PRESTO_APP_ID = r2
            Sa.w r3 = new Sa.w
            r5 = 3
            r6 = 2132018125(0x7f1403cd, float:1.9674548E38)
            java.lang.String r4 = "IDMS_ENV"
            r7 = 2130903061(0x7f030015, float:1.741293E38)
            r8 = 2130903062(0x7f030016, float:1.7412931E38)
            r3.<init>(r4, r5, r6, r7, r8)
            Sa.EnumC2148w.IDMS_ENV = r3
            Sa.w r4 = new Sa.w
            r6 = 4
            r7 = 2132018098(0x7f1403b2, float:1.9674493E38)
            java.lang.String r5 = "APNS_ENVIRONMENT"
            r8 = 2130903040(0x7f030000, float:1.7412887E38)
            r9 = 2130903041(0x7f030001, float:1.7412889E38)
            r4.<init>(r5, r6, r7, r8, r9)
            Sa.EnumC2148w.APNS_ENVIRONMENT = r4
            Sa.w[] r0 = new Sa.EnumC2148w[]{r0, r1, r2, r3, r4}
            Sa.EnumC2148w.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sa.EnumC2148w.$ENTRIES = r0
            return
    }

    public EnumC2148w(java.lang.String r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.titleRes = r3
            r0.labelsRes = r4
            r0.valuesRes = r5
            return
    }

    public static Sa.EnumC2148w valueOf(java.lang.String r1) {
            java.lang.Class<Sa.w> r0 = Sa.EnumC2148w.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sa.w r1 = (Sa.EnumC2148w) r1
            return r1
    }

    public static Sa.EnumC2148w[] values() {
            Sa.w[] r0 = Sa.EnumC2148w.$VALUES
            java.lang.Object r0 = r0.clone()
            Sa.w[] r0 = (Sa.EnumC2148w[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.labelsRes
            return r0
    }

    public final int e() {
            r0 = this;
            int r0 = r0.titleRes
            return r0
    }

    public final int g() {
            r0 = this;
            int r0 = r0.valuesRes
            return r0
    }
}
