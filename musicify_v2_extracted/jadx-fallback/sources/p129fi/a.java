package p129fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum a extends java.lang.Enum<p129fi.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p129fi.a[] $VALUES = null;
    public static final p129fi.a COROUTINE_SUSPENDED = null;
    public static final p129fi.a RESUMED = null;
    public static final p129fi.a UNDECIDED = null;

    static {
            fi.a r0 = new fi.a
            java.lang.String r1 = "COROUTINE_SUSPENDED"
            r2 = 0
            r0.<init>(r1, r2)
            p129fi.a.COROUTINE_SUSPENDED = r0
            fi.a r1 = new fi.a
            java.lang.String r2 = "UNDECIDED"
            r3 = 1
            r1.<init>(r2, r3)
            p129fi.a.UNDECIDED = r1
            fi.a r2 = new fi.a
            java.lang.String r3 = "RESUMED"
            r4 = 2
            r2.<init>(r3, r4)
            p129fi.a.RESUMED = r2
            fi.a[] r0 = new p129fi.a[]{r0, r1, r2}
            p129fi.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p129fi.a.$ENTRIES = r0
            return
    }

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p129fi.a valueOf(java.lang.String r1) {
            java.lang.Class<fi.a> r0 = p129fi.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            fi.a r1 = (p129fi.a) r1
            return r1
    }

    public static p129fi.a[] values() {
            fi.a[] r0 = p129fi.a.$VALUES
            java.lang.Object r0 = r0.clone()
            fi.a[] r0 = (p129fi.a[]) r0
            return r0
    }
}
