package p233l0;

/* JADX INFO: renamed from: l0.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC5304s0 extends java.lang.Enum<p233l0.EnumC5304s0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p233l0.EnumC5304s0[] $VALUES = null;
    public static final p233l0.EnumC5304s0 Deletion = null;
    public static final p233l0.EnumC5304s0 Insertion = null;
    public static final p233l0.EnumC5304s0 Replacement = null;
    public static final p233l0.EnumC5304s0 Untransformed = null;

    static {
            l0.s0 r0 = new l0.s0
            java.lang.String r1 = "Untransformed"
            r2 = 0
            r0.<init>(r1, r2)
            p233l0.EnumC5304s0.Untransformed = r0
            l0.s0 r1 = new l0.s0
            java.lang.String r2 = "Insertion"
            r3 = 1
            r1.<init>(r2, r3)
            p233l0.EnumC5304s0.Insertion = r1
            l0.s0 r2 = new l0.s0
            java.lang.String r3 = "Replacement"
            r4 = 2
            r2.<init>(r3, r4)
            p233l0.EnumC5304s0.Replacement = r2
            l0.s0 r3 = new l0.s0
            java.lang.String r4 = "Deletion"
            r5 = 3
            r3.<init>(r4, r5)
            p233l0.EnumC5304s0.Deletion = r3
            l0.s0[] r0 = new p233l0.EnumC5304s0[]{r0, r1, r2, r3}
            p233l0.EnumC5304s0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p233l0.EnumC5304s0.$ENTRIES = r0
            return
    }

    public EnumC5304s0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p233l0.EnumC5304s0 valueOf(java.lang.String r1) {
            java.lang.Class<l0.s0> r0 = p233l0.EnumC5304s0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            l0.s0 r1 = (p233l0.EnumC5304s0) r1
            return r1
    }

    public static p233l0.EnumC5304s0[] values() {
            l0.s0[] r0 = p233l0.EnumC5304s0.$VALUES
            java.lang.Object r0 = r0.clone()
            l0.s0[] r0 = (p233l0.EnumC5304s0[]) r0
            return r0
    }
}
