package nk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f66226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mk.c f66227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nk.j f66228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentLinkedQueue<nk.g> f66229e;

    public k(mk.d r3, int r4, java.util.concurrent.TimeUnit r5) {
            r2 = this;
            java.lang.String r0 = "taskRunner"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "timeUnit"
            kotlin.jvm.internal.l.g(r5, r0)
            r2.<init>()
            r2.f66225a = r4
            r0 = 5
            long r4 = r5.toNanos(r0)
            r2.f66226b = r4
            mk.c r3 = r3.e()
            r2.f66227c = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = kk.b.f62963g
            java.lang.String r5 = " ConnectionPool"
            java.lang.String r3 = J3.B.a(r3, r4, r5)
            nk.j r4 = new nk.j
            r4.<init>(r2, r3)
            r2.f66228d = r4
            java.util.concurrent.ConcurrentLinkedQueue r3 = new java.util.concurrent.ConcurrentLinkedQueue
            r3.<init>()
            r2.f66229e = r3
            return
    }

    public final boolean a(jk.C5162a r5, nk.e r6, java.util.ArrayList r7, boolean r8) {
            r4 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.concurrent.ConcurrentLinkedQueue<nk.g> r4 = r4.f66229e
            java.util.Iterator r4 = r4.iterator()
        Lb:
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r4.next()
            nk.g r0 = (nk.g) r0
            java.lang.String r2 = "connection"
            kotlin.jvm.internal.l.f(r0, r2)
            monitor-enter(r0)
            r2 = 1
            if (r8 == 0) goto L28
            qk.f r3 = r0.f66209g     // Catch: java.lang.Throwable -> L33
            if (r3 == 0) goto L26
            r1 = r2
        L26:
            if (r1 == 0) goto L35
        L28:
            boolean r1 = r0.h(r5, r7)     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto L35
            r6.a(r0)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r0)
            return r2
        L33:
            r4 = move-exception
            goto L39
        L35:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L33
            monitor-exit(r0)
            goto Lb
        L39:
            monitor-exit(r0)
            throw r4
        L3b:
            return r1
    }

    public final int b(nk.g r8, long r9) {
            r7 = this;
            r0 = 1
            byte[] r1 = kk.b.f62957a
            java.util.ArrayList r1 = r8.f66217p
            r2 = 0
            r3 = r2
        L7:
            int r4 = r1.size()
            if (r3 >= r4) goto L61
            java.lang.Object r4 = r1.get(r3)
            java.lang.ref.Reference r4 = (java.lang.ref.Reference) r4
            java.lang.Object r5 = r4.get()
            if (r5 == 0) goto L1b
            int r3 = r3 + r0
            goto L7
        L1b:
            nk.e$b r4 = (nk.e.b) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "A connection to "
            r5.<init>(r6)
            jk.G r6 = r8.f66204b
            jk.a r6 = r6.f61320a
            jk.u r6 = r6.f61331i
            r5.append(r6)
            java.lang.String r6 = " was leaked. Did you forget to close a response body?"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            sk.h r6 = sk.h.f75819a
            sk.h r6 = sk.h.f75819a
            java.lang.Throwable r4 = r4.f66202a
            r6.getClass()
            java.lang.String r6 = "message"
            kotlin.jvm.internal.l.g(r5, r6)
            if (r4 != 0) goto L4c
            java.lang.String r6 = " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);"
            java.lang.String r5 = r5.concat(r6)
        L4c:
            r6 = 5
            sk.h.g(r6, r5, r4)
            r1.remove(r3)
            r8.f66212j = r0
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L7
            long r0 = r7.f66226b
            long r9 = r9 - r0
            r8.f66218q = r9
            return r2
        L61:
            int r7 = r1.size()
            return r7
    }
}
