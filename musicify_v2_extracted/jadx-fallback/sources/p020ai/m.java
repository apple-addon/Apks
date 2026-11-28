package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum m extends java.lang.Enum<p020ai.m> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p020ai.m[] $VALUES = null;
    public static final p020ai.m NONE = null;
    public static final p020ai.m PUBLICATION = null;
    public static final p020ai.m SYNCHRONIZED = null;

    static {
            ai.m r0 = new ai.m
            java.lang.String r1 = "SYNCHRONIZED"
            r2 = 0
            r0.<init>(r1, r2)
            p020ai.m.SYNCHRONIZED = r0
            ai.m r1 = new ai.m
            java.lang.String r2 = "PUBLICATION"
            r3 = 1
            r1.<init>(r2, r3)
            p020ai.m.PUBLICATION = r1
            ai.m r2 = new ai.m
            java.lang.String r3 = "NONE"
            r4 = 2
            r2.<init>(r3, r4)
            p020ai.m.NONE = r2
            ai.m[] r0 = new p020ai.m[]{r0, r1, r2}
            p020ai.m.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p020ai.m.$ENTRIES = r0
            return
    }

    public m() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p020ai.m valueOf(java.lang.String r1) {
            java.lang.Class<ai.m> r0 = p020ai.m.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ai.m r1 = (p020ai.m) r1
            return r1
    }

    public static p020ai.m[] values() {
            ai.m[] r0 = p020ai.m.$VALUES
            java.lang.Object r0 = r0.clone()
            ai.m[] r0 = (p020ai.m[]) r0
            return r0
    }
}
