package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C3.F f1616f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Executor f1617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<C3.F.b> f1618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f1619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1621e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<C3.F.a> f1622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.Executor f1623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C3.F f1624c;

        public b(C3.F r1, V3.f r2, java.util.concurrent.Executor r3) {
                r0 = this;
                r0.<init>()
                r0.f1624c = r1
                java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
                r1.<init>(r2)
                r0.f1622a = r1
                r0.f1623b = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3.F f1625a;

        public c(C3.F r1) {
                r0 = this;
                r0.f1625a = r1
                r0.<init>()
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r3, android.content.Intent r4) {
                r2 = this;
                C3.F r4 = r2.f1625a
                java.util.concurrent.Executor r4 = r4.f1617a
                C3.H r0 = new C3.H
                r1 = 0
                r0.<init>(r2, r1, r3)
                r4.execute(r0)
                return
        }
    }

    public F(android.content.Context r4) {
            r3 = this;
            r3.<init>()
            java.util.concurrent.Executor r0 = C3.C0984b.e()
            r3.f1617a = r0
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r3.f1618b = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r3.f1619c = r1
            r1 = 0
            r3.f1620d = r1
            C3.B r1 = new C3.B
            r2 = 0
            r1.<init>(r3, r2, r4)
            r0.execute(r1)
            return
    }

    public static synchronized C3.F a(android.content.Context r2) {
            java.lang.Class<C3.F> r0 = C3.F.class
            monitor-enter(r0)
            C3.F r1 = C3.F.f1616f     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            C3.F r1 = new C3.F     // Catch: java.lang.Throwable -> Lf
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lf
            C3.F.f1616f = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r2 = move-exception
            goto L15
        L11:
            C3.F r2 = C3.F.f1616f     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r2
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    public final int b() {
            r1 = this;
            java.lang.Object r0 = r1.f1619c
            monitor-enter(r0)
            int r1 = r1.f1620d     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            throw r1
    }

    public final void c(int r5) {
            r4 = this;
            java.util.concurrent.CopyOnWriteArrayList<C3.F$b> r0 = r4.f1618b
            java.util.Iterator r1 = r0.iterator()
        L6:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1e
            java.lang.Object r2 = r1.next()
            C3.F$b r2 = (C3.F.b) r2
            java.lang.ref.WeakReference<C3.F$a> r3 = r2.f1622a
            java.lang.Object r3 = r3.get()
            if (r3 != 0) goto L6
            r0.remove(r2)
            goto L6
        L1e:
            java.lang.Object r0 = r4.f1619c
            monitor-enter(r0)
            boolean r1 = r4.f1621e     // Catch: java.lang.Throwable -> L2b
            if (r1 == 0) goto L2d
            int r1 = r4.f1620d     // Catch: java.lang.Throwable -> L2b
            if (r1 != r5) goto L2d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            return
        L2b:
            r4 = move-exception
            goto L54
        L2d:
            r1 = 1
            r4.f1621e = r1     // Catch: java.lang.Throwable -> L2b
            r4.f1620d = r5     // Catch: java.lang.Throwable -> L2b
            java.util.concurrent.CopyOnWriteArrayList<C3.F$b> r4 = r4.f1618b     // Catch: java.lang.Throwable -> L2b
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
        L39:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L53
            java.lang.Object r5 = r4.next()
            C3.F$b r5 = (C3.F.b) r5
            r5.getClass()
            C3.G r0 = new C3.G
            r0.<init>(r5)
            java.util.concurrent.Executor r5 = r5.f1623b
            r5.execute(r0)
            goto L39
        L53:
            return
        L54:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            throw r4
    }
}
