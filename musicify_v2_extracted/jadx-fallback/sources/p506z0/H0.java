package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum H0 extends java.lang.Enum<p506z0.H0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p506z0.H0[] $VALUES = null;
    public static final p506z0.H0 Applied = null;
    public static final p506z0.H0 ApplyPending = null;
    public static final p506z0.H0 Cancelled = null;
    public static final p506z0.H0 InitialPending = null;
    public static final p506z0.H0 Invalid = null;
    public static final p506z0.H0 RecomposePending = null;
    public static final p506z0.H0 Recomposing = null;

    static {
            z0.H0 r0 = new z0.H0
            java.lang.String r1 = "Invalid"
            r2 = 0
            r0.<init>(r1, r2)
            p506z0.H0.Invalid = r0
            z0.H0 r1 = new z0.H0
            java.lang.String r2 = "Cancelled"
            r3 = 1
            r1.<init>(r2, r3)
            p506z0.H0.Cancelled = r1
            z0.H0 r2 = new z0.H0
            java.lang.String r3 = "InitialPending"
            r4 = 2
            r2.<init>(r3, r4)
            p506z0.H0.InitialPending = r2
            z0.H0 r3 = new z0.H0
            java.lang.String r4 = "RecomposePending"
            r5 = 3
            r3.<init>(r4, r5)
            p506z0.H0.RecomposePending = r3
            z0.H0 r4 = new z0.H0
            java.lang.String r5 = "Recomposing"
            r6 = 4
            r4.<init>(r5, r6)
            p506z0.H0.Recomposing = r4
            z0.H0 r5 = new z0.H0
            java.lang.String r6 = "ApplyPending"
            r7 = 5
            r5.<init>(r6, r7)
            p506z0.H0.ApplyPending = r5
            z0.H0 r6 = new z0.H0
            java.lang.String r7 = "Applied"
            r8 = 6
            r6.<init>(r7, r8)
            p506z0.H0.Applied = r6
            z0.H0[] r0 = new p506z0.H0[]{r0, r1, r2, r3, r4, r5, r6}
            p506z0.H0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p506z0.H0.$ENTRIES = r0
            return
    }

    public H0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p506z0.H0 valueOf(java.lang.String r1) {
            java.lang.Class<z0.H0> r0 = p506z0.H0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            z0.H0 r1 = (p506z0.H0) r1
            return r1
    }

    public static p506z0.H0[] values() {
            z0.H0[] r0 = p506z0.H0.$VALUES
            java.lang.Object r0 = r0.clone()
            z0.H0[] r0 = (p506z0.H0[]) r0
            return r0
    }
}
