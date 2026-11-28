package mk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mk.d f65629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public mk.a f65632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f65633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f65634f;

    public c(mk.d r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "taskRunner"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f65629a = r2
            r1.f65630b = r3
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f65633e = r2
            return
    }

    public static /* synthetic */ void d(mk.c r2, mk.a r3) {
            r0 = 0
            r2.c(r3, r0)
            return
    }

    public final void a() {
            r2 = this;
            byte[] r0 = kk.b.f62957a
            mk.d r0 = r2.f65629a
            monitor-enter(r0)
            boolean r1 = r2.b()     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L13
            mk.d r1 = r2.f65629a     // Catch: java.lang.Throwable -> L11
            r1.d(r2)     // Catch: java.lang.Throwable -> L11
            goto L13
        L11:
            r2 = move-exception
            goto L17
        L13:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)
            return
        L17:
            monitor-exit(r0)
            throw r2
    }

    public final boolean b() {
            r6 = this;
            mk.a r0 = r6.f65632d
            r1 = 1
            if (r0 == 0) goto Lb
            boolean r0 = r0.f65625b
            if (r0 == 0) goto Lb
            r6.f65634f = r1
        Lb:
            java.util.ArrayList r0 = r6.f65633e
            int r2 = r0.size()
            int r2 = r2 - r1
            r3 = 0
        L13:
            r4 = -1
            if (r4 >= r2) goto L3c
            java.lang.Object r4 = r0.get(r2)
            mk.a r4 = (mk.a) r4
            boolean r4 = r4.f65625b
            if (r4 == 0) goto L39
            java.lang.Object r3 = r0.get(r2)
            mk.a r3 = (mk.a) r3
            java.util.logging.Logger r4 = mk.d.f65636i
            java.util.logging.Level r5 = java.util.logging.Level.FINE
            boolean r4 = r4.isLoggable(r5)
            if (r4 == 0) goto L35
            java.lang.String r4 = "canceled"
            G.b.c(r3, r6, r4)
        L35:
            r0.remove(r2)
            r3 = r1
        L39:
            int r2 = r2 + (-1)
            goto L13
        L3c:
            return r3
    }

    public final void c(mk.a r3, long r4) {
            r2 = this;
            java.lang.String r0 = "task"
            kotlin.jvm.internal.l.g(r3, r0)
            mk.d r0 = r2.f65629a
            monitor-enter(r0)
            boolean r1 = r2.f65631c     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L39
            boolean r4 = r3.f65625b     // Catch: java.lang.Throwable -> L20
            if (r4 == 0) goto L24
            java.util.logging.Logger r4 = mk.d.f65636i     // Catch: java.lang.Throwable -> L20
            java.util.logging.Level r5 = java.util.logging.Level.FINE     // Catch: java.lang.Throwable -> L20
            boolean r4 = r4.isLoggable(r5)     // Catch: java.lang.Throwable -> L20
            if (r4 == 0) goto L22
            java.lang.String r4 = "schedule canceled (queue is shutdown)"
            G.b.c(r3, r2, r4)     // Catch: java.lang.Throwable -> L20
            goto L22
        L20:
            r2 = move-exception
            goto L49
        L22:
            monitor-exit(r0)
            return
        L24:
            java.util.logging.Logger r4 = mk.d.f65636i     // Catch: java.lang.Throwable -> L20
            java.util.logging.Level r5 = java.util.logging.Level.FINE     // Catch: java.lang.Throwable -> L20
            boolean r4 = r4.isLoggable(r5)     // Catch: java.lang.Throwable -> L20
            if (r4 == 0) goto L33
            java.lang.String r4 = "schedule failed (queue is shutdown)"
            G.b.c(r3, r2, r4)     // Catch: java.lang.Throwable -> L20
        L33:
            java.util.concurrent.RejectedExecutionException r2 = new java.util.concurrent.RejectedExecutionException     // Catch: java.lang.Throwable -> L20
            r2.<init>()     // Catch: java.lang.Throwable -> L20
            throw r2     // Catch: java.lang.Throwable -> L20
        L39:
            r1 = 0
            boolean r3 = r2.e(r3, r4, r1)     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L45
            mk.d r3 = r2.f65629a     // Catch: java.lang.Throwable -> L20
            r3.d(r2)     // Catch: java.lang.Throwable -> L20
        L45:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L20
            monitor-exit(r0)
            return
        L49:
            monitor-exit(r0)
            throw r2
    }

    public final boolean e(mk.a r11, long r12, boolean r14) {
            r10 = this;
            java.lang.String r0 = "task"
            kotlin.jvm.internal.l.g(r11, r0)
            mk.c r0 = r11.f65626c
            if (r0 != r10) goto La
            goto Le
        La:
            if (r0 != 0) goto L8e
            r11.f65626c = r10
        Le:
            mk.d r0 = r10.f65629a
            mk.d$a r0 = r0.f65637a
            long r0 = java.lang.System.nanoTime()
            long r2 = r0 + r12
            java.util.ArrayList r4 = r10.f65633e
            int r5 = r4.indexOf(r11)
            r6 = 0
            r7 = -1
            if (r5 == r7) goto L3b
            long r8 = r11.f65627d
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 > 0) goto L38
            java.util.logging.Logger r12 = mk.d.f65636i
            java.util.logging.Level r13 = java.util.logging.Level.FINE
            boolean r12 = r12.isLoggable(r13)
            if (r12 == 0) goto L8d
            java.lang.String r12 = "already scheduled"
            G.b.c(r11, r10, r12)
            return r6
        L38:
            r4.remove(r5)
        L3b:
            r11.f65627d = r2
            java.util.logging.Logger r5 = mk.d.f65636i
            java.util.logging.Level r8 = java.util.logging.Level.FINE
            boolean r5 = r5.isLoggable(r8)
            if (r5 == 0) goto L63
            if (r14 == 0) goto L55
            long r2 = r2 - r0
            java.lang.String r14 = G.b.k(r2)
            java.lang.String r2 = "run again after "
            java.lang.String r14 = r2.concat(r14)
            goto L60
        L55:
            long r2 = r2 - r0
            java.lang.String r14 = G.b.k(r2)
            java.lang.String r2 = "scheduled after "
            java.lang.String r14 = r2.concat(r14)
        L60:
            G.b.c(r11, r10, r14)
        L63:
            java.util.Iterator r10 = r4.iterator()
            r14 = r6
        L68:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L7f
            java.lang.Object r2 = r10.next()
            mk.a r2 = (mk.a) r2
            long r2 = r2.f65627d
            long r2 = r2 - r0
            int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r2 <= 0) goto L7c
            goto L80
        L7c:
            int r14 = r14 + 1
            goto L68
        L7f:
            r14 = r7
        L80:
            if (r14 != r7) goto L86
            int r14 = r4.size()
        L86:
            r4.add(r14, r11)
            if (r14 != 0) goto L8d
            r10 = 1
            return r10
        L8d:
            return r6
        L8e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "task is in multiple queues"
            r10.<init>(r11)
            throw r10
    }

    public final void f() {
            r2 = this;
            byte[] r0 = kk.b.f62957a
            mk.d r0 = r2.f65629a
            monitor-enter(r0)
            r1 = 1
            r2.f65631c = r1     // Catch: java.lang.Throwable -> L14
            boolean r1 = r2.b()     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            mk.d r1 = r2.f65629a     // Catch: java.lang.Throwable -> L14
            r1.d(r2)     // Catch: java.lang.Throwable -> L14
            goto L16
        L14:
            r2 = move-exception
            goto L1a
        L16:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)
            return
        L1a:
            monitor-exit(r0)
            throw r2
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f65630b
            return r0
    }
}
