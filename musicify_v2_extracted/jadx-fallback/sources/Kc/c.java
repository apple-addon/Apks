package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f10762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f10763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.ref.ReferenceQueue<Kc.p<?>> f10764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Kc.m f10765d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.lang.ref.WeakReference<Kc.p<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Kc.o f10766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Kc.v<?> f10768c;

        public a(Kc.o r1, Kc.p r2, java.lang.ref.ReferenceQueue r3) {
                r0 = this;
                r0.<init>(r2, r3)
                java.lang.String r3 = "Argument must not be null"
                P0.o.h(r1, r3)
                r0.f10766a = r1
                boolean r1 = r2.f10913a
                r2 = 0
                r0.f10768c = r2
                r0.f10767b = r1
                return
        }
    }

    public c() {
            r2 = this;
            Kc.a r0 = new Kc.a
            r0.<init>()
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor(r0)
            r2.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2.f10763b = r1
            java.lang.ref.ReferenceQueue r1 = new java.lang.ref.ReferenceQueue
            r1.<init>()
            r2.f10764c = r1
            r2.f10762a = r0
            Kc.b r1 = new Kc.b
            r1.<init>(r2)
            r0.execute(r1)
            return
    }

    public final synchronized void a(Kc.o r3, Kc.p r4) {
            r2 = this;
            monitor-enter(r2)
            Kc.c$a r0 = new Kc.c$a     // Catch: java.lang.Throwable -> L1a
            java.lang.ref.ReferenceQueue<Kc.p<?>> r1 = r2.f10764c     // Catch: java.lang.Throwable -> L1a
            r0.<init>(r3, r4, r1)     // Catch: java.lang.Throwable -> L1a
            java.util.HashMap r4 = r2.f10763b     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r3 = r4.put(r3, r0)     // Catch: java.lang.Throwable -> L1a
            Kc.c$a r3 = (Kc.c.a) r3     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L18
            r4 = 0
            r3.f10768c = r4     // Catch: java.lang.Throwable -> L1a
            r3.clear()     // Catch: java.lang.Throwable -> L1a
        L18:
            monitor-exit(r2)
            return
        L1a:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r3
    }

    public final void b(Kc.c.a r8) {
            r7 = this;
            monitor-enter(r7)
            java.util.HashMap r0 = r7.f10763b     // Catch: java.lang.Throwable -> L25
            Kc.o r1 = r8.f10766a     // Catch: java.lang.Throwable -> L25
            r0.remove(r1)     // Catch: java.lang.Throwable -> L25
            boolean r0 = r8.f10767b     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L28
            Kc.v<?> r2 = r8.f10768c     // Catch: java.lang.Throwable -> L25
            if (r2 != 0) goto L11
            goto L28
        L11:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L25
            Kc.p r1 = new Kc.p
            Kc.o r5 = r8.f10766a
            Kc.m r6 = r7.f10765d
            r3 = 1
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            Kc.m r7 = r7.f10765d
            Kc.o r8 = r8.f10766a
            r7.d(r8, r1)
            return
        L25:
            r0 = move-exception
            r8 = r0
            goto L2a
        L28:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L25
            return
        L2a:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L25
            throw r8
    }
}
