package p481xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p481xg.h f83898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p462wg.i f83899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f83900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xg.o.a f83901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xg.o.a f83902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p481xg.m f83903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicMarkableReference<java.lang.String> f83904g;

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicMarkableReference<p481xg.e> f83905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<java.lang.Runnable> f83906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f83907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p481xg.o f83908d;

        public a(p481xg.o r2, boolean r3) {
                r1 = this;
                r1.<init>()
                r1.f83908d = r2
                java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
                r0 = 0
                r2.<init>(r0)
                r1.f83906b = r2
                r1.f83907c = r3
                xg.e r2 = new xg.e
                if (r3 == 0) goto L16
                r3 = 8192(0x2000, float:1.148E-41)
                goto L18
            L16:
                r3 = 1024(0x400, float:1.435E-42)
            L18:
                r2.<init>(r3)
                java.util.concurrent.atomic.AtomicMarkableReference r3 = new java.util.concurrent.atomic.AtomicMarkableReference
                r0 = 0
                r3.<init>(r2, r0)
                r1.f83905a = r3
                return
        }

        public final void a() {
                r3 = this;
                R3.C r0 = new R3.C
                r1 = 2
                r0.<init>(r3, r1)
                java.util.concurrent.atomic.AtomicReference<java.lang.Runnable> r1 = r3.f83906b
            L8:
                r2 = 0
                boolean r2 = r1.compareAndSet(r2, r0)
                if (r2 == 0) goto L19
                xg.o r3 = r3.f83908d
                wg.i r3 = r3.f83899b
                wg.b r3 = r3.f82339b
                r3.a(r0)
                return
            L19:
                java.lang.Object r2 = r1.get()
                if (r2 == 0) goto L8
                return
        }

        public final boolean b(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                monitor-enter(r1)
                java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r0 = r1.f83905a     // Catch: java.lang.Throwable -> L12
                java.lang.Object r0 = r0.getReference()     // Catch: java.lang.Throwable -> L12
                xg.e r0 = (p481xg.e) r0     // Catch: java.lang.Throwable -> L12
                boolean r2 = r0.b(r2, r3)     // Catch: java.lang.Throwable -> L12
                if (r2 != 0) goto L14
                r2 = 0
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
                return r2
            L12:
                r2 = move-exception
                goto L25
            L14:
                java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r2 = r1.f83905a     // Catch: java.lang.Throwable -> L12
                java.lang.Object r3 = r2.getReference()     // Catch: java.lang.Throwable -> L12
                xg.e r3 = (p481xg.e) r3     // Catch: java.lang.Throwable -> L12
                r0 = 1
                r2.set(r3, r0)     // Catch: java.lang.Throwable -> L12
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
                r1.a()
                return r0
            L25:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
                throw r2
        }
    }

    public o(java.lang.String r4, Bg.g r5, p462wg.i r6) {
            r3 = this;
            r3.<init>()
            xg.o$a r0 = new xg.o$a
            r1 = 0
            r0.<init>(r3, r1)
            r3.f83901d = r0
            xg.o$a r0 = new xg.o$a
            r2 = 1
            r0.<init>(r3, r2)
            r3.f83902e = r0
            xg.m r0 = new xg.m
            r0.<init>()
            r3.f83903f = r0
            java.util.concurrent.atomic.AtomicMarkableReference r0 = new java.util.concurrent.atomic.AtomicMarkableReference
            r2 = 0
            r0.<init>(r2, r1)
            r3.f83904g = r0
            r3.f83900c = r4
            xg.h r4 = new xg.h
            r4.<init>(r5)
            r3.f83898a = r4
            r3.f83899b = r6
            return
    }
}
