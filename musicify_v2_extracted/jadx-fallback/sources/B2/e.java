package B2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.widget.RemoteViews[] f812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f814d;

    public e(android.os.Parcel r6) {
            r5 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.l.g(r6, r0)
            r5.<init>()
            int r0 = r6.readInt()
            long[] r1 = new long[r0]
            r5.f811a = r1
            r6.readLongArray(r1)
            android.os.Parcelable$Creator r1 = android.widget.RemoteViews.CREATOR
            java.lang.String r2 = "CREATOR"
            kotlin.jvm.internal.l.f(r1, r2)
            android.widget.RemoteViews[] r2 = new android.widget.RemoteViews[r0]
            r6.readTypedArray(r2, r1)
            r1 = 0
            r3 = r1
        L21:
            if (r3 >= r0) goto L43
            r4 = r2[r3]
            if (r4 == 0) goto L2a
            int r3 = r3 + 1
            goto L21
        L2a:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "null element found in "
            r6.<init>(r0)
            r6.append(r2)
            r0 = 46
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L43:
            r5.f812b = r2
            int r0 = r6.readInt()
            r2 = 1
            if (r0 != r2) goto L4d
            r1 = r2
        L4d:
            r5.f813c = r1
            int r6 = r6.readInt()
            r5.f814d = r6
            return
    }

    public e(long[] r4, android.widget.RemoteViews[] r5) {
            r3 = this;
            r3.<init>()
            r3.f811a = r4
            r3.f812b = r5
            r0 = 0
            r3.f813c = r0
            r1 = 1
            r3.f814d = r1
            int r3 = r4.length
            int r4 = r5.length
            if (r3 != r4) goto L49
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r5.length
            r3.<init>(r4)
            int r4 = r5.length
        L18:
            if (r0 >= r4) goto L2a
            r2 = r5[r0]
            int r2 = r2.getLayoutId()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.add(r2)
            int r0 = r0 + 1
            goto L18
        L2a:
            java.util.List r3 = p042bi.v.U(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            if (r3 > r1) goto L37
            return
        L37:
            java.lang.String r4 = "View type count is set to 1, but the collection contains "
            java.lang.String r5 = " different layout ids"
            java.lang.String r3 = J3.C1358q.d(r3, r4, r5)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L49:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "RemoteCollectionItems has different number of ids and views"
            r3.<init>(r4)
            throw r3
    }
}
