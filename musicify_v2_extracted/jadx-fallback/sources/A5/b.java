package A5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends androidx.recyclerview.widget.RecyclerView.f<A5.i> implements A5.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.AbstractC2922u f302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.fragment.app.G f303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F.C1112u<androidx.fragment.app.ComponentCallbacksC2867o> f304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F.C1112u<androidx.fragment.app.ComponentCallbacksC2867o.n> f305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F.C1112u<java.lang.Integer> f306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public A5.b.c f307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f308j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f309k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.lifecycle.A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ A5.i f310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ A5.b f311b;

        public a(A5.b r1, A5.i r2) {
                r0 = this;
                r0.<init>()
                r0.f311b = r1
                r0.f310a = r2
                return
        }

        @Override // androidx.lifecycle.A
        public final void i(androidx.lifecycle.C r2, androidx.lifecycle.AbstractC2922u.a r3) {
                r1 = this;
                A5.b r3 = r1.f311b
                androidx.fragment.app.G r0 = r3.f303e
                boolean r0 = r0.Q()
                if (r0 == 0) goto Lb
                goto L23
            Lb:
                androidx.lifecycle.u r2 = r2.getLifecycle()
                r2.d(r1)
                A5.i r1 = r1.f310a
                android.view.View r2 = r1.f33215a
                android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                boolean r2 = r2.isAttachedToWindow()
                if (r2 == 0) goto L23
                r3.B(r1)
            L23:
                return
        }
    }

    /* JADX INFO: renamed from: A5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0003b extends androidx.recyclerview.widget.RecyclerView.h {
        @Override // androidx.recyclerview.widget.RecyclerView.h
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void b(int r1, int r2) {
                r0 = this;
                r0.a()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void c(int r1, int r2, java.lang.Object r3) {
                r0 = this;
                r0.a()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int r1, int r2) {
                r0 = this;
                r0.a()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int r1, int r2) {
                r0 = this;
                r0.a()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int r1, int r2) {
                r0 = this;
                r0.a()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public A5.f f312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public A5.g f313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public A5.h f314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.viewpager2.widget.ViewPager2 f315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f316e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ A5.b f317f;

        public c(A5.b r3) {
                r2 = this;
                r2.<init>()
                r2.f317f = r3
                r0 = -1
                r2.f316e = r0
                return
        }

        public static androidx.viewpager2.widget.ViewPager2 a(androidx.recyclerview.widget.RecyclerView r3) {
                android.view.ViewParent r3 = r3.getParent()
                boolean r0 = r3 instanceof androidx.viewpager2.widget.ViewPager2
                if (r0 == 0) goto Lb
                androidx.viewpager2.widget.ViewPager2 r3 = (androidx.viewpager2.widget.ViewPager2) r3
                return r3
            Lb:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Expected ViewPager2 instance. Got: "
                r1.<init>(r2)
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.<init>(r3)
                throw r0
        }

        public final void b(boolean r10) {
                r9 = this;
                A5.b r0 = r9.f317f
                androidx.fragment.app.G r1 = r0.f303e
                boolean r1 = r1.Q()
                if (r1 == 0) goto Lc
                goto La4
            Lc:
                androidx.viewpager2.widget.ViewPager2 r1 = r9.f315d
                int r1 = r1.getScrollState()
                if (r1 == 0) goto L16
                goto La4
            L16:
                F.u<androidx.fragment.app.o> r1 = r0.f304f
                boolean r2 = r1.f()
                if (r2 != 0) goto La4
                int r2 = r0.d()
                if (r2 != 0) goto L26
                goto La4
            L26:
                androidx.viewpager2.widget.ViewPager2 r2 = r9.f315d
                int r2 = r2.getCurrentItem()
                int r3 = r0.d()
                if (r2 < r3) goto L34
                goto La4
            L34:
                long r2 = r0.e(r2)
                long r4 = r9.f316e
                int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r4 != 0) goto L41
                if (r10 != 0) goto L41
                goto La4
            L41:
                java.lang.Object r10 = r1.b(r2)
                androidx.fragment.app.o r10 = (androidx.fragment.app.ComponentCallbacksC2867o) r10
                if (r10 == 0) goto La4
                boolean r10 = r10.isAdded()
                if (r10 != 0) goto L50
                goto La4
            L50:
                r9.f316e = r2
                androidx.fragment.app.G r10 = r0.f303e
                r10.getClass()
                androidx.fragment.app.a r0 = new androidx.fragment.app.a
                r0.<init>(r10)
                r10 = 0
                r2 = 0
                r3 = r10
            L5f:
                int r4 = r1.k()
                if (r3 >= r4) goto L92
                long r4 = r1.h(r3)
                java.lang.Object r6 = r1.l(r3)
                androidx.fragment.app.o r6 = (androidx.fragment.app.ComponentCallbacksC2867o) r6
                boolean r7 = r6.isAdded()
                if (r7 != 0) goto L76
                goto L8f
            L76:
                long r7 = r9.f316e
                int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                if (r7 == 0) goto L82
                androidx.lifecycle.u$b r7 = androidx.lifecycle.AbstractC2922u.b.STARTED
                r0.n(r6, r7)
                goto L83
            L82:
                r2 = r6
            L83:
                long r7 = r9.f316e
                int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                if (r4 != 0) goto L8b
                r4 = 1
                goto L8c
            L8b:
                r4 = r10
            L8c:
                r6.setMenuVisibility(r4)
            L8f:
                int r3 = r3 + 1
                goto L5f
            L92:
                if (r2 == 0) goto L99
                androidx.lifecycle.u$b r9 = androidx.lifecycle.AbstractC2922u.b.RESUMED
                r0.n(r2, r9)
            L99:
                java.util.ArrayList<androidx.fragment.app.S$a> r9 = r0.f30979a
                boolean r9 = r9.isEmpty()
                if (r9 != 0) goto La4
                r0.i()
            La4:
                return
        }
    }

    public b(androidx.fragment.app.G r2, androidx.lifecycle.AbstractC2922u r3) {
            r1 = this;
            r1.<init>()
            F.u r0 = new F.u
            r0.<init>()
            r1.f304f = r0
            F.u r0 = new F.u
            r0.<init>()
            r1.f305g = r0
            F.u r0 = new F.u
            r0.<init>()
            r1.f306h = r0
            r0 = 0
            r1.f308j = r0
            r1.f309k = r0
            r1.f303e = r2
            r1.f302d = r3
            r2 = 1
            r1.u(r2)
            return
    }

    public b(androidx.fragment.app.ComponentCallbacksC2867o r2) {
            r1 = this;
            androidx.fragment.app.G r0 = r2.getChildFragmentManager()
            androidx.lifecycle.u r2 = r2.getLifecycle()
            r1.<init>(r0, r2)
            return
    }

    public static void w(android.view.View r2, android.widget.FrameLayout r3) {
            int r0 = r3.getChildCount()
            r1 = 1
            if (r0 > r1) goto L2a
            android.view.ViewParent r0 = r2.getParent()
            if (r0 != r3) goto Le
            return
        Le:
            int r0 = r3.getChildCount()
            if (r0 <= 0) goto L17
            r3.removeAllViews()
        L17:
            android.view.ViewParent r0 = r2.getParent()
            if (r0 == 0) goto L26
            android.view.ViewParent r0 = r2.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r0.removeView(r2)
        L26:
            r3.addView(r2)
            return
        L2a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Design assumption violated."
            r2.<init>(r3)
            throw r2
    }

    public final java.lang.Long A(int r5) {
            r4 = this;
            r0 = 0
            r1 = 0
        L2:
            F.u<java.lang.Integer> r2 = r4.f306h
            int r3 = r2.k()
            if (r1 >= r3) goto L2c
            java.lang.Object r3 = r2.l(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r3 != r5) goto L29
            if (r0 != 0) goto L21
            long r2 = r2.h(r1)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            goto L29
        L21:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Design assumption violated: a ViewHolder can only be bound to one item at a time."
            r4.<init>(r5)
            throw r4
        L29:
            int r1 = r1 + 1
            goto L2
        L2c:
            return r0
    }

    public final void B(A5.i r7) {
            r6 = this;
            F.u<androidx.fragment.app.o> r0 = r6.f304f
            long r1 = r7.f33219e
            java.lang.Object r0 = r0.b(r1)
            androidx.fragment.app.o r0 = (androidx.fragment.app.ComponentCallbacksC2867o) r0
            java.lang.String r1 = "Design assumption violated."
            if (r0 == 0) goto L9e
            android.view.View r2 = r7.f33215a
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            android.view.View r3 = r0.getView()
            boolean r4 = r0.isAdded()
            if (r4 != 0) goto L25
            if (r3 != 0) goto L1f
            goto L25
        L1f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r1)
            throw r6
        L25:
            boolean r1 = r0.isAdded()
            androidx.fragment.app.G r4 = r6.f303e
            r5 = 0
            if (r1 == 0) goto L39
            if (r3 != 0) goto L39
            A5.c r7 = new A5.c
            r7.<init>(r6, r0, r2)
            r4.Y(r7, r5)
            return
        L39:
            boolean r1 = r0.isAdded()
            if (r1 == 0) goto L4f
            android.view.ViewParent r1 = r3.getParent()
            if (r1 == 0) goto L4f
            android.view.ViewParent r6 = r3.getParent()
            if (r6 == r2) goto L92
            w(r3, r2)
            return
        L4f:
            boolean r1 = r0.isAdded()
            if (r1 == 0) goto L59
            w(r3, r2)
            return
        L59:
            boolean r1 = r4.Q()
            if (r1 != 0) goto L8e
            A5.c r1 = new A5.c
            r1.<init>(r6, r0, r2)
            r4.Y(r1, r5)
            androidx.fragment.app.a r1 = new androidx.fragment.app.a
            r1.<init>(r4)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "f"
            r2.<init>(r3)
            long r3 = r7.f33219e
            r2.append(r3)
            java.lang.String r7 = r2.toString()
            r2 = 1
            r1.d(r5, r0, r7, r2)
            androidx.lifecycle.u$b r7 = androidx.lifecycle.AbstractC2922u.b.STARTED
            r1.n(r0, r7)
            r1.i()
            A5.b$c r6 = r6.f307i
            r6.b(r5)
            return
        L8e:
            boolean r0 = r4.f30874I
            if (r0 == 0) goto L93
        L92:
            return
        L93:
            A5.b$a r0 = new A5.b$a
            r0.<init>(r6, r7)
            androidx.lifecycle.u r6 = r6.f302d
            r6.a(r0)
            return
        L9e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r1)
            throw r6
    }

    public final void C(long r6) {
            r5 = this;
            F.u<androidx.fragment.app.o> r0 = r5.f304f
            java.lang.Object r1 = r0.b(r6)
            androidx.fragment.app.o r1 = (androidx.fragment.app.ComponentCallbacksC2867o) r1
            if (r1 != 0) goto Lb
            return
        Lb:
            android.view.View r2 = r1.getView()
            if (r2 == 0) goto L20
            android.view.View r2 = r1.getView()
            android.view.ViewParent r2 = r2.getParent()
            if (r2 == 0) goto L20
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            r2.removeAllViews()
        L20:
            boolean r2 = r5.x(r6)
            F.u<androidx.fragment.app.o$n> r3 = r5.f305g
            if (r2 != 0) goto L2b
            r3.j(r6)
        L2b:
            boolean r2 = r1.isAdded()
            if (r2 != 0) goto L35
            r0.j(r6)
            return
        L35:
            androidx.fragment.app.G r2 = r5.f303e
            boolean r4 = r2.Q()
            if (r4 == 0) goto L41
            r6 = 1
            r5.f309k = r6
            return
        L41:
            boolean r4 = r1.isAdded()
            if (r4 == 0) goto L54
            boolean r5 = r5.x(r6)
            if (r5 == 0) goto L54
            androidx.fragment.app.o$n r5 = r2.d0(r1)
            r3.i(r6, r5)
        L54:
            androidx.fragment.app.a r5 = new androidx.fragment.app.a
            r5.<init>(r2)
            r5.m(r1)
            r5.i()
            r0.j(r6)
            return
    }

    @Override // A5.j
    public final android.os.Bundle a() {
            r9 = this;
            android.os.Bundle r0 = new android.os.Bundle
            F.u<androidx.fragment.app.o> r1 = r9.f304f
            int r2 = r1.k()
            F.u<androidx.fragment.app.o$n> r3 = r9.f305g
            int r4 = r3.k()
            int r4 = r4 + r2
            r0.<init>(r4)
            r2 = 0
            r4 = r2
        L14:
            int r5 = r1.k()
            if (r4 >= r5) goto L3a
            long r5 = r1.h(r4)
            java.lang.Object r7 = r1.b(r5)
            androidx.fragment.app.o r7 = (androidx.fragment.app.ComponentCallbacksC2867o) r7
            if (r7 == 0) goto L37
            boolean r8 = r7.isAdded()
            if (r8 == 0) goto L37
            java.lang.String r8 = "f#"
            java.lang.String r5 = C3.J.b(r5, r8)
            androidx.fragment.app.G r6 = r9.f303e
            r6.X(r0, r7, r5)
        L37:
            int r4 = r4 + 1
            goto L14
        L3a:
            int r1 = r3.k()
            if (r2 >= r1) goto L5c
            long r4 = r3.h(r2)
            boolean r1 = r9.x(r4)
            if (r1 == 0) goto L59
            java.lang.String r1 = "s#"
            java.lang.String r1 = C3.J.b(r4, r1)
            java.lang.Object r4 = r3.b(r4)
            android.os.Parcelable r4 = (android.os.Parcelable) r4
            r0.putParcelable(r1, r4)
        L59:
            int r2 = r2 + 1
            goto L3a
        L5c:
            return r0
    }

    @Override // A5.j
    public final void b(android.os.Parcelable r8) {
            r7 = this;
            F.u<androidx.fragment.app.o$n> r0 = r7.f305g
            boolean r1 = r0.f()
            if (r1 == 0) goto Lba
            F.u<androidx.fragment.app.o> r1 = r7.f304f
            boolean r2 = r1.f()
            if (r2 == 0) goto Lba
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.lang.ClassLoader r2 = r8.getClassLoader()
            if (r2 != 0) goto L23
            java.lang.Class r2 = r7.getClass()
            java.lang.ClassLoader r2 = r2.getClassLoader()
            r8.setClassLoader(r2)
        L23:
            java.util.Set r2 = r8.keySet()
            java.util.Iterator r2 = r2.iterator()
        L2b:
            boolean r3 = r2.hasNext()
            r4 = 1
            if (r3 == 0) goto L8f
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r5 = "f#"
            boolean r5 = r3.startsWith(r5)
            r6 = 2
            if (r5 == 0) goto L48
            int r5 = r3.length()
            if (r5 <= r6) goto L48
            goto L49
        L48:
            r4 = 0
        L49:
            if (r4 == 0) goto L5d
            java.lang.String r4 = r3.substring(r6)
            long r4 = java.lang.Long.parseLong(r4)
            androidx.fragment.app.G r6 = r7.f303e
            androidx.fragment.app.o r3 = r6.I(r3, r8)
            r1.i(r4, r3)
            goto L2b
        L5d:
            java.lang.String r4 = "s#"
            boolean r4 = r3.startsWith(r4)
            if (r4 == 0) goto L83
            int r4 = r3.length()
            if (r4 <= r6) goto L83
            java.lang.String r4 = r3.substring(r6)
            long r4 = java.lang.Long.parseLong(r4)
            android.os.Parcelable r3 = r8.getParcelable(r3)
            androidx.fragment.app.o$n r3 = (androidx.fragment.app.ComponentCallbacksC2867o.n) r3
            boolean r6 = r7.x(r4)
            if (r6 == 0) goto L2b
            r0.i(r4, r3)
            goto L2b
        L83:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Unexpected key in savedState: "
            java.lang.String r8 = r8.concat(r3)
            r7.<init>(r8)
            throw r7
        L8f:
            boolean r8 = r1.f()
            if (r8 != 0) goto Lb9
            r7.f309k = r4
            r7.f308j = r4
            r7.z()
            android.os.Handler r8 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r8.<init>(r0)
            A5.d r0 = new A5.d
            r0.<init>(r7)
            A5.e r1 = new A5.e
            r1.<init>(r8, r0)
            androidx.lifecycle.u r7 = r7.f302d
            r7.a(r1)
            r1 = 10000(0x2710, double:4.9407E-320)
            r8.postDelayed(r0, r1)
        Lb9:
            return
        Lba:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Expected the adapter to be 'fresh' while restoring state."
            r7.<init>(r8)
            throw r7
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public long e(int r1) {
            r0 = this;
            long r0 = (long) r1
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void k(androidx.recyclerview.widget.RecyclerView r3) {
            r2 = this;
            A5.b$c r0 = r2.f307i
            if (r0 != 0) goto L34
            A5.b$c r0 = new A5.b$c
            r0.<init>(r2)
            r2.f307i = r0
            androidx.viewpager2.widget.ViewPager2 r3 = A5.b.c.a(r3)
            r0.f315d = r3
            A5.f r3 = new A5.f
            r3.<init>(r0)
            r0.f312a = r3
            androidx.viewpager2.widget.ViewPager2 r1 = r0.f315d
            r1.b(r3)
            A5.g r3 = new A5.g
            r3.<init>(r0)
            r0.f313b = r3
            r2.t(r3)
            A5.h r3 = new A5.h
            r3.<init>(r0)
            r0.f314c = r3
            androidx.lifecycle.u r2 = r2.f302d
            r2.a(r3)
            return
        L34:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r9, int r10) {
            r8 = this;
            A5.i r9 = (A5.i) r9
            long r0 = r9.f33219e
            android.view.View r2 = r9.f33215a
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            int r3 = r2.getId()
            java.lang.Long r4 = r8.A(r3)
            F.u<java.lang.Integer> r5 = r8.f306h
            if (r4 == 0) goto L2a
            long r6 = r4.longValue()
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 == 0) goto L2a
            long r6 = r4.longValue()
            r8.C(r6)
            long r6 = r4.longValue()
            r5.j(r6)
        L2a:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.i(r0, r3)
            long r0 = r8.e(r10)
            F.u<androidx.fragment.app.o> r3 = r8.f304f
            int r4 = r3.c(r0)
            if (r4 < 0) goto L3e
            goto L50
        L3e:
            androidx.fragment.app.o r10 = r8.y(r10)
            F.u<androidx.fragment.app.o$n> r4 = r8.f305g
            java.lang.Object r4 = r4.b(r0)
            androidx.fragment.app.o$n r4 = (androidx.fragment.app.ComponentCallbacksC2867o.n) r4
            r10.setInitialSavedState(r4)
            r3.i(r0, r10)
        L50:
            java.util.WeakHashMap<android.view.View, x2.Q> r10 = p468x2.E.f82782a
            boolean r10 = r2.isAttachedToWindow()
            if (r10 == 0) goto L6f
            android.view.ViewParent r10 = r2.getParent()
            if (r10 != 0) goto L67
            A5.a r10 = new A5.a
            r10.<init>(r8, r2, r9)
            r2.addOnLayoutChangeListener(r10)
            goto L6f
        L67:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Design assumption violated."
            r8.<init>(r9)
            throw r8
        L6f:
            r8.z()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r1, int r2) {
            r0 = this;
            int r0 = A5.i.f327u
            android.widget.FrameLayout r0 = new android.widget.FrameLayout
            android.content.Context r1 = r1.getContext()
            r0.<init>(r1)
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r2 = -1
            r1.<init>(r2, r2)
            r0.setLayoutParams(r1)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = android.view.View.generateViewId()
            r0.setId(r1)
            r1 = 0
            r0.setSaveEnabled(r1)
            A5.i r1 = new A5.i
            r1.<init>(r0)
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void o(androidx.recyclerview.widget.RecyclerView r3) {
            r2 = this;
            A5.b$c r0 = r2.f307i
            r0.getClass()
            androidx.viewpager2.widget.ViewPager2 r3 = A5.b.c.a(r3)
            A5.f r1 = r0.f312a
            androidx.viewpager2.widget.a r3 = r3.f33964c
            java.util.ArrayList r3 = r3.f33991a
            r3.remove(r1)
            A5.g r3 = r0.f313b
            A5.b r1 = r0.f317f
            r1.v(r3)
            A5.h r3 = r0.f314c
            androidx.lifecycle.u r1 = r1.f302d
            r1.d(r3)
            r3 = 0
            r0.f315d = r3
            r2.f307i = r3
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final /* bridge */ /* synthetic */ boolean p(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            A5.i r1 = (A5.i) r1
            r0 = 1
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void q(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            A5.i r1 = (A5.i) r1
            r0.B(r1)
            r0.z()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(androidx.recyclerview.widget.RecyclerView.D r3) {
            r2 = this;
            A5.i r3 = (A5.i) r3
            android.view.View r3 = r3.f33215a
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            int r3 = r3.getId()
            java.lang.Long r3 = r2.A(r3)
            if (r3 == 0) goto L20
            long r0 = r3.longValue()
            r2.C(r0)
            F.u<java.lang.Integer> r2 = r2.f306h
            long r0 = r3.longValue()
            r2.j(r0)
        L20:
            return
    }

    public boolean x(long r3) {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L11
            int r2 = r2.d()
            long r0 = (long) r2
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 >= 0) goto L11
            r2 = 1
            return r2
        L11:
            r2 = 0
            return r2
    }

    public abstract androidx.fragment.app.ComponentCallbacksC2867o y(int r1);

    public final void z() {
            r8 = this;
            boolean r0 = r8.f309k
            if (r0 == 0) goto L88
            androidx.fragment.app.G r0 = r8.f303e
            boolean r0 = r0.Q()
            if (r0 == 0) goto Le
            goto L88
        Le:
            F.b r0 = new F.b
            r1 = 0
            r0.<init>(r1)
            r1 = 0
            r2 = r1
        L16:
            F.u<androidx.fragment.app.o> r3 = r8.f304f
            int r4 = r3.k()
            F.u<java.lang.Integer> r5 = r8.f306h
            if (r2 >= r4) goto L37
            long r3 = r3.h(r2)
            boolean r6 = r8.x(r3)
            if (r6 != 0) goto L34
            java.lang.Long r6 = java.lang.Long.valueOf(r3)
            r0.add(r6)
            r5.j(r3)
        L34:
            int r2 = r2 + 1
            goto L16
        L37:
            boolean r2 = r8.f308j
            if (r2 != 0) goto L6f
            r8.f309k = r1
        L3d:
            int r2 = r3.k()
            if (r1 >= r2) goto L6f
            long r6 = r3.h(r1)
            int r2 = r5.c(r6)
            if (r2 < 0) goto L4e
            goto L6c
        L4e:
            java.lang.Object r2 = r3.b(r6)
            androidx.fragment.app.o r2 = (androidx.fragment.app.ComponentCallbacksC2867o) r2
            if (r2 != 0) goto L57
            goto L65
        L57:
            android.view.View r2 = r2.getView()
            if (r2 != 0) goto L5e
            goto L65
        L5e:
            android.view.ViewParent r2 = r2.getParent()
            if (r2 == 0) goto L65
            goto L6c
        L65:
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            r0.add(r2)
        L6c:
            int r1 = r1 + 1
            goto L3d
        L6f:
            F.b$a r1 = new F.b$a
            r1.<init>(r0)
        L74:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L88
            java.lang.Object r0 = r1.next()
            java.lang.Long r0 = (java.lang.Long) r0
            long r2 = r0.longValue()
            r8.C(r2)
            goto L74
        L88:
            return
    }
}
