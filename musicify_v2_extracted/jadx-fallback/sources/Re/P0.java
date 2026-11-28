package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P0<V> extends java.util.concurrent.FutureTask<V> implements java.lang.Comparable<Re.P0<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f17553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.O0 f17554d;

    public P0(Re.O0 r3, java.lang.Runnable r4, boolean r5, java.lang.String r6) {
            r2 = this;
            r2.f17554d = r3
            r0 = 0
            r2.<init>(r4, r0)
            java.util.concurrent.atomic.AtomicLong r4 = Re.O0.l
            long r0 = r4.getAndIncrement()
            r2.f17551a = r0
            r2.f17553c = r6
            r2.f17552b = r5
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L26
            Re.m0 r2 = r3.j()
            java.lang.String r3 = "Tasks index overflow"
            Re.o0 r2 = r2.f17991f
            r2.b(r3)
        L26:
            return
    }

    public P0(Re.O0 r3, java.util.concurrent.Callable r4, boolean r5) {
            r2 = this;
            r2.f17554d = r3
            r2.<init>(r4)
            java.util.concurrent.atomic.AtomicLong r4 = Re.O0.l
            long r0 = r4.getAndIncrement()
            r2.f17551a = r0
            java.lang.String r4 = "Task exception on worker thread"
            r2.f17553c = r4
            r2.f17552b = r5
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L27
            Re.m0 r2 = r3.j()
            java.lang.String r3 = "Tasks index overflow"
            Re.o0 r2 = r2.f17991f
            r2.b(r3)
        L27:
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(java.lang.Object r5) {
            r4 = this;
            Re.P0 r5 = (Re.P0) r5
            boolean r0 = r5.f17552b
            boolean r1 = r4.f17552b
            if (r1 == r0) goto Lb
            if (r1 == 0) goto L17
            goto L13
        Lb:
            long r0 = r5.f17551a
            long r2 = r4.f17551a
            int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r5 >= 0) goto L15
        L13:
            r4 = -1
            return r4
        L15:
            if (r5 <= 0) goto L19
        L17:
            r4 = 1
            return r4
        L19:
            Re.O0 r4 = r4.f17554d
            Re.m0 r4 = r4.j()
            java.lang.Long r5 = java.lang.Long.valueOf(r2)
            Re.o0 r4 = r4.f17992g
            java.lang.String r0 = "Two tasks share the same index. index"
            r4.a(r5, r0)
            r4 = 0
            return r4
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(java.lang.Throwable r3) {
            r2 = this;
            Re.O0 r0 = r2.f17554d
            Re.m0 r0 = r0.j()
            java.lang.String r1 = r2.f17553c
            Re.o0 r0 = r0.f17991f
            r0.a(r3, r1)
            super.setException(r3)
            return
    }
}
