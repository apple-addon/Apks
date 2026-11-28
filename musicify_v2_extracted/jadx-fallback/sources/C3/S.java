package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S implements C3.InterfaceC1001t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.ArrayList f1687b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Handler f1688a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C3.InterfaceC1001t.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.os.Message f1689a;

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public final void a() {
                r3 = this;
                r0 = 0
                r3.f1689a = r0
                java.util.ArrayList r0 = C3.S.f1687b
                monitor-enter(r0)
                int r1 = r0.size()     // Catch: java.lang.Throwable -> L13
                r2 = 50
                if (r1 >= r2) goto L11
                r0.add(r3)     // Catch: java.lang.Throwable -> L13
            L11:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
                return
            L13:
                r3 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
                throw r3
        }

        public final void b() {
                r1 = this;
                android.os.Message r0 = r1.f1689a
                r0.getClass()
                r0.sendToTarget()
                r1.a()
                return
        }
    }

    static {
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 50
            r0.<init>(r1)
            C3.S.f1687b = r0
            return
    }

    public S(android.os.Handler r1) {
            r0 = this;
            r0.<init>()
            r0.f1688a = r1
            return
    }

    public static C3.S.a g() {
            java.util.ArrayList r0 = C3.S.f1687b
            monitor-enter(r0)
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lf
            if (r1 == 0) goto L11
            C3.S$a r1 = new C3.S$a     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            goto L1d
        Lf:
            r1 = move-exception
            goto L1f
        L11:
            int r1 = r0.size()     // Catch: java.lang.Throwable -> Lf
            int r1 = r1 + (-1)
            java.lang.Object r1 = r0.remove(r1)     // Catch: java.lang.Throwable -> Lf
            C3.S$a r1 = (C3.S.a) r1     // Catch: java.lang.Throwable -> Lf
        L1d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r1
        L1f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    @Override // C3.InterfaceC1001t
    public final boolean a(int r3, int r4) {
            r2 = this;
            android.os.Handler r2 = r2.f1688a
            long r0 = (long) r4
            boolean r2 = r2.sendEmptyMessageDelayed(r3, r0)
            return r2
    }

    @Override // C3.InterfaceC1001t
    public final void b() {
            r1 = this;
            android.os.Handler r1 = r1.f1688a
            r0 = 0
            r1.removeCallbacksAndMessages(r0)
            return
    }

    @Override // C3.InterfaceC1001t
    public final boolean c(int r1) {
            r0 = this;
            android.os.Handler r0 = r0.f1688a
            boolean r0 = r0.hasMessages(r1)
            return r0
    }

    @Override // C3.InterfaceC1001t
    public final boolean d(C3.InterfaceC1001t.a r2) {
            r1 = this;
            C3.S$a r2 = (C3.S.a) r2
            android.os.Message r0 = r2.f1689a
            r0.getClass()
            android.os.Handler r1 = r1.f1688a
            boolean r1 = r1.sendMessageAtFrontOfQueue(r0)
            r2.a()
            return r1
    }

    @Override // C3.InterfaceC1001t
    public final boolean e(java.lang.Runnable r3) {
            r2 = this;
            android.os.Handler r2 = r2.f1688a
            r0 = 1000(0x3e8, double:4.94E-321)
            boolean r2 = r2.postDelayed(r3, r0)
            return r2
    }

    @Override // C3.InterfaceC1001t
    public final boolean f(long r2) {
            r1 = this;
            android.os.Handler r1 = r1.f1688a
            r0 = 2
            boolean r1 = r1.sendEmptyMessageAtTime(r0, r2)
            return r1
    }

    @Override // C3.InterfaceC1001t
    public final android.os.Looper getLooper() {
            r0 = this;
            android.os.Handler r0 = r0.f1688a
            android.os.Looper r0 = r0.getLooper()
            return r0
    }

    @Override // C3.InterfaceC1001t
    public final C3.S.a obtainMessage(int r2) {
            r1 = this;
            C3.S$a r0 = g()
            android.os.Handler r1 = r1.f1688a
            android.os.Message r1 = r1.obtainMessage(r2)
            r0.f1689a = r1
            return r0
    }

    @Override // C3.InterfaceC1001t
    public final C3.S.a obtainMessage(int r2, int r3, int r4) {
            r1 = this;
            C3.S$a r0 = g()
            android.os.Handler r1 = r1.f1688a
            android.os.Message r1 = r1.obtainMessage(r2, r3, r4)
            r0.f1689a = r1
            return r0
    }

    @Override // C3.InterfaceC1001t
    public final C3.S.a obtainMessage(int r2, int r3, int r4, java.lang.Object r5) {
            r1 = this;
            C3.S$a r0 = g()
            android.os.Handler r1 = r1.f1688a
            android.os.Message r1 = r1.obtainMessage(r2, r3, r4, r5)
            r0.f1689a = r1
            return r0
    }

    @Override // C3.InterfaceC1001t
    public final C3.S.a obtainMessage(int r2, java.lang.Object r3) {
            r1 = this;
            C3.S$a r0 = g()
            android.os.Handler r1 = r1.f1688a
            android.os.Message r1 = r1.obtainMessage(r2, r3)
            r0.f1689a = r1
            return r0
    }

    @Override // C3.InterfaceC1001t
    public final boolean post(java.lang.Runnable r1) {
            r0 = this;
            android.os.Handler r0 = r0.f1688a
            boolean r0 = r0.post(r1)
            return r0
    }

    @Override // C3.InterfaceC1001t
    public final void removeMessages(int r2) {
            r1 = this;
            if (r2 == 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            F3.m.n(r0)
            android.os.Handler r1 = r1.f1688a
            r1.removeMessages(r2)
            return
    }

    @Override // C3.InterfaceC1001t
    public final boolean sendEmptyMessage(int r1) {
            r0 = this;
            android.os.Handler r0 = r0.f1688a
            boolean r0 = r0.sendEmptyMessage(r1)
            return r0
    }
}
