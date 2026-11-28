package nk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nk.k f66224e;

    public j(nk.k r1, java.lang.String r2) {
            r0 = this;
            r0.f66224e = r1
            r1 = 1
            r0.<init>(r2, r1)
            return
    }

    @Override // mk.a
    public final long a() {
            r13 = this;
            r0 = 1
            nk.k r13 = r13.f66224e
            long r1 = java.lang.System.nanoTime()
            java.util.concurrent.ConcurrentLinkedQueue<nk.g> r3 = r13.f66229e
            java.util.Iterator r3 = r3.iterator()
            r4 = 0
            r5 = 0
            r6 = -9223372036854775808
            r7 = r6
            r6 = r5
            r5 = r4
        L14:
            boolean r9 = r3.hasNext()
            if (r9 == 0) goto L40
            java.lang.Object r9 = r3.next()
            nk.g r9 = (nk.g) r9
            java.lang.String r10 = "connection"
            kotlin.jvm.internal.l.f(r9, r10)
            monitor-enter(r9)
            int r10 = r13.b(r9, r1)     // Catch: java.lang.Throwable -> L3d
            if (r10 <= 0) goto L2e
            int r5 = r5 + r0
            goto L3b
        L2e:
            int r4 = r4 + r0
            long r10 = r9.f66218q     // Catch: java.lang.Throwable -> L3d
            long r10 = r1 - r10
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 <= 0) goto L39
            r6 = r9
            r7 = r10
        L39:
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3d
        L3b:
            monitor-exit(r9)
            goto L14
        L3d:
            r13 = move-exception
            monitor-exit(r9)
            throw r13
        L40:
            long r9 = r13.f66226b
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 >= 0) goto L55
            int r3 = r13.f66225a
            if (r4 <= r3) goto L4b
            goto L55
        L4b:
            if (r4 <= 0) goto L4f
            long r9 = r9 - r7
            return r9
        L4f:
            if (r5 <= 0) goto L52
            return r9
        L52:
            r0 = -1
            return r0
        L55:
            kotlin.jvm.internal.l.d(r6)
            monitor-enter(r6)
            java.util.ArrayList r3 = r6.f66217p     // Catch: java.lang.Throwable -> L8c
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L8c
            r4 = 0
            if (r3 != 0) goto L65
            monitor-exit(r6)
            return r4
        L65:
            long r9 = r6.f66218q     // Catch: java.lang.Throwable -> L8c
            long r9 = r9 + r7
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 == 0) goto L6e
            monitor-exit(r6)
            return r4
        L6e:
            r6.f66212j = r0     // Catch: java.lang.Throwable -> L8c
            java.util.concurrent.ConcurrentLinkedQueue<nk.g> r0 = r13.f66229e     // Catch: java.lang.Throwable -> L8c
            r0.remove(r6)     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r6)
            java.net.Socket r0 = r6.f66206d
            kotlin.jvm.internal.l.d(r0)
            kk.b.e(r0)
            java.util.concurrent.ConcurrentLinkedQueue<nk.g> r0 = r13.f66229e
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L8b
            mk.c r13 = r13.f66227c
            r13.a()
        L8b:
            return r4
        L8c:
            r13 = move-exception
            monitor-exit(r6)
            throw r13
    }
}
