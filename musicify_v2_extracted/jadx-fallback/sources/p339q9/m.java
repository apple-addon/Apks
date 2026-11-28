package p339q9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum m extends java.lang.Enum<p339q9.m> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p339q9.m[] $VALUES = null;
    public static final p339q9.m AnyoneWithLink = null;
    public static final p339q9.m InviteOnly = null;
    public static final p339q9.m Undefined = null;
    private final int type;

    static {
            q9.m r0 = new q9.m
            java.lang.String r1 = "Undefined"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p339q9.m.Undefined = r0
            q9.m r1 = new q9.m
            java.lang.String r2 = "AnyoneWithLink"
            r3 = 1
            r1.<init>(r2, r3, r3)
            p339q9.m.AnyoneWithLink = r1
            q9.m r2 = new q9.m
            java.lang.String r3 = "InviteOnly"
            r4 = 2
            r2.<init>(r3, r4, r4)
            p339q9.m.InviteOnly = r2
            q9.m[] r0 = new p339q9.m[]{r0, r1, r2}
            p339q9.m.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p339q9.m.$ENTRIES = r0
            return
    }

    public m(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.type = r3
            return
    }

    public static p339q9.m valueOf(java.lang.String r1) {
            java.lang.Class<q9.m> r0 = p339q9.m.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            q9.m r1 = (p339q9.m) r1
            return r1
    }

    public static p339q9.m[] values() {
            q9.m[] r0 = p339q9.m.$VALUES
            java.lang.Object r0 = r0.clone()
            q9.m[] r0 = (p339q9.m[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.type
            return r0
    }
}
