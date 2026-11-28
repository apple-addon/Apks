package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class O1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.I1 f17498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.util.List f17499b;

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            Re.I1 r0 = r7.f17498a
            r0.g()
            Re.x0 r1 = r0.d()
            android.util.SparseArray r1 = r1.r()
            java.util.List r7 = r7.f17499b
            java.util.Iterator r7 = r7.iterator()
        L13:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L41
            java.lang.Object r2 = r7.next()
            Re.O3 r2 = (Re.O3) r2
            int r3 = r2.f17506c
            boolean r3 = r1.contains(r3)
            if (r3 == 0) goto L39
            int r3 = r2.f17506c
            java.lang.Object r3 = r1.get(r3)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            long r5 = r2.f17505b
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L13
        L39:
            java.util.PriorityQueue r3 = r0.C()
            r3.add(r2)
            goto L13
        L41:
            r0.H()
            return
    }
}
