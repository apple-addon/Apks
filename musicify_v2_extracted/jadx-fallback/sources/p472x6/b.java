package p472x6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum b extends java.lang.Enum<p472x6.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p472x6.b[] $VALUES = null;
    public static final p472x6.b JOINED = null;
    public static final p472x6.b NOT_JOINED = null;
    public static final p472x6.b PENDING = null;
    public static final p472x6.b UKNOWN = null;
    private final java.lang.String status;

    static {
            x6.b r0 = new x6.b
            java.lang.String r1 = "available"
            java.lang.String r2 = "NOT_JOINED"
            r3 = 0
            r0.<init>(r2, r3, r1)
            p472x6.b.NOT_JOINED = r0
            x6.b r1 = new x6.b
            java.lang.String r2 = "pending"
            java.lang.String r3 = "PENDING"
            r4 = 1
            r1.<init>(r3, r4, r2)
            p472x6.b.PENDING = r1
            x6.b r2 = new x6.b
            java.lang.String r3 = "active"
            java.lang.String r4 = "JOINED"
            r5 = 2
            r2.<init>(r4, r5, r3)
            p472x6.b.JOINED = r2
            x6.b r3 = new x6.b
            java.lang.String r4 = ""
            java.lang.String r5 = "UKNOWN"
            r6 = 3
            r3.<init>(r5, r6, r4)
            p472x6.b.UKNOWN = r3
            x6.b[] r0 = new p472x6.b[]{r0, r1, r2, r3}
            p472x6.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p472x6.b.$ENTRIES = r0
            return
    }

    public b(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.status = r3
            return
    }

    public static p472x6.b valueOf(java.lang.String r1) {
            java.lang.Class<x6.b> r0 = p472x6.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            x6.b r1 = (p472x6.b) r1
            return r1
    }

    public static p472x6.b[] values() {
            x6.b[] r0 = p472x6.b.$VALUES
            java.lang.Object r0 = r0.clone()
            x6.b[] r0 = (p472x6.b[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }
}
