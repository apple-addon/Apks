package mk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final mk.d f65635h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.util.logging.Logger f65636i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mk.d.a f65637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f65640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f65641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f65642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final mk.e f65643g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.ThreadPoolExecutor f65644a;

        public a(kk.a r9) {
                r8 = this;
                r8.<init>()
                java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
                java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS
                java.util.concurrent.SynchronousQueue r6 = new java.util.concurrent.SynchronousQueue
                r6.<init>()
                r2 = 2147483647(0x7fffffff, float:NaN)
                r3 = 60
                r1 = 0
                r7 = r9
                r0.<init>(r1, r2, r3, r5, r6, r7)
                r8.f65644a = r0
                return
        }

        public final void a(mk.e r2) {
                r1 = this;
                java.lang.String r0 = "runnable"
                kotlin.jvm.internal.l.g(r2, r0)
                java.util.concurrent.ThreadPoolExecutor r1 = r1.f65644a
                r1.execute(r2)
                return
        }
    }

    static {
            mk.d r0 = new mk.d
            mk.d$a r1 = new mk.d$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = kk.b.f62963g
            r2.append(r3)
            java.lang.String r3 = " TaskRunner"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "name"
            kotlin.jvm.internal.l.g(r2, r3)
            kk.a r3 = new kk.a
            r4 = 1
            r3.<init>(r2, r4)
            r1.<init>(r3)
            r0.<init>(r1)
            mk.d.f65635h = r0
            java.lang.Class<mk.d> r0 = mk.d.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            java.lang.String r1 = "getLogger(TaskRunner::class.java.name)"
            kotlin.jvm.internal.l.f(r0, r1)
            mk.d.f65636i = r0
            return
    }

    public d(mk.d.a r1) {
            r0 = this;
            r0.<init>()
            r0.f65637a = r1
            r1 = 10000(0x2710, float:1.4013E-41)
            r0.f65638b = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f65641e = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f65642f = r1
            mk.e r1 = new mk.e
            r1.<init>(r0)
            r0.f65643g = r1
            return
    }

    public static final void a(mk.d r5, mk.a r6) {
            r5.getClass()
            byte[] r0 = kk.b.f62957a
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.String r1 = r0.getName()
            java.lang.String r2 = r6.f65624a
            r0.setName(r2)
            long r2 = r6.a()     // Catch: java.lang.Throwable -> L24
            monitor-enter(r5)
            r5.b(r6, r2)     // Catch: java.lang.Throwable -> L21
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L21
            monitor-exit(r5)
            r0.setName(r1)
            return
        L21:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        L24:
            r2 = move-exception
            monitor-enter(r5)
            r3 = -1
            r5.b(r6, r3)     // Catch: java.lang.Throwable -> L32
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L32
            monitor-exit(r5)
            r0.setName(r1)
            throw r2
        L32:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
    }

    public final void b(mk.a r5, long r6) {
            r4 = this;
            byte[] r0 = kk.b.f62957a
            mk.c r0 = r5.f65626c
            kotlin.jvm.internal.l.d(r0)
            mk.a r1 = r0.f65632d
            if (r1 != r5) goto L36
            boolean r1 = r0.f65634f
            r2 = 0
            r0.f65634f = r2
            r2 = 0
            r0.f65632d = r2
            java.util.ArrayList r2 = r4.f65641e
            r2.remove(r0)
            r2 = -1
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 == 0) goto L28
            if (r1 != 0) goto L28
            boolean r1 = r0.f65631c
            if (r1 != 0) goto L28
            r1 = 1
            r0.e(r5, r6, r1)
        L28:
            java.util.ArrayList r5 = r0.f65633e
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L35
            java.util.ArrayList r4 = r4.f65642f
            r4.add(r0)
        L35:
            return
        L36:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Check failed."
            r4.<init>(r5)
            throw r4
    }

    public final mk.a c() {
            r19 = this;
            r1 = r19
            r0 = -1
            byte[] r2 = kk.b.f62957a
        L5:
            java.util.ArrayList r2 = r1.f65642f
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L11
            r16 = 0
            goto L98
        L11:
            mk.d$a r3 = r1.f65637a
            long r5 = java.lang.System.nanoTime()
            java.util.Iterator r7 = r2.iterator()
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 0
        L21:
            boolean r11 = r7.hasNext()
            r12 = 0
            r14 = 1
            r15 = 0
            if (r11 == 0) goto L56
            java.lang.Object r11 = r7.next()
            mk.c r11 = (mk.c) r11
            java.util.ArrayList r11 = r11.f65633e
            java.lang.Object r11 = r11.get(r15)
            mk.a r11 = (mk.a) r11
            r17 = r5
            r16 = 0
            long r4 = r11.f65627d
            long r4 = r4 - r17
            long r4 = java.lang.Math.max(r12, r4)
            int r6 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r6 <= 0) goto L50
            long r8 = java.lang.Math.min(r4, r8)
        L4d:
            r5 = r17
            goto L21
        L50:
            if (r10 == 0) goto L54
            r4 = r14
            goto L5b
        L54:
            r10 = r11
            goto L4d
        L56:
            r17 = r5
            r16 = 0
            r4 = r15
        L5b:
            java.util.ArrayList r5 = r1.f65641e
            if (r10 == 0) goto L89
            byte[] r0 = kk.b.f62957a
            r6 = -1
            r10.f65627d = r6
            mk.c r0 = r10.f65626c
            kotlin.jvm.internal.l.d(r0)
            java.util.ArrayList r6 = r0.f65633e
            r6.remove(r10)
            r2.remove(r0)
            r0.f65632d = r10
            r5.add(r0)
            if (r4 != 0) goto L83
            boolean r0 = r1.f65639c
            if (r0 != 0) goto L88
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L88
        L83:
            mk.e r0 = r1.f65643g
            r3.a(r0)
        L88:
            return r10
        L89:
            boolean r3 = r1.f65639c
            if (r3 == 0) goto L99
            long r2 = r1.f65640d
            long r2 = r2 - r17
            int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r0 >= 0) goto L98
            r1.notify()
        L98:
            return r16
        L99:
            r1.f65639c = r14
            long r3 = r17 + r8
            r1.f65640d = r3
            r3 = 1000000(0xf4240, double:4.940656E-318)
            long r6 = r8 / r3
            long r3 = r3 * r6
            long r3 = r8 - r3
            int r10 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r10 > 0) goto Laf
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 <= 0) goto Lb3
        Laf:
            int r3 = (int) r3     // Catch: java.lang.Throwable -> Lb7 java.lang.InterruptedException -> Lb9
            r1.wait(r6, r3)     // Catch: java.lang.Throwable -> Lb7 java.lang.InterruptedException -> Lb9
        Lb3:
            r1.f65639c = r15
            goto L5
        Lb7:
            r0 = move-exception
            goto Le8
        Lb9:
            int r3 = r5.size()     // Catch: java.lang.Throwable -> Lb7
            int r3 = r3 - r14
        Lbe:
            if (r0 >= r3) goto Lcb
            java.lang.Object r4 = r5.get(r3)     // Catch: java.lang.Throwable -> Lb7
            mk.c r4 = (mk.c) r4     // Catch: java.lang.Throwable -> Lb7
            r4.b()     // Catch: java.lang.Throwable -> Lb7
            int r3 = r3 + r0
            goto Lbe
        Lcb:
            int r3 = r2.size()     // Catch: java.lang.Throwable -> Lb7
            int r3 = r3 - r14
        Ld0:
            if (r0 >= r3) goto Lb3
            java.lang.Object r4 = r2.get(r3)     // Catch: java.lang.Throwable -> Lb7
            mk.c r4 = (mk.c) r4     // Catch: java.lang.Throwable -> Lb7
            r4.b()     // Catch: java.lang.Throwable -> Lb7
            java.util.ArrayList r4 = r4.f65633e     // Catch: java.lang.Throwable -> Lb7
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> Lb7
            if (r4 == 0) goto Le6
            r2.remove(r3)     // Catch: java.lang.Throwable -> Lb7
        Le6:
            int r3 = r3 + r0
            goto Ld0
        Le8:
            r1.f65639c = r15
            throw r0
    }

    public final void d(mk.c r3) {
            r2 = this;
            java.lang.String r0 = "taskQueue"
            kotlin.jvm.internal.l.g(r3, r0)
            byte[] r0 = kk.b.f62957a
            mk.a r0 = r3.f65632d
            if (r0 != 0) goto L27
            java.util.ArrayList r0 = r3.f65633e
            boolean r0 = r0.isEmpty()
            java.util.ArrayList r1 = r2.f65642f
            if (r0 != 0) goto L24
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.contains(r3)
            if (r0 != 0) goto L27
            r1.add(r3)
            goto L27
        L24:
            r1.remove(r3)
        L27:
            boolean r3 = r2.f65639c
            mk.d$a r0 = r2.f65637a
            if (r3 == 0) goto L31
            r2.notify()
            return
        L31:
            mk.e r2 = r2.f65643g
            r0.a(r2)
            return
    }

    public final mk.c e() {
            r3 = this;
            monitor-enter(r3)
            int r0 = r3.f65638b     // Catch: java.lang.Throwable -> L14
            int r1 = r0 + 1
            r3.f65638b = r1     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)
            mk.c r1 = new mk.c
            java.lang.String r2 = "Q"
            java.lang.String r0 = F9.c.a(r0, r2)
            r1.<init>(r3, r0)
            return r1
        L14:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
    }
}
