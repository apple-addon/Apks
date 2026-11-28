package p020ai;

/* JADX INFO: renamed from: ai.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC2825e extends java.lang.Enum<p020ai.EnumC2825e> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p020ai.EnumC2825e[] $VALUES = null;
    public static final p020ai.EnumC2825e ERROR = null;
    public static final p020ai.EnumC2825e HIDDEN = null;
    public static final p020ai.EnumC2825e WARNING = null;

    static {
            ai.e r0 = new ai.e
            java.lang.String r1 = "WARNING"
            r2 = 0
            r0.<init>(r1, r2)
            p020ai.EnumC2825e.WARNING = r0
            ai.e r1 = new ai.e
            java.lang.String r2 = "ERROR"
            r3 = 1
            r1.<init>(r2, r3)
            p020ai.EnumC2825e.ERROR = r1
            ai.e r2 = new ai.e
            java.lang.String r3 = "HIDDEN"
            r4 = 2
            r2.<init>(r3, r4)
            p020ai.EnumC2825e.HIDDEN = r2
            ai.e[] r0 = new p020ai.EnumC2825e[]{r0, r1, r2}
            p020ai.EnumC2825e.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p020ai.EnumC2825e.$ENTRIES = r0
            return
    }

    public EnumC2825e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p020ai.EnumC2825e valueOf(java.lang.String r1) {
            java.lang.Class<ai.e> r0 = p020ai.EnumC2825e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ai.e r1 = (p020ai.EnumC2825e) r1
            return r1
    }

    public static p020ai.EnumC2825e[] values() {
            ai.e[] r0 = p020ai.EnumC2825e.$VALUES
            java.lang.Object r0 = r0.clone()
            ai.e[] r0 = (p020ai.EnumC2825e[]) r0
            return r0
    }
}
