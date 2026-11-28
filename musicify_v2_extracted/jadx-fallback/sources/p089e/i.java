package p089e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\u00022\u00020\t2\u00020\n2\u00020\u00022\u00020\u000b2\u00020\f2\u00020\u00022\u00020\r2\u00020\u0002:\u0003\u0015\u0016\u0017B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Le/i;", "Lk2/f;", "", "Landroidx/lifecycle/C;", "Landroidx/lifecycle/g0;", "Landroidx/lifecycle/q;", "Lk5/e;", "Le/C;", "Lh/i;", "Ll2/b;", "Ll2/c;", "Lk2/r;", "Lk2/s;", "Lx2/h;", "<init>", "()V", "Landroid/view/View;", "view", "", "setContentView", "(Landroid/view/View;)V", "b", "c", "d", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class i extends p215k2.f implements androidx.lifecycle.g0, androidx.lifecycle.InterfaceC2919q, p218k5.e, p089e.C, p152h.i, p235l2.b, p235l2.c, p215k2.r, p215k2.s, p468x2.InterfaceC6764h {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ int f56998V = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<p448w2.a<p215k2.u>> f56999H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<java.lang.Runnable> f57000L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f57001M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f57002Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p020ai.t f57003T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p020ai.t f57004U;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p131g.a f57005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p468x2.C6766j f57006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p218k5.d f57007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.lifecycle.f0 f57008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e.i.d f57009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p020ai.t f57010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f57011h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e.i.e f57012j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<p448w2.a<android.content.res.Configuration>> f57013k;
    public final java.util.concurrent.CopyOnWriteArrayList<p448w2.a<java.lang.Integer>> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<p448w2.a<android.content.Intent>> f57014x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<p448w2.a<p215k2.h>> f57015y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f57016a;

        public a(p089e.i r1) {
                r0 = this;
                r0.<init>()
                r0.f57016a = r1
                return
        }

        @Override // androidx.lifecycle.A
        public final void i(androidx.lifecycle.C r1, androidx.lifecycle.AbstractC2922u.a r2) {
                r0 = this;
                int r1 = p089e.i.f56998V
                e.i r1 = r0.f57016a
                androidx.lifecycle.f0 r2 = r1.f57008e
                if (r2 != 0) goto L1f
                java.lang.Object r2 = r1.getLastNonConfigurationInstance()
                e.i$c r2 = (e.i.c) r2
                if (r2 == 0) goto L14
                androidx.lifecycle.f0 r2 = r2.f57017a
                r1.f57008e = r2
            L14:
                androidx.lifecycle.f0 r2 = r1.f57008e
                if (r2 != 0) goto L1f
                androidx.lifecycle.f0 r2 = new androidx.lifecycle.f0
                r2.<init>()
                r1.f57008e = r2
            L1f:
                androidx.lifecycle.D r1 = r1.f61764a
                r1.d(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static android.window.OnBackInvokedDispatcher a(android.app.Activity r1) {
                android.window.OnBackInvokedDispatcher r1 = r1.getOnBackInvokedDispatcher()
                java.lang.String r0 = "activity.getOnBackInvokedDispatcher()"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.lifecycle.f0 f57017a;

        public c() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d implements java.util.concurrent.Executor, android.view.ViewTreeObserver.OnDrawListener, java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f57018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Runnable f57019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f57020c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p089e.i f57021d;

        public d(p089e.i r5) {
                r4 = this;
                r4.<init>()
                r4.f57021d = r5
                long r0 = android.os.SystemClock.uptimeMillis()
                r5 = 10000(0x2710, float:1.4013E-41)
                long r2 = (long) r5
                long r0 = r0 + r2
                r4.f57018a = r0
                return
        }

        public final void a(android.view.View r2) {
                r1 = this;
                boolean r0 = r1.f57020c
                if (r0 != 0) goto Le
                r0 = 1
                r1.f57020c = r0
                android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
                r2.addOnDrawListener(r1)
            Le:
                return
        }

        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable r3) {
                r2 = this;
                java.lang.String r0 = "runnable"
                kotlin.jvm.internal.l.g(r3, r0)
                r2.f57019b = r3
                e.i r3 = r2.f57021d
                android.view.Window r3 = r3.getWindow()
                android.view.View r3 = r3.getDecorView()
                java.lang.String r0 = "window.decorView"
                kotlin.jvm.internal.l.f(r3, r0)
                boolean r0 = r2.f57020c
                if (r0 == 0) goto L30
                android.os.Looper r2 = android.os.Looper.myLooper()
                android.os.Looper r0 = android.os.Looper.getMainLooper()
                boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
                if (r2 == 0) goto L2c
                r3.invalidate()
                return
            L2c:
                r3.postInvalidate()
                return
            L30:
                M5.I r0 = new M5.I
                r1 = 2
                r0.<init>(r2, r1)
                r3.postOnAnimation(r0)
                return
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
                r6 = this;
                java.lang.Runnable r0 = r6.f57019b
                r1 = 0
                if (r0 == 0) goto L30
                r0.run()
                r0 = 0
                r6.f57019b = r0
                e.i r0 = r6.f57021d
                ai.t r0 = r0.f57010g
                java.lang.Object r0 = r0.getValue()
                e.s r0 = (p089e.s) r0
                java.lang.Object r2 = r0.f57036a
                monitor-enter(r2)
                boolean r0 = r0.f57037b     // Catch: java.lang.Throwable -> L2d
                monitor-exit(r2)
                if (r0 == 0) goto L49
                r6.f57020c = r1
                e.i r0 = r6.f57021d
                android.view.Window r0 = r0.getWindow()
                android.view.View r0 = r0.getDecorView()
                r0.post(r6)
                return
            L2d:
                r6 = move-exception
                monitor-exit(r2)
                throw r6
            L30:
                long r2 = android.os.SystemClock.uptimeMillis()
                long r4 = r6.f57018a
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 <= 0) goto L49
                r6.f57020c = r1
                e.i r0 = r6.f57021d
                android.view.Window r0 = r0.getWindow()
                android.view.View r0 = r0.getDecorView()
                r0.post(r6)
            L49:
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                e.i r0 = r1.f57021d
                android.view.Window r0 = r0.getWindow()
                android.view.View r0 = r0.getDecorView()
                android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                r0.removeOnDrawListener(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p152h.e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p089e.i f57022h;

        public e(p089e.i r1) {
                r0 = this;
                r0.f57022h = r1
                r0.<init>()
                return
        }

        @Override // p152h.e
        public final void b(int r10, p171i.a r11, java.lang.Object r12, k2.d.a r13) {
                r9 = this;
                java.lang.String r0 = "contract"
                kotlin.jvm.internal.l.g(r11, r0)
                e.i r1 = r9.f57022h
                i.a$a r0 = r11.b(r1, r12)
                if (r0 == 0) goto L1f
                android.os.Handler r11 = new android.os.Handler
                android.os.Looper r12 = android.os.Looper.getMainLooper()
                r11.<init>(r12)
                e.j r12 = new e.j
                r12.<init>(r9, r10, r0)
                r11.post(r12)
                return
            L1f:
                android.content.Intent r11 = r11.a(r1, r12)
                android.os.Bundle r12 = r11.getExtras()
                if (r12 == 0) goto L3d
                android.os.Bundle r12 = r11.getExtras()
                kotlin.jvm.internal.l.d(r12)
                java.lang.ClassLoader r12 = r12.getClassLoader()
                if (r12 != 0) goto L3d
                java.lang.ClassLoader r12 = r1.getClassLoader()
                r11.setExtrasClassLoader(r12)
            L3d:
                java.lang.String r12 = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE"
                boolean r0 = r11.hasExtra(r12)
                if (r0 == 0) goto L4e
                android.os.Bundle r13 = r11.getBundleExtra(r12)
                r11.removeExtra(r12)
            L4c:
                r8 = r13
                goto L59
            L4e:
                if (r13 == 0) goto L57
                android.app.ActivityOptions r12 = r13.f61762a
                android.os.Bundle r13 = r12.toBundle()
                goto L4c
            L57:
                r13 = 0
                goto L4c
            L59:
                java.lang.String r12 = r11.getAction()
                java.lang.String r13 = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS"
                boolean r12 = r13.equals(r12)
                if (r12 == 0) goto Le7
                java.lang.String r9 = "androidx.activity.result.contract.extra.PERMISSIONS"
                java.lang.String[] r9 = r11.getStringArrayExtra(r9)
                r11 = 0
                if (r9 != 0) goto L70
                java.lang.String[] r9 = new java.lang.String[r11]
            L70:
                java.util.HashSet r12 = new java.util.HashSet
                r12.<init>()
                r13 = r11
            L76:
                int r0 = r9.length
                if (r13 >= r0) goto Lb2
                r0 = r9[r13]
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L9b
                int r0 = android.os.Build.VERSION.SDK_INT
                r2 = 33
                if (r0 >= r2) goto L98
                r0 = r9[r13]
                java.lang.String r2 = "android.permission.POST_NOTIFICATIONS"
                boolean r0 = android.text.TextUtils.equals(r0, r2)
                if (r0 == 0) goto L98
                java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
                r12.add(r0)
            L98:
                int r13 = r13 + 1
                goto L76
            L9b:
                java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                java.lang.String r12 = "Permission request for permissions "
                r11.<init>(r12)
                java.lang.String r9 = java.util.Arrays.toString(r9)
                java.lang.String r12 = " must not contain null or empty values"
                java.lang.String r9 = J3.B.a(r11, r9, r12)
                r10.<init>(r9)
                throw r10
            Lb2:
                int r13 = r12.size()
                if (r13 <= 0) goto Lbd
                int r0 = r9.length
                int r0 = r0 - r13
                java.lang.String[] r0 = new java.lang.String[r0]
                goto Lbe
            Lbd:
                r0 = r9
            Lbe:
                if (r13 <= 0) goto Ldc
                int r2 = r9.length
                if (r13 != r2) goto Lc4
                goto L122
            Lc4:
                r13 = r11
            Lc5:
                int r2 = r9.length
                if (r11 >= r2) goto Ldc
                java.lang.Integer r2 = java.lang.Integer.valueOf(r11)
                boolean r2 = r12.contains(r2)
                if (r2 != 0) goto Ld9
                int r2 = r13 + 1
                r3 = r9[r11]
                r0[r13] = r3
                r13 = r2
            Ld9:
                int r11 = r11 + 1
                goto Lc5
            Ldc:
                boolean r11 = r1 instanceof p215k2.a
                if (r11 == 0) goto Le3
                r11 = r1
                k2.a r11 = (p215k2.a) r11
            Le3:
                r1.requestPermissions(r9, r10)
                return
            Le7:
                java.lang.String r12 = r11.getAction()
                java.lang.String r13 = "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"
                boolean r12 = r13.equals(r12)
                if (r12 == 0) goto L123
                java.lang.String r12 = "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST"
                android.os.Parcelable r11 = r11.getParcelableExtra(r12)
                h.j r11 = (p152h.j) r11
                kotlin.jvm.internal.l.d(r11)     // Catch: android.content.IntentSender.SendIntentException -> L10e
                android.content.IntentSender r2 = r11.f58969a     // Catch: android.content.IntentSender.SendIntentException -> L10e
                android.content.Intent r4 = r11.f58970b     // Catch: android.content.IntentSender.SendIntentException -> L10e
                int r5 = r11.f58971c     // Catch: android.content.IntentSender.SendIntentException -> L10e
                int r6 = r11.f58972d     // Catch: android.content.IntentSender.SendIntentException -> L10e
                r7 = 0
                r3 = r10
                r1.startIntentSenderForResult(r2, r3, r4, r5, r6, r7, r8)     // Catch: android.content.IntentSender.SendIntentException -> L10c
                return
            L10c:
                r0 = move-exception
                goto L110
            L10e:
                r0 = move-exception
                r3 = r10
            L110:
                r10 = r0
                android.os.Handler r11 = new android.os.Handler
                android.os.Looper r12 = android.os.Looper.getMainLooper()
                r11.<init>(r12)
                e.k r12 = new e.k
                r12.<init>(r9, r3, r10)
                r11.post(r12)
            L122:
                return
            L123:
                r3 = r10
                r1.startActivityForResult(r11, r3, r8)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.W> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f57023a;

        public f(p089e.i r1) {
                r0 = this;
                r0.f57023a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.W invoke() {
                r3 = this;
                androidx.lifecycle.W r0 = new androidx.lifecycle.W
                e.i r3 = r3.f57023a
                android.app.Application r1 = r3.getApplication()
                android.content.Intent r2 = r3.getIntent()
                if (r2 == 0) goto L17
                android.content.Intent r2 = r3.getIntent()
                android.os.Bundle r2 = r2.getExtras()
                goto L18
            L17:
                r2 = 0
            L18:
                r0.<init>(r1, r3, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p089e.s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f57024a;

        public g(p089e.i r1) {
                r0 = this;
                r0.f57024a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p089e.s invoke() {
                r2 = this;
                e.s r0 = new e.s
                e.i r2 = r2.f57024a
                e.l r1 = new e.l
                r1.<init>(r2)
                e.i$d r2 = r2.f57009f
                r0.<init>(r2, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p089e.y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f57025a;

        public h(p089e.i r1) {
                r0 = this;
                r0.f57025a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p089e.y invoke() {
                r4 = this;
                e.y r0 = new e.y
                bb.h r1 = new bb.h
                e.i r4 = r4.f57025a
                r2 = 1
                r1.<init>(r4, r2)
                r0.<init>(r1)
                int r1 = android.os.Build.VERSION.SDK_INT
                r2 = 33
                if (r1 < r2) goto L40
                android.os.Looper r1 = android.os.Looper.myLooper()
                android.os.Looper r2 = android.os.Looper.getMainLooper()
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L34
                android.os.Handler r1 = new android.os.Handler
                android.os.Looper r2 = android.os.Looper.getMainLooper()
                r1.<init>(r2)
                J4.g1 r2 = new J4.g1
                r3 = 2
                r2.<init>(r4, r3, r0)
                r1.post(r2)
                return r0
            L34:
                int r1 = p089e.i.f56998V
                e.h r1 = new e.h
                r1.<init>(r0, r4)
                androidx.lifecycle.D r4 = r4.f61764a
                r4.a(r1)
            L40:
                return r0
        }
    }

    public i() {
            r4 = this;
            r4.<init>()
            g.a r0 = new g.a
            r0.<init>()
            r4.f57005b = r0
            x2.j r0 = new x2.j
            A3.b r1 = new A3.b
            r2 = 7
            r1.<init>(r4, r2)
            r0.<init>(r1)
            r4.f57006c = r0
            m5.b r0 = new m5.b
            I.x0 r1 = new I.x0
            r2 = 9
            r1.<init>(r4, r2)
            r0.<init>(r4, r1)
            k5.d r1 = new k5.d
            r1.<init>(r0)
            r4.f57007d = r1
            e.i$d r2 = new e.i$d
            r2.<init>(r4)
            r4.f57009f = r2
            e.i$g r2 = new e.i$g
            r2.<init>(r4)
            ai.t r2 = p020ai.l.b(r2)
            r4.f57010g = r2
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r2.<init>()
            r4.f57011h = r2
            e.i$e r2 = new e.i$e
            r2.<init>(r4)
            r4.f57012j = r2
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>()
            r4.f57013k = r2
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>()
            r4.l = r2
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>()
            r4.f57014x = r2
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>()
            r4.f57015y = r2
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>()
            r4.f56999H = r2
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>()
            r4.f57000L = r2
            androidx.lifecycle.D r2 = r4.f61764a
            if (r2 == 0) goto Lc5
            e.d r3 = new e.d
            r3.<init>(r4)
            r2.a(r3)
            androidx.lifecycle.D r2 = r4.f61764a
            e.e r3 = new e.e
            r3.<init>(r4)
            r2.a(r3)
            androidx.lifecycle.D r2 = r4.f61764a
            e.i$a r3 = new e.i$a
            r3.<init>(r4)
            r2.a(r3)
            r0.a()
            androidx.lifecycle.U.b(r4)
            e.f r0 = new e.f
            r0.<init>(r4)
            k5.c r1 = r1.f61877b
            java.lang.String r2 = "android:support:activity-result"
            r1.c(r2, r0)
            e.g r0 = new e.g
            r0.<init>(r4)
            r4.J(r0)
            e.i$f r0 = new e.i$f
            r0.<init>(r4)
            ai.t r0 = p020ai.l.b(r0)
            r4.f57003T = r0
            e.i$h r0 = new e.i$h
            r0.<init>(r4)
            ai.t r0 = p020ai.l.b(r0)
            r4.f57004U = r0
            return
        Lc5:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization."
            r4.<init>(r0)
            throw r4
    }

    public static final /* synthetic */ void I(p089e.i r0) {
            super.onBackPressed()
            return
    }

    @Override // p215k2.s
    public final void D(androidx.fragment.app.E r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<k2.u>> r1 = r1.f56999H
            r1.add(r2)
            return
    }

    @Override // p235l2.b
    public final void F(p448w2.a<android.content.res.Configuration> r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<android.content.res.Configuration>> r1 = r1.f57013k
            r1.add(r2)
            return
    }

    public final void J(p131g.b r2) {
            r1 = this;
            g.a r1 = r1.f57005b
            r1.getClass()
            e.i r0 = r1.f58384b
            if (r0 == 0) goto Lc
            r2.a(r0)
        Lc:
            java.util.concurrent.CopyOnWriteArraySet r1 = r1.f58383a
            r1.add(r2)
            return
    }

    public final void K() {
            r2 = this;
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window.decorView"
            kotlin.jvm.internal.l.f(r0, r1)
            Jc.a.e(r0, r2)
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            kotlin.jvm.internal.l.f(r0, r1)
            D1.v.k(r0, r2)
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            kotlin.jvm.internal.l.f(r0, r1)
            W.K.h(r0, r2)
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            kotlin.jvm.internal.l.f(r0, r1)
            Ei.N.h(r0, r2)
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 2131364165(0x7f0a0945, float:1.834816E38)
            r0.setTag(r1, r2)
            return
    }

    public final <I, O> p152h.c<I> L(p171i.a<I, O> r4, p152h.b<O> r5) {
            r3 = this;
            e.i$e r0 = r3.f57012j
            java.lang.String r1 = "registry"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "activity_rq#"
            r1.<init>(r2)
            java.util.concurrent.atomic.AtomicInteger r2 = r3.f57011h
            int r2 = r2.getAndIncrement()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            h.g r3 = r0.c(r1, r3, r4, r5)
            return r3
    }

    @Override // p235l2.b
    public final void a(p448w2.a<android.content.res.Configuration> r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<android.content.res.Configuration>> r1 = r1.f57013k
            r1.remove(r2)
            return
    }

    @Override // android.app.Activity
    public void addContentView(android.view.View r3, android.view.ViewGroup.LayoutParams r4) {
            r2 = this;
            r2.K()
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window.decorView"
            kotlin.jvm.internal.l.f(r0, r1)
            e.i$d r1 = r2.f57009f
            r1.a(r0)
            super.addContentView(r3, r4)
            return
    }

    @Override // p215k2.s
    public final void d(androidx.fragment.app.E r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<k2.u>> r1 = r1.f56999H
            r1.remove(r2)
            return
    }

    @Override // p152h.i
    public final p152h.e e() {
            r0 = this;
            e.i$e r0 = r0.f57012j
            return r0
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public final p374s3.a getDefaultViewModelCreationExtras() {
            r6 = this;
            s3.d r0 = new s3.d
            r1 = 0
            r0.<init>(r1)
            android.app.Application r2 = r6.getApplication()
            java.util.LinkedHashMap r3 = r0.f75176a
            if (r2 == 0) goto L1c
            androidx.lifecycle.e0$a$a r2 = androidx.lifecycle.e0.a.f31553d
            android.app.Application r4 = r6.getApplication()
            java.lang.String r5 = "application"
            kotlin.jvm.internal.l.f(r4, r5)
            r3.put(r2, r4)
        L1c:
            androidx.lifecycle.U$b r2 = androidx.lifecycle.U.f31500a
            r3.put(r2, r6)
            androidx.lifecycle.U$c r2 = androidx.lifecycle.U.f31501b
            r3.put(r2, r6)
            android.content.Intent r6 = r6.getIntent()
            if (r6 == 0) goto L30
            android.os.Bundle r1 = r6.getExtras()
        L30:
            if (r1 == 0) goto L37
            androidx.lifecycle.U$d r6 = androidx.lifecycle.U.f31502c
            r3.put(r6, r1)
        L37:
            return r0
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public final androidx.lifecycle.e0.c getDefaultViewModelProviderFactory() {
            r0 = this;
            ai.t r0 = r0.f57003T
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.e0$c r0 = (androidx.lifecycle.e0.c) r0
            return r0
    }

    @Override // p215k2.f, androidx.lifecycle.C
    public final androidx.lifecycle.AbstractC2922u getLifecycle() {
            r0 = this;
            androidx.lifecycle.D r0 = r0.f61764a
            return r0
    }

    @Override // p218k5.e
    public final p218k5.c getSavedStateRegistry() {
            r0 = this;
            k5.d r0 = r0.f57007d
            k5.c r0 = r0.f61877b
            return r0
    }

    @Override // androidx.lifecycle.g0
    public final androidx.lifecycle.f0 getViewModelStore() {
            r1 = this;
            android.app.Application r0 = r1.getApplication()
            if (r0 == 0) goto L27
            androidx.lifecycle.f0 r0 = r1.f57008e
            if (r0 != 0) goto L21
            java.lang.Object r0 = r1.getLastNonConfigurationInstance()
            e.i$c r0 = (e.i.c) r0
            if (r0 == 0) goto L16
            androidx.lifecycle.f0 r0 = r0.f57017a
            r1.f57008e = r0
        L16:
            androidx.lifecycle.f0 r0 = r1.f57008e
            if (r0 != 0) goto L21
            androidx.lifecycle.f0 r0 = new androidx.lifecycle.f0
            r0.<init>()
            r1.f57008e = r0
        L21:
            androidx.lifecycle.f0 r1 = r1.f57008e
            kotlin.jvm.internal.l.d(r1)
            return r1
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call."
            r1.<init>(r0)
            throw r1
    }

    @Override // p235l2.c
    public final void h(androidx.fragment.app.C r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<java.lang.Integer>> r1 = r1.l
            r1.remove(r2)
            return
    }

    @Override // p089e.C
    public final p089e.y m0() {
            r0 = this;
            ai.t r0 = r0.f57004U
            java.lang.Object r0 = r0.getValue()
            e.y r0 = (p089e.y) r0
            return r0
    }

    @Override // p468x2.InterfaceC6764h
    public final void n(androidx.fragment.app.G.c r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            x2.j r1 = r1.f57006c
            r1.a(r2)
            return
    }

    @Override // android.app.Activity
    @p020ai.InterfaceC2824d
    public void onActivityResult(int r2, int r3, android.content.Intent r4) {
            r1 = this;
            e.i$e r0 = r1.f57012j
            boolean r0 = r0.a(r2, r3, r4)
            if (r0 != 0) goto Lb
            super.onActivityResult(r2, r3, r4)
        Lb:
            return
    }

    @Override // android.app.Activity
    @p020ai.InterfaceC2824d
    public final void onBackPressed() {
            r0 = this;
            e.y r0 = r0.m0()
            r0.d()
            return
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration r2) {
            r1 = this;
            java.lang.String r0 = "newConfig"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onConfigurationChanged(r2)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<android.content.res.Configuration>> r1 = r1.f57013k
            java.util.Iterator r1 = r1.iterator()
        Le:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r1.next()
            w2.a r0 = (p448w2.a) r0
            r0.accept(r2)
            goto Le
        L1e:
            return
    }

    @Override // p215k2.f, android.app.Activity
    public void onCreate(android.os.Bundle r3) {
            r2 = this;
            k5.d r0 = r2.f57007d
            r0.a(r3)
            g.a r0 = r2.f57005b
            r0.getClass()
            r0.f58384b = r2
            java.util.concurrent.CopyOnWriteArraySet r0 = r0.f58383a
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            g.b r1 = (p131g.b) r1
            r1.a(r2)
            goto L12
        L22:
            super.onCreate(r3)
            int r3 = androidx.lifecycle.Q.f31493a
            androidx.lifecycle.Q.a.b(r2)
            return
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int r2, android.view.Menu r3) {
            r1 = this;
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r2 != 0) goto L26
            super.onCreatePanelMenu(r2, r3)
            android.view.MenuInflater r2 = r1.getMenuInflater()
            x2.j r1 = r1.f57006c
            java.util.concurrent.CopyOnWriteArrayList<x2.k> r1 = r1.f82868b
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r1.next()
            x2.k r0 = (p468x2.InterfaceC6767k) r0
            r0.d(r3, r2)
            goto L16
        L26:
            r1 = 1
            return r1
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int r3, android.view.MenuItem r4) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = super.onMenuItemSelected(r3, r4)
            r1 = 1
            if (r0 == 0) goto Ld
            return r1
        Ld:
            r0 = 0
            if (r3 != 0) goto L2b
            x2.j r2 = r2.f57006c
            java.util.concurrent.CopyOnWriteArrayList<x2.k> r2 = r2.f82868b
            java.util.Iterator r2 = r2.iterator()
        L18:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r2.next()
            x2.k r3 = (p468x2.InterfaceC6767k) r3
            boolean r3 = r3.c(r4)
            if (r3 == 0) goto L18
            return r1
        L2b:
            return r0
    }

    @Override // android.app.Activity
    @p020ai.InterfaceC2824d
    public final void onMultiWindowModeChanged(boolean r3) {
            r2 = this;
            boolean r0 = r2.f57001M
            if (r0 == 0) goto L5
            goto L20
        L5:
            java.util.concurrent.CopyOnWriteArrayList<w2.a<k2.h>> r2 = r2.f57015y
            java.util.Iterator r2 = r2.iterator()
        Lb:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L20
            java.lang.Object r0 = r2.next()
            w2.a r0 = (p448w2.a) r0
            k2.h r1 = new k2.h
            r1.<init>(r3)
            r0.accept(r1)
            goto Lb
        L20:
            return
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean r2, android.content.res.Configuration r3) {
            r1 = this;
            java.lang.String r0 = "newConfig"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 1
            r1.f57001M = r0
            r0 = 0
            super.onMultiWindowModeChanged(r2, r3)     // Catch: java.lang.Throwable -> L2a
            r1.f57001M = r0
            java.util.concurrent.CopyOnWriteArrayList<w2.a<k2.h>> r1 = r1.f57015y
            java.util.Iterator r1 = r1.iterator()
        L14:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L29
            java.lang.Object r3 = r1.next()
            w2.a r3 = (p448w2.a) r3
            k2.h r0 = new k2.h
            r0.<init>(r2)
            r3.accept(r0)
            goto L14
        L29:
            return
        L2a:
            r2 = move-exception
            r1.f57001M = r0
            throw r2
    }

    @Override // android.app.Activity
    public void onNewIntent(android.content.Intent r2) {
            r1 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onNewIntent(r2)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<android.content.Intent>> r1 = r1.f57014x
            java.util.Iterator r1 = r1.iterator()
        Le:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r1.next()
            w2.a r0 = (p448w2.a) r0
            r0.accept(r2)
            goto Le
        L1e:
            return
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int r3, android.view.Menu r4) {
            r2 = this;
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.l.g(r4, r0)
            x2.j r0 = r2.f57006c
            java.util.concurrent.CopyOnWriteArrayList<x2.k> r0 = r0.f82868b
            java.util.Iterator r0 = r0.iterator()
        Ld:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1d
            java.lang.Object r1 = r0.next()
            x2.k r1 = (p468x2.InterfaceC6767k) r1
            r1.a(r4)
            goto Ld
        L1d:
            super.onPanelClosed(r3, r4)
            return
    }

    @Override // android.app.Activity
    @p020ai.InterfaceC2824d
    public final void onPictureInPictureModeChanged(boolean r3) {
            r2 = this;
            boolean r0 = r2.f57002Q
            if (r0 == 0) goto L5
            goto L20
        L5:
            java.util.concurrent.CopyOnWriteArrayList<w2.a<k2.u>> r2 = r2.f56999H
            java.util.Iterator r2 = r2.iterator()
        Lb:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L20
            java.lang.Object r0 = r2.next()
            w2.a r0 = (p448w2.a) r0
            k2.u r1 = new k2.u
            r1.<init>(r3)
            r0.accept(r1)
            goto Lb
        L20:
            return
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean r2, android.content.res.Configuration r3) {
            r1 = this;
            java.lang.String r0 = "newConfig"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 1
            r1.f57002Q = r0
            r0 = 0
            super.onPictureInPictureModeChanged(r2, r3)     // Catch: java.lang.Throwable -> L2a
            r1.f57002Q = r0
            java.util.concurrent.CopyOnWriteArrayList<w2.a<k2.u>> r1 = r1.f56999H
            java.util.Iterator r1 = r1.iterator()
        L14:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L29
            java.lang.Object r3 = r1.next()
            w2.a r3 = (p448w2.a) r3
            k2.u r0 = new k2.u
            r0.<init>(r2)
            r3.accept(r0)
            goto L14
        L29:
            return
        L2a:
            r2 = move-exception
            r1.f57002Q = r0
            throw r2
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int r2, android.view.View r3, android.view.Menu r4) {
            r1 = this;
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r2 != 0) goto L22
            super.onPreparePanel(r2, r3, r4)
            x2.j r1 = r1.f57006c
            java.util.concurrent.CopyOnWriteArrayList<x2.k> r1 = r1.f82868b
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L22
            java.lang.Object r2 = r1.next()
            x2.k r2 = (p468x2.InterfaceC6767k) r2
            r2.b(r4)
            goto L12
        L22:
            r1 = 1
            return r1
    }

    @Override // android.app.Activity
    @p020ai.InterfaceC2824d
    public void onRequestPermissionsResult(int r4, java.lang.String[] r5, int[] r6) {
            r3 = this;
            java.lang.String r0 = "permissions"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "grantResults"
            kotlin.jvm.internal.l.g(r6, r0)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = "androidx.activity.result.contract.extra.PERMISSIONS"
            android.content.Intent r0 = r0.putExtra(r1, r5)
            java.lang.String r1 = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS"
            android.content.Intent r0 = r0.putExtra(r1, r6)
            r1 = -1
            e.i$e r2 = r3.f57012j
            boolean r0 = r2.a(r4, r1, r0)
            if (r0 != 0) goto L27
            super.onRequestPermissionsResult(r4, r5, r6)
        L27:
            return
    }

    @Override // android.app.Activity
    public final java.lang.Object onRetainNonConfigurationInstance() {
            r1 = this;
            androidx.lifecycle.f0 r0 = r1.f57008e
            if (r0 != 0) goto Le
            java.lang.Object r1 = r1.getLastNonConfigurationInstance()
            e.i$c r1 = (e.i.c) r1
            if (r1 == 0) goto Le
            androidx.lifecycle.f0 r0 = r1.f57017a
        Le:
            if (r0 != 0) goto L12
            r1 = 0
            return r1
        L12:
            e.i$c r1 = new e.i$c
            r1.<init>()
            r1.f57017a = r0
            return r1
    }

    @Override // p215k2.f, android.app.Activity
    public void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.lifecycle.D r0 = r2.f61764a
            if (r0 == 0) goto Le
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.CREATED
            r0.i(r1)
        Le:
            super.onSaveInstanceState(r3)
            k5.d r2 = r2.f57007d
            r2.b(r3)
            return
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int r3) {
            r2 = this;
            super.onTrimMemory(r3)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<java.lang.Integer>> r2 = r2.l
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r2.next()
            w2.a r0 = (p448w2.a) r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0.accept(r1)
            goto L9
        L1d:
            return
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
            r1 = this;
            super.onUserLeaveHint()
            java.util.concurrent.CopyOnWriteArrayList<java.lang.Runnable> r1 = r1.f57000L
            java.util.Iterator r1 = r1.iterator()
        L9:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L19
            java.lang.Object r0 = r1.next()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            goto L9
        L19:
            return
    }

    @Override // p215k2.r
    public final void q(androidx.fragment.app.D r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<k2.h>> r1 = r1.f57015y
            r1.remove(r2)
            return
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
            r1 = this;
            boolean r0 = android.os.Trace.isEnabled()     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto Lb
            java.lang.String r0 = "reportFullyDrawn() for ComponentActivity"
            p415u5.a.b(r0)     // Catch: java.lang.Throwable -> L1d
        Lb:
            super.reportFullyDrawn()     // Catch: java.lang.Throwable -> L1d
            ai.t r1 = r1.f57010g     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L1d
            e.s r1 = (p089e.s) r1     // Catch: java.lang.Throwable -> L1d
            r1.a()     // Catch: java.lang.Throwable -> L1d
            android.os.Trace.endSection()
            return
        L1d:
            r1 = move-exception
            android.os.Trace.endSection()
            throw r1
    }

    @Override // p215k2.r
    public final void s(androidx.fragment.app.D r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<k2.h>> r1 = r1.f57015y
            r1.add(r2)
            return
    }

    @Override // android.app.Activity
    public void setContentView(int r3) {
            r2 = this;
            r2.K()
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window.decorView"
            kotlin.jvm.internal.l.f(r0, r1)
            e.i$d r1 = r2.f57009f
            r1.a(r0)
            super.setContentView(r3)
            return
    }

    @Override // android.app.Activity
    public void setContentView(android.view.View r3) {
            r2 = this;
            r2.K()
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window.decorView"
            kotlin.jvm.internal.l.f(r0, r1)
            e.i$d r1 = r2.f57009f
            r1.a(r0)
            super.setContentView(r3)
            return
    }

    @Override // android.app.Activity
    public void setContentView(android.view.View r3, android.view.ViewGroup.LayoutParams r4) {
            r2 = this;
            r2.K()
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window.decorView"
            kotlin.jvm.internal.l.f(r0, r1)
            e.i$d r1 = r2.f57009f
            r1.a(r0)
            super.setContentView(r3, r4)
            return
    }

    @Override // android.app.Activity
    @p020ai.InterfaceC2824d
    public void startActivityForResult(android.content.Intent r2, int r3) {
            r1 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r2, r0)
            super.startActivityForResult(r2, r3)
            return
    }

    @Override // android.app.Activity
    @p020ai.InterfaceC2824d
    public final void startActivityForResult(android.content.Intent r2, int r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r2, r0)
            super.startActivityForResult(r2, r3, r4)
            return
    }

    @Override // android.app.Activity
    @p020ai.InterfaceC2824d
    public final void startIntentSenderForResult(android.content.IntentSender r2, int r3, android.content.Intent r4, int r5, int r6, int r7) throws android.content.IntentSender.SendIntentException {
            r1 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r2, r0)
            super.startIntentSenderForResult(r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // android.app.Activity
    @p020ai.InterfaceC2824d
    public final void startIntentSenderForResult(android.content.IntentSender r2, int r3, android.content.Intent r4, int r5, int r6, int r7, android.os.Bundle r8) throws android.content.IntentSender.SendIntentException {
            r1 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r2, r0)
            super.startIntentSenderForResult(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // p235l2.c
    public final void y(androidx.fragment.app.C r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<w2.a<java.lang.Integer>> r1 = r1.l
            r1.add(r2)
            return
    }

    @Override // p468x2.InterfaceC6764h
    public final void z(androidx.fragment.app.G.c r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            x2.j r1 = r1.f57006c
            java.util.concurrent.CopyOnWriteArrayList<x2.k> r0 = r1.f82868b
            r0.add(r2)
            java.lang.Runnable r1 = r1.f82867a
            r1.run()
            return
    }
}
