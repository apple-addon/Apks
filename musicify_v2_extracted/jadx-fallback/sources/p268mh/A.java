package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum A extends java.lang.Enum<p268mh.A> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p268mh.A[] $VALUES = null;
    public static final p268mh.A Effect = null;
    public static final p268mh.A Source = null;

    static {
            mh.A r0 = new mh.A
            java.lang.String r1 = "Effect"
            r2 = 0
            r0.<init>(r1, r2)
            p268mh.A.Effect = r0
            mh.A r1 = new mh.A
            java.lang.String r2 = "Source"
            r3 = 1
            r1.<init>(r2, r3)
            p268mh.A.Source = r1
            mh.A[] r0 = new p268mh.A[]{r0, r1}
            p268mh.A.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p268mh.A.$ENTRIES = r0
            return
    }

    public A() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p268mh.A valueOf(java.lang.String r1) {
            java.lang.Class<mh.A> r0 = p268mh.A.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            mh.A r1 = (p268mh.A) r1
            return r1
    }

    public static p268mh.A[] values() {
            mh.A[] r0 = p268mh.A.$VALUES
            java.lang.Object r0 = r0.clone()
            mh.A[] r0 = (p268mh.A[]) r0
            return r0
    }
}
