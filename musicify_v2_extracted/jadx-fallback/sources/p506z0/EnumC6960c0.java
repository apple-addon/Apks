package p506z0;

/* JADX INFO: renamed from: z0.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC6960c0 extends java.lang.Enum<p506z0.EnumC6960c0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p506z0.EnumC6960c0[] $VALUES = null;
    public static final p506z0.EnumC6960c0 DEFERRED = null;
    public static final p506z0.EnumC6960c0 IGNORED = null;
    public static final p506z0.EnumC6960c0 IMMINENT = null;
    public static final p506z0.EnumC6960c0 SCHEDULED = null;

    static {
            z0.c0 r0 = new z0.c0
            java.lang.String r1 = "IGNORED"
            r2 = 0
            r0.<init>(r1, r2)
            p506z0.EnumC6960c0.IGNORED = r0
            z0.c0 r1 = new z0.c0
            java.lang.String r2 = "SCHEDULED"
            r3 = 1
            r1.<init>(r2, r3)
            p506z0.EnumC6960c0.SCHEDULED = r1
            z0.c0 r2 = new z0.c0
            java.lang.String r3 = "DEFERRED"
            r4 = 2
            r2.<init>(r3, r4)
            p506z0.EnumC6960c0.DEFERRED = r2
            z0.c0 r3 = new z0.c0
            java.lang.String r4 = "IMMINENT"
            r5 = 3
            r3.<init>(r4, r5)
            p506z0.EnumC6960c0.IMMINENT = r3
            z0.c0[] r0 = new p506z0.EnumC6960c0[]{r0, r1, r2, r3}
            p506z0.EnumC6960c0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p506z0.EnumC6960c0.$ENTRIES = r0
            return
    }

    public EnumC6960c0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p506z0.EnumC6960c0 valueOf(java.lang.String r1) {
            java.lang.Class<z0.c0> r0 = p506z0.EnumC6960c0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            z0.c0 r1 = (p506z0.EnumC6960c0) r1
            return r1
    }

    public static p506z0.EnumC6960c0[] values() {
            z0.c0[] r0 = p506z0.EnumC6960c0.$VALUES
            java.lang.Object r0 = r0.clone()
            z0.c0[] r0 = (p506z0.EnumC6960c0[]) r0
            return r0
    }
}
