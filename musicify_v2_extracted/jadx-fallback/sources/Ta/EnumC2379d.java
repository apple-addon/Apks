package Ta;

/* JADX INFO: renamed from: Ta.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC2379d extends java.lang.Enum<Ta.EnumC2379d> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ta.EnumC2379d[] $VALUES = null;
    public static final Ta.EnumC2379d FINISH_CURRENT = null;
    public static final Ta.EnumC2379d IMMEDIATE = null;

    static {
            Ta.d r0 = new Ta.d
            java.lang.String r1 = "IMMEDIATE"
            r2 = 0
            r0.<init>(r1, r2)
            Ta.EnumC2379d.IMMEDIATE = r0
            Ta.d r1 = new Ta.d
            java.lang.String r2 = "FINISH_CURRENT"
            r3 = 1
            r1.<init>(r2, r3)
            Ta.EnumC2379d.FINISH_CURRENT = r1
            Ta.d[] r0 = new Ta.EnumC2379d[]{r0, r1}
            Ta.EnumC2379d.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ta.EnumC2379d.$ENTRIES = r0
            return
    }

    public EnumC2379d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ta.EnumC2379d valueOf(java.lang.String r1) {
            java.lang.Class<Ta.d> r0 = Ta.EnumC2379d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ta.d r1 = (Ta.EnumC2379d) r1
            return r1
    }

    public static Ta.EnumC2379d[] values() {
            Ta.d[] r0 = Ta.EnumC2379d.$VALUES
            java.lang.Object r0 = r0.clone()
            Ta.d[] r0 = (Ta.EnumC2379d[]) r0
            return r0
    }
}
