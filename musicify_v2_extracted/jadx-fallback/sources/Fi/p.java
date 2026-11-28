package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum p extends java.lang.Enum<Fi.p> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Fi.p[] $VALUES = null;
    public static final Fi.p BINARY = null;
    public static final Fi.p RUNTIME = null;
    public static final Fi.p SOURCE = null;

    static {
            Fi.p r0 = new Fi.p
            java.lang.String r1 = "RUNTIME"
            r2 = 0
            r0.<init>(r1, r2)
            Fi.p.RUNTIME = r0
            Fi.p r1 = new Fi.p
            java.lang.String r2 = "BINARY"
            r3 = 1
            r1.<init>(r2, r3)
            Fi.p.BINARY = r1
            Fi.p r2 = new Fi.p
            java.lang.String r3 = "SOURCE"
            r4 = 2
            r2.<init>(r3, r4)
            Fi.p.SOURCE = r2
            Fi.p[] r0 = new Fi.p[]{r0, r1, r2}
            Fi.p.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Fi.p.$ENTRIES = r0
            return
    }

    public p() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Fi.p valueOf(java.lang.String r1) {
            java.lang.Class<Fi.p> r0 = Fi.p.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Fi.p r1 = (Fi.p) r1
            return r1
    }

    public static Fi.p[] values() {
            Fi.p[] r0 = Fi.p.$VALUES
            java.lang.Object r0 = r0.clone()
            Fi.p[] r0 = (Fi.p[]) r0
            return r0
    }
}
