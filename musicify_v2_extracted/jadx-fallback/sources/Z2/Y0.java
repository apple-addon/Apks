package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Z2.Y0 f27704e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f27705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.widget.RemoteViews[] f27706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27708d;

    static {
            Z2.Y0 r0 = new Z2.Y0
            r1 = 0
            long[] r2 = new long[r1]
            android.widget.RemoteViews[] r3 = new android.widget.RemoteViews[r1]
            r4 = 1
            r0.<init>(r2, r3, r1, r4)
            Z2.Y0.f27704e = r0
            return
    }

    public Y0(long[] r2, android.widget.RemoteViews[] r3, boolean r4, int r5) {
            r1 = this;
            r1.<init>()
            r1.f27705a = r2
            r1.f27706b = r3
            r1.f27707c = r4
            r1.f27708d = r5
            int r2 = r2.length
            int r4 = r3.length
            if (r2 != r4) goto L6a
            r2 = 1
            if (r5 < r2) goto L62
            java.util.ArrayList r2 = new java.util.ArrayList
            int r4 = r3.length
            r2.<init>(r4)
            int r4 = r3.length
            r5 = 0
        L1a:
            if (r5 >= r4) goto L2c
            r0 = r3[r5]
            int r0 = r0.getLayoutId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.add(r0)
            int r5 = r5 + 1
            goto L1a
        L2c:
            java.util.List r2 = p042bi.v.U(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            int r3 = r1.f27708d
            if (r2 > r3) goto L3b
            return
        L3b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "View type count is set to "
            r3.<init>(r4)
            int r1 = r1.f27708d
            r3.append(r1)
            java.lang.String r1 = ", but the collection contains "
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = " different layout ids"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L62:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "View type count must be >= 1"
            r1.<init>(r2)
            throw r1
        L6a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "RemoteCollectionItems has different number of ids and views"
            r1.<init>(r2)
            throw r1
    }
}
