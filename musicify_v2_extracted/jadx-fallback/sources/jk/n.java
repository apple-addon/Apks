package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.concurrent.ThreadPoolExecutor f61432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayDeque<nk.e.a> f61433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayDeque<nk.e.a> f61434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayDeque<nk.e> f61435d;

    public n() {
            r1 = this;
            r1.<init>()
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r1.f61433b = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r1.f61434c = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r1.f61435d = r0
            return
    }

    public final synchronized java.util.concurrent.ExecutorService a() {
            r9 = this;
            monitor-enter(r9)
            java.util.concurrent.ThreadPoolExecutor r0 = r9.f61432a     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L3a
            java.util.concurrent.ThreadPoolExecutor r1 = new java.util.concurrent.ThreadPoolExecutor     // Catch: java.lang.Throwable -> L38
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L38
            java.util.concurrent.SynchronousQueue r7 = new java.util.concurrent.SynchronousQueue     // Catch: java.lang.Throwable -> L38
            r7.<init>()     // Catch: java.lang.Throwable -> L38
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L38
            r0.<init>()     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = kk.b.f62963g     // Catch: java.lang.Throwable -> L38
            r0.append(r2)     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = " Dispatcher"
            r0.append(r2)     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = "name"
            kotlin.jvm.internal.l.g(r0, r2)     // Catch: java.lang.Throwable -> L38
            kk.a r8 = new kk.a     // Catch: java.lang.Throwable -> L38
            r2 = 0
            r8.<init>(r0, r2)     // Catch: java.lang.Throwable -> L38
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = 60
            r2 = 0
            r1.<init>(r2, r3, r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L38
            r9.f61432a = r1     // Catch: java.lang.Throwable -> L38
            goto L3a
        L38:
            r0 = move-exception
            goto L41
        L3a:
            java.util.concurrent.ThreadPoolExecutor r0 = r9.f61432a     // Catch: java.lang.Throwable -> L38
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r9)
            return r0
        L41:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L38
            throw r0
    }

    public final void b(java.util.ArrayDeque r1, java.lang.Object r2) {
            r0 = this;
            monitor-enter(r0)
            boolean r1 = r1.remove(r2)     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L10
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)
            r0.d()
            return
        Le:
            r1 = move-exception
            goto L18
        L10:
            java.lang.AssertionError r1 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> Le
            java.lang.String r2 = "Call wasn't in-flight!"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Le
            throw r1     // Catch: java.lang.Throwable -> Le
        L18:
            monitor-exit(r0)
            throw r1
    }

    public final void c(nk.e.a r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r2.f66200b
            r0.decrementAndGet()
            java.util.ArrayDeque<nk.e$a> r0 = r1.f61434c
            r1.b(r0, r2)
            return
    }

    public final void d() {
            r8 = this;
            byte[] r0 = kk.b.f62957a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            monitor-enter(r8)
            java.util.ArrayDeque<nk.e$a> r1 = r8.f61433b     // Catch: java.lang.Throwable -> L43
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = "readyAsyncCalls.iterator()"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Throwable -> L43
        L13:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L45
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L43
            nk.e$a r2 = (nk.e.a) r2     // Catch: java.lang.Throwable -> L43
            java.util.ArrayDeque<nk.e$a> r3 = r8.f61434c     // Catch: java.lang.Throwable -> L43
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L43
            r4 = 64
            if (r3 >= r4) goto L45
            java.util.concurrent.atomic.AtomicInteger r3 = r2.f66200b     // Catch: java.lang.Throwable -> L43
            int r3 = r3.get()     // Catch: java.lang.Throwable -> L43
            r4 = 5
            if (r3 >= r4) goto L13
            r1.remove()     // Catch: java.lang.Throwable -> L43
            java.util.concurrent.atomic.AtomicInteger r3 = r2.f66200b     // Catch: java.lang.Throwable -> L43
            r3.incrementAndGet()     // Catch: java.lang.Throwable -> L43
            r0.add(r2)     // Catch: java.lang.Throwable -> L43
            java.util.ArrayDeque<nk.e$a> r3 = r8.f61434c     // Catch: java.lang.Throwable -> L43
            r3.add(r2)     // Catch: java.lang.Throwable -> L43
            goto L13
        L43:
            r0 = move-exception
            goto La0
        L45:
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L43
            java.util.ArrayDeque<nk.e$a> r1 = r8.f61434c     // Catch: java.lang.Throwable -> L9d
            r1.size()     // Catch: java.lang.Throwable -> L9d
            java.util.ArrayDeque<nk.e> r1 = r8.f61435d     // Catch: java.lang.Throwable -> L9d
            r1.size()     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L43
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L43
            monitor-exit(r8)
            int r1 = r0.size()
            r2 = 0
        L59:
            if (r2 >= r1) goto L9c
            java.lang.Object r3 = r0.get(r2)
            nk.e$a r3 = (nk.e.a) r3
            java.util.concurrent.ExecutorService r4 = r8.a()
            r3.getClass()
            nk.e r5 = r3.f66201c
            jk.y r6 = r5.f66187a
            jk.n r6 = r6.f61503a
            byte[] r6 = kk.b.f62957a
            java.util.concurrent.ThreadPoolExecutor r4 = (java.util.concurrent.ThreadPoolExecutor) r4     // Catch: java.util.concurrent.RejectedExecutionException -> L76 java.lang.Throwable -> L93
            r4.execute(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> L76 java.lang.Throwable -> L93
            goto L90
        L76:
            r4 = move-exception
            java.io.InterruptedIOException r6 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L93
            java.lang.String r7 = "executor rejected"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L93
            r6.initCause(r4)     // Catch: java.lang.Throwable -> L93
            r5.h(r6)     // Catch: java.lang.Throwable -> L93
            jk.f r4 = r3.f66199a     // Catch: java.lang.Throwable -> L93
            r4.onFailure(r5, r6)     // Catch: java.lang.Throwable -> L93
            jk.y r4 = r5.f66187a
            jk.n r4 = r4.f61503a
            r4.c(r3)
        L90:
            int r2 = r2 + 1
            goto L59
        L93:
            r8 = move-exception
            jk.y r0 = r5.f66187a
            jk.n r0 = r0.f61503a
            r0.c(r3)
            throw r8
        L9c:
            return
        L9d:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L9d
            throw r0     // Catch: java.lang.Throwable -> L43
        La0:
            monitor-exit(r8)
            throw r0
    }
}
