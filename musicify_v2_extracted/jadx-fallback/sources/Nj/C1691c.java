package Nj;

/* JADX INFO: renamed from: Nj.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1691c<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f13602b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.N<T>[] f13603a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* JADX INFO: renamed from: Nj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends Nj.AbstractC1731w0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f13604h = null;
        private volatile /* synthetic */ java.lang.Object _disposer$volatile;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Nj.C1709l f13605e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Nj.InterfaceC1688a0 f13606f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Nj.C1691c<T> f13607g;

        static {
                java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
                java.lang.String r1 = "_disposer$volatile"
                java.lang.Class<Nj.c$a> r2 = Nj.C1691c.a.class
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
                Nj.C1691c.a.f13604h = r0
                return
        }

        public a(Nj.C1691c r1, Nj.C1709l r2) {
                r0 = this;
                r0.f13607g = r1
                r0.<init>()
                r0.f13605e = r2
                return
        }

        @Override // Nj.AbstractC1731w0
        public final boolean i() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Nj.AbstractC1731w0
        public final void j(java.lang.Throwable r5) {
                r4 = this;
                Nj.l r0 = r4.f13605e
                if (r5 == 0) goto L25
                r0.getClass()
                Nj.u r1 = new Nj.u
                r2 = 0
                r1.<init>(r5, r2)
                r5 = 0
                Uj.y r5 = r0.F(r1, r5)
                if (r5 == 0) goto L4a
                r0.N(r5)
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Nj.C1691c.a.f13604h
                java.lang.Object r4 = r5.get(r4)
                Nj.c$b r4 = (Nj.C1691c.b) r4
                if (r4 == 0) goto L4a
                r4.b()
                return
            L25:
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = Nj.C1691c.f13602b
                Nj.c<T> r4 = r4.f13607g
                int r5 = r5.decrementAndGet(r4)
                if (r5 != 0) goto L4a
                java.util.ArrayList r5 = new java.util.ArrayList
                Nj.N<T>[] r4 = r4.f13603a
                int r1 = r4.length
                r5.<init>(r1)
                int r1 = r4.length
                r2 = 0
            L39:
                if (r2 >= r1) goto L47
                r3 = r4[r2]
                java.lang.Object r3 = r3.c()
                r5.add(r3)
                int r2 = r2 + 1
                goto L39
            L47:
                r0.resumeWith(r5)
            L4a:
                return
        }
    }

    /* JADX INFO: renamed from: Nj.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements Nj.InterfaceC1703i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Nj.C1691c<T>.a[] f13608a;

        public b(Nj.C1691c.a[] r1) {
                r0 = this;
                r0.<init>()
                r0.f13608a = r1
                return
        }

        @Override // Nj.InterfaceC1703i
        public final void a(java.lang.Throwable r1) {
                r0 = this;
                r0.b()
                return
        }

        public final void b() {
                r3 = this;
                Nj.c<T>$a[] r3 = r3.f13608a
                int r0 = r3.length
                r1 = 0
            L4:
                if (r1 >= r0) goto L19
                r2 = r3[r1]
                Nj.a0 r2 = r2.f13606f
                if (r2 == 0) goto L12
                r2.dispose()
                int r1 = r1 + 1
                goto L4
            L12:
                java.lang.String r3 = "handle"
                kotlin.jvm.internal.l.m(r3)
                r3 = 0
                throw r3
            L19:
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DisposeHandlersOnCancel["
                r0.<init>(r1)
                Nj.c<T>$a[] r2 = r2.f13608a
                r0.append(r2)
                r2 = 93
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            java.lang.Class<Nj.c> r0 = Nj.C1691c.class
            java.lang.String r1 = "notCompletedCount$volatile"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            Nj.C1691c.f13602b = r0
            return
    }

    public C1691c(Nj.N<? extends T>[] r1) {
            r0 = this;
            r0.<init>()
            r0.f13603a = r1
            int r1 = r1.length
            r0.notCompletedCount$volatile = r1
            return
    }
}
