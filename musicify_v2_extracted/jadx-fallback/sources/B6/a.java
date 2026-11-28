package B6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum a extends java.lang.Enum<B6.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ B6.a[] $VALUES = null;
    public static final B6.a ActiveCollaborator = null;
    public static final B6.a Host = null;
    public static final B6.a NotACollaborator = null;
    public static final B6.a PendingApproval = null;
    public static final B6.a Undefined = null;
    private final int status;

    static {
            B6.a r0 = new B6.a
            java.lang.String r1 = "Undefined"
            r2 = 0
            r0.<init>(r1, r2, r2)
            B6.a.Undefined = r0
            B6.a r1 = new B6.a
            java.lang.String r2 = "NotACollaborator"
            r3 = 1
            r1.<init>(r2, r3, r3)
            B6.a.NotACollaborator = r1
            B6.a r2 = new B6.a
            java.lang.String r3 = "PendingApproval"
            r4 = 2
            r2.<init>(r3, r4, r4)
            B6.a.PendingApproval = r2
            B6.a r3 = new B6.a
            java.lang.String r4 = "ActiveCollaborator"
            r5 = 3
            r3.<init>(r4, r5, r5)
            B6.a.ActiveCollaborator = r3
            B6.a r4 = new B6.a
            java.lang.String r5 = "Host"
            r6 = 4
            r4.<init>(r5, r6, r6)
            B6.a.Host = r4
            B6.a[] r0 = new B6.a[]{r0, r1, r2, r3, r4}
            B6.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            B6.a.$ENTRIES = r0
            return
    }

    public a(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.status = r3
            return
    }

    public static B6.a valueOf(java.lang.String r1) {
            java.lang.Class<B6.a> r0 = B6.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            B6.a r1 = (B6.a) r1
            return r1
    }

    public static B6.a[] values() {
            B6.a[] r0 = B6.a.$VALUES
            java.lang.Object r0 = r0.clone()
            B6.a[] r0 = (B6.a[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.status
            return r0
    }
}
