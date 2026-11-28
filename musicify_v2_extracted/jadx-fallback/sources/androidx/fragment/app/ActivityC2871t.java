package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC2871t extends p089e.i implements p215k2.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f31143b0 = 0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final androidx.fragment.app.C2874w f31144W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final androidx.lifecycle.D f31145X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f31146Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f31147Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f31148a0;

    /* JADX INFO: renamed from: androidx.fragment.app.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.fragment.app.AbstractC2876y<androidx.fragment.app.ActivityC2871t> implements p235l2.b, p235l2.c, p215k2.r, p215k2.s, androidx.lifecycle.g0, p089e.C, p152h.i, p218k5.e, androidx.fragment.app.K, p468x2.InterfaceC6764h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ActivityC2871t f31149e;

        public a(androidx.fragment.app.ActivityC2871t r1) {
                r0 = this;
                r0.f31149e = r1
                r0.<init>(r1)
                return
        }

        @Override // p215k2.s
        public final void D(androidx.fragment.app.E r1) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.D(r1)
                return
        }

        @Override // p235l2.b
        public final void F(p448w2.a<android.content.res.Configuration> r1) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.F(r1)
                return
        }

        @Override // p235l2.b
        public final void a(p448w2.a<android.content.res.Configuration> r1) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.a(r1)
                return
        }

        @Override // androidx.fragment.app.K
        public final void b(androidx.fragment.app.G r1, androidx.fragment.app.ComponentCallbacksC2867o r2) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.getClass()
                return
        }

        @Override // androidx.fragment.app.AbstractC2873v
        public final android.view.View c(int r1) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                android.view.View r0 = r0.findViewById(r1)
                return r0
        }

        @Override // p215k2.s
        public final void d(androidx.fragment.app.E r1) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.d(r1)
                return
        }

        @Override // p152h.i
        public final p152h.e e() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                e.i$e r0 = r0.f57012j
                return r0
        }

        @Override // androidx.fragment.app.AbstractC2873v
        public final boolean f() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                android.view.Window r0 = r0.getWindow()
                if (r0 == 0) goto L10
                android.view.View r0 = r0.peekDecorView()
                if (r0 == 0) goto L10
                r0 = 1
                return r0
            L10:
                r0 = 0
                return r0
        }

        @Override // androidx.fragment.app.AbstractC2876y
        public final void g(java.io.PrintWriter r3, java.lang.String[] r4) {
                r2 = this;
                androidx.fragment.app.t r2 = r2.f31149e
                java.lang.String r0 = "  "
                r1 = 0
                r2.dump(r0, r1, r3, r4)
                return
        }

        @Override // androidx.lifecycle.C
        public final androidx.lifecycle.AbstractC2922u getLifecycle() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                androidx.lifecycle.D r0 = r0.f31145X
                return r0
        }

        @Override // p218k5.e
        public final p218k5.c getSavedStateRegistry() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                k5.d r0 = r0.f57007d
                k5.c r0 = r0.f61877b
                return r0
        }

        @Override // androidx.lifecycle.g0
        public final androidx.lifecycle.f0 getViewModelStore() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }

        @Override // p235l2.c
        public final void h(androidx.fragment.app.C r1) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.h(r1)
                return
        }

        @Override // androidx.fragment.app.AbstractC2876y
        public final androidx.fragment.app.ActivityC2871t i() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                return r0
        }

        @Override // androidx.fragment.app.AbstractC2876y
        public final android.view.LayoutInflater j() {
                r1 = this;
                androidx.fragment.app.t r1 = r1.f31149e
                android.view.LayoutInflater r0 = r1.getLayoutInflater()
                android.view.LayoutInflater r1 = r0.cloneInContext(r1)
                return r1
        }

        @Override // androidx.fragment.app.AbstractC2876y
        public final boolean k(java.lang.String r5) {
                r4 = this;
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 33
                if (r0 >= r1) goto L10
                java.lang.String r1 = "android.permission.POST_NOTIFICATIONS"
                boolean r1 = android.text.TextUtils.equals(r1, r5)
                if (r1 == 0) goto L10
                r4 = 0
                return r4
            L10:
                r1 = 32
                androidx.fragment.app.t r4 = r4.f31149e
                if (r0 < r1) goto L1b
                boolean r4 = r4.shouldShowRequestPermissionRationale(r5)
                return r4
            L1b:
                r1 = 31
                if (r0 != r1) goto L49
                android.app.Application r0 = r4.getApplication()     // Catch: java.lang.Throwable -> L44
                android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L44
                java.lang.Class<android.content.pm.PackageManager> r1 = android.content.pm.PackageManager.class
                java.lang.String r2 = "shouldShowRequestPermissionRationale"
                java.lang.Class<java.lang.String> r3 = java.lang.String.class
                java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch: java.lang.Throwable -> L44
                java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L44
                java.lang.Object[] r2 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> L44
                java.lang.Object r0 = r1.invoke(r0, r2)     // Catch: java.lang.Throwable -> L44
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L44
                boolean r4 = r0.booleanValue()     // Catch: java.lang.Throwable -> L44
                goto L48
            L44:
                boolean r4 = r4.shouldShowRequestPermissionRationale(r5)
            L48:
                return r4
            L49:
                boolean r4 = r4.shouldShowRequestPermissionRationale(r5)
                return r4
        }

        @Override // androidx.fragment.app.AbstractC2876y
        public final void l() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.invalidateOptionsMenu()
                return
        }

        @Override // p089e.C
        public final p089e.y m0() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                e.y r0 = r0.m0()
                return r0
        }

        @Override // p468x2.InterfaceC6764h
        public final void n(androidx.fragment.app.G.c r1) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.n(r1)
                return
        }

        @Override // p215k2.r
        public final void q(androidx.fragment.app.D r1) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.q(r1)
                return
        }

        @Override // p215k2.r
        public final void s(androidx.fragment.app.D r1) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.s(r1)
                return
        }

        @Override // p235l2.c
        public final void y(androidx.fragment.app.C r1) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.y(r1)
                return
        }

        @Override // p468x2.InterfaceC6764h
        public final void z(androidx.fragment.app.G.c r1) {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f31149e
                r0.z(r1)
                return
        }
    }

    public ActivityC2871t() {
            r3 = this;
            r3.<init>()
            androidx.fragment.app.t$a r0 = new androidx.fragment.app.t$a
            r0.<init>(r3)
            androidx.fragment.app.w r1 = new androidx.fragment.app.w
            r1.<init>(r0)
            r3.f31144W = r1
            androidx.lifecycle.D r0 = new androidx.lifecycle.D
            r0.<init>(r3)
            r3.f31145X = r0
            r0 = 1
            r3.f31148a0 = r0
            k5.d r0 = r3.f57007d
            k5.c r0 = r0.f61877b
            androidx.fragment.app.p r1 = new androidx.fragment.app.p
            r1.<init>(r3)
            java.lang.String r2 = "android:support:lifecycle"
            r0.c(r2, r1)
            androidx.fragment.app.q r0 = new androidx.fragment.app.q
            r1 = 0
            r0.<init>(r3, r1)
            r3.F(r0)
            androidx.fragment.app.r r0 = new androidx.fragment.app.r
            r0.<init>(r3, r1)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<android.content.Intent>> r1 = r3.f57014x
            r1.add(r0)
            androidx.fragment.app.s r0 = new androidx.fragment.app.s
            r0.<init>(r3)
            r3.J(r0)
            return
    }

    public static boolean N(androidx.fragment.app.G r5, androidx.lifecycle.AbstractC2922u.b r6) {
            androidx.fragment.app.Q r5 = r5.f30883c
            java.util.List r5 = r5.f()
            java.util.Iterator r5 = r5.iterator()
            r0 = 0
        Lb:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L58
            java.lang.Object r1 = r5.next()
            androidx.fragment.app.o r1 = (androidx.fragment.app.ComponentCallbacksC2867o) r1
            if (r1 != 0) goto L1a
            goto Lb
        L1a:
            java.lang.Object r2 = r1.getHost()
            if (r2 == 0) goto L29
            androidx.fragment.app.G r2 = r1.getChildFragmentManager()
            boolean r2 = N(r2, r6)
            r0 = r0 | r2
        L29:
            androidx.fragment.app.Z r2 = r1.mViewLifecycleOwner
            r3 = 1
            if (r2 == 0) goto L45
            r2.b()
            androidx.lifecycle.D r2 = r2.f31025e
            androidx.lifecycle.u$b r2 = r2.f31431d
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r2 = r2.a(r4)
            if (r2 == 0) goto L45
            androidx.fragment.app.Z r0 = r1.mViewLifecycleOwner
            androidx.lifecycle.D r0 = r0.f31025e
            r0.i(r6)
            r0 = r3
        L45:
            androidx.lifecycle.D r2 = r1.mLifecycleRegistry
            androidx.lifecycle.u$b r2 = r2.f31431d
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r2 = r2.a(r4)
            if (r2 == 0) goto Lb
            androidx.lifecycle.D r0 = r1.mLifecycleRegistry
            r0.i(r6)
            r0 = r3
            goto Lb
        L58:
            return r0
    }

    public final androidx.fragment.app.H M() {
            r0 = this;
            androidx.fragment.app.w r0 = r0.f31144W
            androidx.fragment.app.t$a r0 = r0.f31157a
            androidx.fragment.app.H r0 = r0.f31162d
            return r0
    }

    @Override // android.app.Activity
    public final void dump(java.lang.String r3, java.io.FileDescriptor r4, java.io.PrintWriter r5, java.lang.String[] r6) {
            r2 = this;
            super.dump(r3, r4, r5, r6)
            if (r6 == 0) goto L4f
            int r0 = r6.length
            if (r0 != 0) goto L9
            goto L4f
        L9:
            r0 = 0
            r0 = r6[r0]
            int r1 = r0.hashCode()
            switch(r1) {
                case -645125871: goto L3f;
                case 100470631: goto L2f;
                case 472614934: goto L26;
                case 1159329357: goto L1d;
                case 1455016274: goto L14;
                default: goto L13;
            }
        L13:
            goto L4f
        L14:
            java.lang.String r1 = "--autofill"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4e
            goto L4f
        L1d:
            java.lang.String r1 = "--contentcapture"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4e
            goto L4f
        L26:
            java.lang.String r1 = "--list-dumpables"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L38
            goto L4f
        L2f:
            java.lang.String r1 = "--dump-dumpable"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L38
            goto L4f
        L38:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L4f
            goto L4e
        L3f:
            java.lang.String r1 = "--translation"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L48
            goto L4f
        L48:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L4f
        L4e:
            return
        L4f:
            r5.print(r3)
            java.lang.String r0 = "Local FragmentActivity "
            r5.print(r0)
            int r0 = java.lang.System.identityHashCode(r2)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r5.print(r0)
            java.lang.String r0 = " State:"
            r5.println(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            java.lang.String r1 = "  "
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.print(r0)
            java.lang.String r1 = "mCreated="
            r5.print(r1)
            boolean r1 = r2.f31146Y
            r5.print(r1)
            java.lang.String r1 = " mResumed="
            r5.print(r1)
            boolean r1 = r2.f31147Z
            r5.print(r1)
            java.lang.String r1 = " mStopped="
            r5.print(r1)
            boolean r1 = r2.f31148a0
            r5.print(r1)
            android.app.Application r1 = r2.getApplication()
            if (r1 == 0) goto La6
            androidx.loader.app.LoaderManagerImpl r1 = androidx.loader.app.a.a(r2)
            r1.b(r0, r4, r5, r6)
        La6:
            androidx.fragment.app.w r2 = r2.f31144W
            androidx.fragment.app.t$a r2 = r2.f31157a
            androidx.fragment.app.H r2 = r2.f31162d
            r2.v(r3, r4, r5, r6)
            return
    }

    @Override // p089e.i, android.app.Activity
    public void onActivityResult(int r2, int r3, android.content.Intent r4) {
            r1 = this;
            androidx.fragment.app.w r0 = r1.f31144W
            r0.a()
            super.onActivityResult(r2, r3, r4)
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            androidx.lifecycle.D r2 = r1.f31145X
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
            r2.g(r0)
            androidx.fragment.app.w r1 = r1.f31144W
            androidx.fragment.app.t$a r1 = r1.f31157a
            androidx.fragment.app.H r1 = r1.f31162d
            r2 = 0
            r1.f30872G = r2
            r1.f30873H = r2
            androidx.fragment.app.J r0 = r1.f30879N
            r0.f30944f = r2
            r2 = 1
            r1.u(r2)
            return
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final android.view.View onCreateView(android.view.View r2, java.lang.String r3, android.content.Context r4, android.util.AttributeSet r5) {
            r1 = this;
            androidx.fragment.app.w r0 = r1.f31144W
            androidx.fragment.app.t$a r0 = r0.f31157a
            androidx.fragment.app.H r0 = r0.f31162d
            androidx.fragment.app.z r0 = r0.f30886f
            android.view.View r0 = r0.onCreateView(r2, r3, r4, r5)
            if (r0 != 0) goto L13
            android.view.View r1 = super.onCreateView(r2, r3, r4, r5)
            return r1
        L13:
            return r0
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public android.view.View onCreateView(java.lang.String r3, android.content.Context r4, android.util.AttributeSet r5) {
            r2 = this;
            androidx.fragment.app.w r0 = r2.f31144W
            androidx.fragment.app.t$a r0 = r0.f31157a
            androidx.fragment.app.H r0 = r0.f31162d
            androidx.fragment.app.z r0 = r0.f30886f
            r1 = 0
            android.view.View r0 = r0.onCreateView(r1, r3, r4, r5)
            if (r0 != 0) goto L14
            android.view.View r2 = super.onCreateView(r3, r4, r5)
            return r2
        L14:
            return r0
    }

    @Override // android.app.Activity
    public void onDestroy() {
            r1 = this;
            super.onDestroy()
            androidx.fragment.app.w r0 = r1.f31144W
            androidx.fragment.app.t$a r0 = r0.f31157a
            androidx.fragment.app.H r0 = r0.f31162d
            r0.l()
            androidx.lifecycle.D r1 = r1.f31145X
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
            r1.g(r0)
            return
    }

    @Override // p089e.i, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int r2, android.view.MenuItem r3) {
            r1 = this;
            boolean r0 = super.onMenuItemSelected(r2, r3)
            if (r0 == 0) goto L8
            r1 = 1
            return r1
        L8:
            r0 = 6
            if (r2 != r0) goto L16
            androidx.fragment.app.w r1 = r1.f31144W
            androidx.fragment.app.t$a r1 = r1.f31157a
            androidx.fragment.app.H r1 = r1.f31162d
            boolean r1 = r1.j(r3)
            return r1
        L16:
            r1 = 0
            return r1
    }

    @Override // android.app.Activity
    public void onPause() {
            r2 = this;
            super.onPause()
            r0 = 0
            r2.f31147Z = r0
            androidx.fragment.app.w r0 = r2.f31144W
            androidx.fragment.app.t$a r0 = r0.f31157a
            r1 = 5
            androidx.fragment.app.H r0 = r0.f31162d
            r0.u(r1)
            androidx.lifecycle.D r2 = r2.f31145X
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_PAUSE
            r2.g(r0)
            return
    }

    @Override // android.app.Activity
    public void onPostResume() {
            r2 = this;
            super.onPostResume()
            androidx.lifecycle.D r0 = r2.f31145X
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME
            r0.g(r1)
            androidx.fragment.app.w r2 = r2.f31144W
            androidx.fragment.app.t$a r2 = r2.f31157a
            androidx.fragment.app.H r2 = r2.f31162d
            r0 = 0
            r2.f30872G = r0
            r2.f30873H = r0
            androidx.fragment.app.J r1 = r2.f30879N
            r1.f30944f = r0
            r0 = 7
            r2.u(r0)
            return
    }

    @Override // p089e.i, android.app.Activity
    public final void onRequestPermissionsResult(int r2, java.lang.String[] r3, int[] r4) {
            r1 = this;
            androidx.fragment.app.w r0 = r1.f31144W
            r0.a()
            super.onRequestPermissionsResult(r2, r3, r4)
            return
    }

    @Override // android.app.Activity
    public void onResume() {
            r2 = this;
            androidx.fragment.app.w r0 = r2.f31144W
            r0.a()
            super.onResume()
            r1 = 1
            r2.f31147Z = r1
            androidx.fragment.app.t$a r2 = r0.f31157a
            androidx.fragment.app.H r2 = r2.f31162d
            r2.y(r1)
            return
    }

    @Override // android.app.Activity
    public void onStart() {
            r5 = this;
            androidx.fragment.app.w r0 = r5.f31144W
            r0.a()
            super.onStart()
            r1 = 0
            r5.f31148a0 = r1
            boolean r2 = r5.f31146Y
            r3 = 1
            androidx.fragment.app.t$a r0 = r0.f31157a
            if (r2 != 0) goto L22
            r5.f31146Y = r3
            androidx.fragment.app.H r2 = r0.f31162d
            r2.f30872G = r1
            r2.f30873H = r1
            androidx.fragment.app.J r4 = r2.f30879N
            r4.f30944f = r1
            r4 = 4
            r2.u(r4)
        L22:
            androidx.fragment.app.H r2 = r0.f31162d
            r2.y(r3)
            androidx.lifecycle.D r5 = r5.f31145X
            androidx.lifecycle.u$a r2 = androidx.lifecycle.AbstractC2922u.a.ON_START
            r5.g(r2)
            androidx.fragment.app.H r5 = r0.f31162d
            r5.f30872G = r1
            r5.f30873H = r1
            androidx.fragment.app.J r0 = r5.f30879N
            r0.f30944f = r1
            r0 = 5
            r5.u(r0)
            return
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
            r0 = this;
            androidx.fragment.app.w r0 = r0.f31144W
            r0.a()
            return
    }

    @Override // android.app.Activity
    public void onStop() {
            r3 = this;
            super.onStop()
            r0 = 1
            r3.f31148a0 = r0
        L6:
            androidx.fragment.app.H r1 = r3.M()
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.CREATED
            boolean r1 = N(r1, r2)
            if (r1 != 0) goto L6
            androidx.fragment.app.w r1 = r3.f31144W
            androidx.fragment.app.t$a r1 = r1.f31157a
            androidx.fragment.app.H r1 = r1.f31162d
            r1.f30873H = r0
            androidx.fragment.app.J r2 = r1.f30879N
            r2.f30944f = r0
            r0 = 4
            r1.u(r0)
            androidx.lifecycle.D r3 = r3.f31145X
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_STOP
            r3.g(r0)
            return
    }
}
