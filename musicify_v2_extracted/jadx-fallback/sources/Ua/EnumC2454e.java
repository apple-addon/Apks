package Ua;

/* JADX INFO: renamed from: Ua.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC2454e extends java.lang.Enum<Ua.EnumC2454e> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ua.EnumC2454e[] $VALUES = null;
    public static final Ua.EnumC2454e FULL = null;
    public static final Ua.EnumC2454e REDUCED = null;
    public static final Ua.EnumC2454e STATIC = null;

    static {
            Ua.e r0 = new Ua.e
            java.lang.String r1 = "FULL"
            r2 = 0
            r0.<init>(r1, r2)
            Ua.EnumC2454e.FULL = r0
            Ua.e r1 = new Ua.e
            java.lang.String r2 = "REDUCED"
            r3 = 1
            r1.<init>(r2, r3)
            Ua.EnumC2454e.REDUCED = r1
            Ua.e r2 = new Ua.e
            java.lang.String r3 = "STATIC"
            r4 = 2
            r2.<init>(r3, r4)
            Ua.EnumC2454e.STATIC = r2
            Ua.e[] r0 = new Ua.EnumC2454e[]{r0, r1, r2}
            Ua.EnumC2454e.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ua.EnumC2454e.$ENTRIES = r0
            return
    }

    public EnumC2454e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ua.EnumC2454e valueOf(java.lang.String r1) {
            java.lang.Class<Ua.e> r0 = Ua.EnumC2454e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ua.e r1 = (Ua.EnumC2454e) r1
            return r1
    }

    public static Ua.EnumC2454e[] values() {
            Ua.e[] r0 = Ua.EnumC2454e.$VALUES
            java.lang.Object r0 = r0.clone()
            Ua.e[] r0 = (Ua.EnumC2454e[]) r0
            return r0
    }
}
