package p089e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Runnable f57046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p042bi.C3148l<p089e.t> f57047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p089e.t f57048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.window.OnBackInvokedCallback f57049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.window.OnBackInvokedDispatcher f57050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f57051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f57052g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(java.lang.Object r1, java.lang.Object r2) {
                java.lang.String r0 = "dispatcher"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "callback"
                kotlin.jvm.internal.l.g(r2, r0)
                android.window.OnBackInvokedDispatcher r1 = (android.window.OnBackInvokedDispatcher) r1
                android.window.OnBackInvokedCallback r2 = (android.window.OnBackInvokedCallback) r2
                r0 = 0
                r1.registerOnBackInvokedCallback(r0, r2)
                return
        }

        public static void b(java.lang.Object r1, java.lang.Object r2) {
                java.lang.String r0 = "dispatcher"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "callback"
                kotlin.jvm.internal.l.g(r2, r0)
                android.window.OnBackInvokedDispatcher r1 = (android.window.OnBackInvokedDispatcher) r1
                android.window.OnBackInvokedCallback r2 = (android.window.OnBackInvokedCallback) r2
                r1.unregisterOnBackInvokedCallback(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements androidx.lifecycle.A, p089e.InterfaceC4947c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.AbstractC2922u f57053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p089e.t f57054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e.y.d f57055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p089e.y f57056d;

        public c(p089e.y r2, androidx.lifecycle.AbstractC2922u r3, p089e.t r4) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "onBackPressedCallback"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.f57056d = r2
                r1.f57053a = r3
                r1.f57054b = r4
                r3.a(r1)
                return
        }

        @Override // p089e.InterfaceC4947c
        public final void cancel() {
                r1 = this;
                androidx.lifecycle.u r0 = r1.f57053a
                r0.d(r1)
                e.t r0 = r1.f57054b
                java.util.concurrent.CopyOnWriteArrayList<e.c> r0 = r0.f57040b
                r0.remove(r1)
                e.y$d r0 = r1.f57055c
                if (r0 == 0) goto L13
                r0.cancel()
            L13:
                r0 = 0
                r1.f57055c = r0
                return
        }

        @Override // androidx.lifecycle.A
        public final void i(androidx.lifecycle.C r1, androidx.lifecycle.AbstractC2922u.a r2) {
                r0 = this;
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_START
                if (r2 != r1) goto Lf
                e.y r1 = r0.f57056d
                e.t r2 = r0.f57054b
                e.y$d r1 = r1.b(r2)
                r0.f57055c = r1
                return
            Lf:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_STOP
                if (r2 != r1) goto L1b
                e.y$d r0 = r0.f57055c
                if (r0 == 0) goto L22
                r0.cancel()
                return
            L1b:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
                if (r2 != r1) goto L22
                r0.cancel()
            L22:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d implements p089e.InterfaceC4947c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p089e.t f57057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p089e.y f57058b;

        public d(p089e.y r2, p089e.t r3) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "onBackPressedCallback"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.f57058b = r2
                r1.f57057a = r3
                return
        }

        @Override // p089e.InterfaceC4947c
        public final void cancel() {
                r4 = this;
                e.y r0 = r4.f57058b
                bi.l<e.t> r1 = r0.f57047b
                e.t r2 = r4.f57057a
                r1.remove(r2)
                e.t r1 = r0.f57048c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                r3 = 0
                if (r1 == 0) goto L17
                r2.a()
                r0.f57048c = r3
            L17:
                java.util.concurrent.CopyOnWriteArrayList<e.c> r0 = r2.f57040b
                r0.remove(r4)
                kotlin.jvm.internal.k r4 = r2.f57041c
                if (r4 == 0) goto L23
                r4.invoke()
            L23:
                r2.f57041c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                e.y r0 = (p089e.y) r0
                r0.f()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public y() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public y(java.lang.Runnable r5) {
            r4 = this;
            r4.<init>()
            r4.f57046a = r5
            bi.l r5 = new bi.l
            r5.<init>()
            r4.f57047b = r5
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r5 < r0) goto L3e
            r0 = 34
            if (r5 < r0) goto L32
            H.f0 r5 = new H.f0
            r0 = 1
            r5.<init>(r4, r0)
            Y0.b r0 = new Y0.b
            r1 = 1
            r0.<init>(r4, r1)
            e.u r1 = new e.u
            r1.<init>(r4)
            e.v r2 = new e.v
            r2.<init>(r4)
            e.z r3 = new e.z
            r3.<init>(r5, r0, r1, r2)
            goto L3c
        L32:
            e.w r5 = new e.w
            r5.<init>(r4)
            e.x r3 = new e.x
            r3.<init>(r5)
        L3c:
            r4.f57049d = r3
        L3e:
            return
    }

    public final void a(androidx.lifecycle.C r9, p089e.t r10) {
            r8 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "onBackPressedCallback"
            kotlin.jvm.internal.l.g(r10, r0)
            androidx.lifecycle.u r9 = r9.getLifecycle()
            androidx.lifecycle.u$b r0 = r9.b()
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r0 != r1) goto L17
            return
        L17:
            e.y$c r0 = new e.y$c
            r0.<init>(r8, r9, r10)
            java.util.concurrent.CopyOnWriteArrayList<e.c> r9 = r10.f57040b
            r9.add(r0)
            r8.f()
            e.y$e r1 = new e.y$e
            java.lang.String r6 = "updateEnabledCallbacks()V"
            r7 = 0
            r2 = 0
            java.lang.Class<e.y> r4 = p089e.y.class
            java.lang.String r5 = "updateEnabledCallbacks"
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r10.f57041c = r1
            return
    }

    public final e.y.d b(p089e.t r10) {
            r9 = this;
            java.lang.String r0 = "onBackPressedCallback"
            kotlin.jvm.internal.l.g(r10, r0)
            bi.l<e.t> r0 = r9.f57047b
            r0.addLast(r10)
            e.y$d r0 = new e.y$d
            r0.<init>(r9, r10)
            java.util.concurrent.CopyOnWriteArrayList<e.c> r1 = r10.f57040b
            r1.add(r0)
            r9.f()
            e.A r2 = new e.A
            java.lang.String r7 = "updateEnabledCallbacks()V"
            r8 = 0
            r3 = 0
            java.lang.Class<e.y> r5 = p089e.y.class
            java.lang.String r6 = "updateEnabledCallbacks"
            r4 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r10.f57041c = r2
            return r0
    }

    public final void c() {
            r4 = this;
            e.t r0 = r4.f57048c
            r1 = 0
            if (r0 != 0) goto L25
            bi.l<e.t> r0 = r4.f57047b
            int r2 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r2)
        Lf:
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto L21
            java.lang.Object r2 = r0.previous()
            r3 = r2
            e.t r3 = (p089e.t) r3
            boolean r3 = r3.f57039a
            if (r3 == 0) goto Lf
            goto L22
        L21:
            r2 = r1
        L22:
            r0 = r2
            e.t r0 = (p089e.t) r0
        L25:
            r4.f57048c = r1
            if (r0 == 0) goto L2c
            r0.a()
        L2c:
            return
    }

    public final void d() {
            r4 = this;
            e.t r0 = r4.f57048c
            r1 = 0
            if (r0 != 0) goto L25
            bi.l<e.t> r0 = r4.f57047b
            int r2 = r0.d()
            java.util.ListIterator r0 = r0.listIterator(r2)
        Lf:
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto L21
            java.lang.Object r2 = r0.previous()
            r3 = r2
            e.t r3 = (p089e.t) r3
            boolean r3 = r3.f57039a
            if (r3 == 0) goto Lf
            goto L22
        L21:
            r2 = r1
        L22:
            r0 = r2
            e.t r0 = (p089e.t) r0
        L25:
            r4.f57048c = r1
            if (r0 == 0) goto L2d
            r0.b()
            return
        L2d:
            java.lang.Runnable r4 = r4.f57046a
            if (r4 == 0) goto L34
            r4.run()
        L34:
            return
    }

    public final void e(boolean r4) {
            r3 = this;
            android.window.OnBackInvokedDispatcher r0 = r3.f57050e
            android.window.OnBackInvokedCallback r1 = r3.f57049d
            if (r0 == 0) goto L21
            if (r1 == 0) goto L21
            if (r4 == 0) goto L15
            boolean r2 = r3.f57051f
            if (r2 != 0) goto L15
            e.y.a.a(r0, r1)
            r4 = 1
            r3.f57051f = r4
            return
        L15:
            if (r4 != 0) goto L21
            boolean r4 = r3.f57051f
            if (r4 == 0) goto L21
            e.y.a.b(r0, r1)
            r4 = 0
            r3.f57051f = r4
        L21:
            return
    }

    public final void f() {
            r4 = this;
            boolean r0 = r4.f57052g
            r1 = 0
            bi.l<e.t> r2 = r4.f57047b
            if (r2 == 0) goto Le
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto Le
            goto L23
        Le:
            java.util.Iterator r2 = r2.iterator()
        L12:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L23
            java.lang.Object r3 = r2.next()
            e.t r3 = (p089e.t) r3
            boolean r3 = r3.f57039a
            if (r3 == 0) goto L12
            r1 = 1
        L23:
            r4.f57052g = r1
            if (r1 == r0) goto L30
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r0 < r2) goto L30
            r4.e(r1)
        L30:
            return
    }
}
