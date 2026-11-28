package Tg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f21532d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f21533e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qg.n f21534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f21535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21536c;

    static {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.HOURS
            r1 = 24
            long r0 = r0.toMillis(r1)
            Tg.e.f21532d = r0
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MINUTES
            r1 = 30
            long r0 = r0.toMillis(r1)
            Tg.e.f21533e = r0
            return
    }

    public e() {
            r2 = this;
            r2.<init>()
            Oc.c r0 = Oc.c.f14928b
            if (r0 != 0) goto L11
            java.util.regex.Pattern r0 = Qg.n.f15855c
            Oc.c r0 = new Oc.c
            r1 = 3
            r0.<init>(r1)
            Oc.c.f14928b = r0
        L11:
            Oc.c r0 = Oc.c.f14928b
            Qg.n r1 = Qg.n.f15856d
            if (r1 != 0) goto L1e
            Qg.n r1 = new Qg.n
            r1.<init>(r0)
            Qg.n.f15856d = r1
        L1e:
            Qg.n r0 = Qg.n.f15856d
            r2.f21534a = r0
            return
    }

    public final synchronized boolean a() {
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f21536c     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L1b
            Qg.n r0 = r4.f21534a     // Catch: java.lang.Throwable -> L19
            Oc.c r0 = r0.f15857a     // Catch: java.lang.Throwable -> L19
            r0.getClass()     // Catch: java.lang.Throwable -> L19
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L19
            long r2 = r4.f21535b     // Catch: java.lang.Throwable -> L19
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L17
            goto L1b
        L17:
            r0 = 0
            goto L1c
        L19:
            r0 = move-exception
            goto L1e
        L1b:
            r0 = 1
        L1c:
            monitor-exit(r4)
            return r0
        L1e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r0
    }

    public final synchronized void b(int r7) {
            r6 = this;
            monitor-enter(r6)
            r0 = 200(0xc8, float:2.8E-43)
            if (r7 < r0) goto L9
            r0 = 300(0x12c, float:4.2E-43)
            if (r7 < r0) goto L64
        L9:
            r0 = 401(0x191, float:5.62E-43)
            if (r7 == r0) goto L64
            r0 = 404(0x194, float:5.66E-43)
            if (r7 != r0) goto L12
            goto L64
        L12:
            int r0 = r6.f21536c     // Catch: java.lang.Throwable -> L60
            int r0 = r0 + 1
            r6.f21536c = r0     // Catch: java.lang.Throwable -> L60
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L60
            r0 = 429(0x1ad, float:6.01E-43)
            if (r7 == r0) goto L2c
            r0 = 500(0x1f4, float:7.0E-43)
            if (r7 < r0) goto L26
            r0 = 600(0x258, float:8.41E-43)
            if (r7 >= r0) goto L26
            goto L2c
        L26:
            long r0 = Tg.e.f21532d     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L60
            goto L50
        L2a:
            r7 = move-exception
            goto L62
        L2c:
            int r7 = r6.f21536c     // Catch: java.lang.Throwable -> L2a
            double r0 = (double) r7     // Catch: java.lang.Throwable -> L2a
            r2 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r0 = java.lang.Math.pow(r2, r0)     // Catch: java.lang.Throwable -> L2a
            Qg.n r7 = r6.f21534a     // Catch: java.lang.Throwable -> L2a
            r7.getClass()     // Catch: java.lang.Throwable -> L2a
            double r2 = java.lang.Math.random()     // Catch: java.lang.Throwable -> L2a
            r4 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r2 = r2 * r4
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L2a
            double r2 = (double) r2     // Catch: java.lang.Throwable -> L2a
            double r0 = r0 + r2
            long r2 = Tg.e.f21533e     // Catch: java.lang.Throwable -> L2a
            double r2 = (double) r2     // Catch: java.lang.Throwable -> L2a
            double r0 = java.lang.Math.min(r0, r2)     // Catch: java.lang.Throwable -> L2a
            long r0 = (long) r0
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L60
        L50:
            Qg.n r7 = r6.f21534a     // Catch: java.lang.Throwable -> L60
            Oc.c r7 = r7.f15857a     // Catch: java.lang.Throwable -> L60
            r7.getClass()     // Catch: java.lang.Throwable -> L60
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L60
            long r2 = r2 + r0
            r6.f21535b = r2     // Catch: java.lang.Throwable -> L60
            monitor-exit(r6)
            return
        L60:
            r7 = move-exception
            goto L6e
        L62:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L2a
            throw r7     // Catch: java.lang.Throwable -> L60
        L64:
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L60
            r7 = 0
            r6.f21536c = r7     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L60
            monitor-exit(r6)
            return
        L6b:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6b
            throw r7     // Catch: java.lang.Throwable -> L60
        L6e:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L60
            throw r7
    }
}
