package androidx.window.layout.adapter.sidecar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SidecarCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.window.sidecar.SidecarInterface f34019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J5.e f34020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashMap f34021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f34022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.window.layout.adapter.sidecar.SidecarCompat.b f34023e;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/window/layout/adapter/sidecar/SidecarCompat$TranslatingCallback;", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "Landroidx/window/sidecar/SidecarDeviceState;", "newDeviceState", "", "onDeviceStateChanged", "(Landroidx/window/sidecar/SidecarDeviceState;)V", "Landroid/os/IBinder;", "windowToken", "Landroidx/window/sidecar/SidecarWindowLayoutInfo;", "newLayout", "onWindowLayoutChanged", "(Landroid/os/IBinder;Landroidx/window/sidecar/SidecarWindowLayoutInfo;)V", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class TranslatingCallback implements androidx.window.sidecar.SidecarInterface.SidecarCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.window.layout.adapter.sidecar.SidecarCompat f34024a;

        public TranslatingCallback(androidx.window.layout.adapter.sidecar.SidecarCompat r1) {
                r0 = this;
                r0.<init>()
                r0.f34024a = r1
                return
        }

        public void onDeviceStateChanged(androidx.window.sidecar.SidecarDeviceState r6) {
                r5 = this;
                java.lang.String r0 = "newDeviceState"
                kotlin.jvm.internal.l.g(r6, r0)
                androidx.window.layout.adapter.sidecar.SidecarCompat r0 = r5.f34024a
                java.util.LinkedHashMap r0 = r0.f34021c
                java.util.Collection r0 = r0.values()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                androidx.window.layout.adapter.sidecar.SidecarCompat r5 = r5.f34024a
                java.util.Iterator r0 = r0.iterator()
            L15:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L4c
                java.lang.Object r1 = r0.next()
                android.app.Activity r1 = (android.app.Activity) r1
                r2 = 0
                if (r1 == 0) goto L33
                android.view.Window r3 = r1.getWindow()
                if (r3 == 0) goto L33
                android.view.WindowManager$LayoutParams r3 = r3.getAttributes()
                if (r3 == 0) goto L33
                android.os.IBinder r3 = r3.token
                goto L34
            L33:
                r3 = r2
            L34:
                if (r3 == 0) goto L3e
                androidx.window.sidecar.SidecarInterface r4 = r5.f34019a
                if (r4 == 0) goto L3e
                androidx.window.sidecar.SidecarWindowLayoutInfo r2 = r4.getWindowLayoutInfo(r3)
            L3e:
                androidx.window.layout.adapter.sidecar.SidecarCompat$b r3 = r5.f34023e
                if (r3 == 0) goto L15
                J5.e r4 = r5.f34020b
                G5.n r2 = r4.c(r2, r6)
                r3.a(r1, r2)
                goto L15
            L4c:
                return
        }

        public void onWindowLayoutChanged(android.os.IBinder r3, androidx.window.sidecar.SidecarWindowLayoutInfo r4) {
                r2 = this;
                java.lang.String r0 = "windowToken"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "newLayout"
                kotlin.jvm.internal.l.g(r4, r0)
                androidx.window.layout.adapter.sidecar.SidecarCompat r0 = r2.f34024a
                java.util.LinkedHashMap r0 = r0.f34021c
                java.lang.Object r3 = r0.get(r3)
                android.app.Activity r3 = (android.app.Activity) r3
                if (r3 != 0) goto L17
                goto L37
            L17:
                androidx.window.layout.adapter.sidecar.SidecarCompat r0 = r2.f34024a
                J5.e r1 = r0.f34020b
                androidx.window.sidecar.SidecarInterface r0 = r0.f34019a
                if (r0 == 0) goto L25
                androidx.window.sidecar.SidecarDeviceState r0 = r0.getDeviceState()
                if (r0 != 0) goto L2a
            L25:
                androidx.window.sidecar.SidecarDeviceState r0 = new androidx.window.sidecar.SidecarDeviceState
                r0.<init>()
            L2a:
                G5.n r4 = r1.c(r4, r0)
                androidx.window.layout.adapter.sidecar.SidecarCompat r2 = r2.f34024a
                androidx.window.layout.adapter.sidecar.SidecarCompat$b r2 = r2.f34023e
                if (r2 == 0) goto L37
                r2.a(r3, r4)
            L37:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static androidx.window.sidecar.SidecarInterface a(android.content.Context r0) {
                android.content.Context r0 = r0.getApplicationContext()
                androidx.window.sidecar.SidecarInterface r0 = androidx.window.sidecar.SidecarProvider.getSidecarImpl(r0)
                return r0
        }

        public static F5.k b() {
                java.lang.String r0 = androidx.window.sidecar.SidecarProvider.getApiVersion()     // Catch: java.lang.Throwable -> L11
                boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L11
                if (r1 != 0) goto L11
                F5.k r1 = F5.k.f3902f     // Catch: java.lang.Throwable -> L11
                F5.k r0 = F5.k.a.a(r0)     // Catch: java.lang.Throwable -> L11
                return r0
            L11:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J5.g.a f34025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.locks.ReentrantLock f34026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.WeakHashMap<android.app.Activity, G5.n> f34027c;

        public b(J5.g.a r1) {
                r0 = this;
                r0.<init>()
                r0.f34025a = r1
                java.util.concurrent.locks.ReentrantLock r1 = new java.util.concurrent.locks.ReentrantLock
                r1.<init>()
                r0.f34026b = r1
                java.util.WeakHashMap r1 = new java.util.WeakHashMap
                r1.<init>()
                r0.f34027c = r1
                return
        }

        public final void a(android.app.Activity r4, G5.n r5) {
                r3 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r4, r0)
                java.util.concurrent.locks.ReentrantLock r0 = r3.f34026b
                r0.lock()
                java.util.WeakHashMap<android.app.Activity, G5.n> r1 = r3.f34027c
                java.lang.Object r2 = r1.get(r4)     // Catch: java.lang.Throwable -> L52
                G5.n r2 = (G5.n) r2     // Catch: java.lang.Throwable -> L52
                boolean r2 = r5.equals(r2)     // Catch: java.lang.Throwable -> L52
                if (r2 == 0) goto L1c
                r0.unlock()
                return
            L1c:
                java.lang.Object r1 = r1.put(r4, r5)     // Catch: java.lang.Throwable -> L52
                G5.n r1 = (G5.n) r1     // Catch: java.lang.Throwable -> L52
                r0.unlock()
                J5.g$a r3 = r3.f34025a
                J5.g r3 = r3.f9166a
                java.util.concurrent.CopyOnWriteArrayList<J5.g$b> r3 = r3.f9165b
                java.util.Iterator r3 = r3.iterator()
                java.lang.String r0 = "iterator(...)"
                kotlin.jvm.internal.l.f(r3, r0)
            L34:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L51
                java.lang.Object r0 = r3.next()
                J5.g$b r0 = (J5.g.b) r0
                android.app.Activity r1 = r0.f9167a
                boolean r1 = r1.equals(r4)
                if (r1 != 0) goto L49
                goto L34
            L49:
                r0.f9169c = r5
                G5.j r0 = r0.f9168b
                r0.accept(r5)
                goto L34
            L51:
                return
            L52:
                r3 = move-exception
                r0.unlock()
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.window.layout.adapter.sidecar.SidecarCompat f34028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.ref.WeakReference<android.app.Activity> f34029b;

        public c(androidx.window.layout.adapter.sidecar.SidecarCompat r2, android.app.Activity r3) {
                r1 = this;
                java.lang.String r0 = "sidecarCompat"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f34028a = r2
                java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
                r2.<init>(r3)
                r1.f34029b = r2
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r2) {
                r1 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                r2.removeOnAttachStateChangeListener(r1)
                java.lang.ref.WeakReference<android.app.Activity> r2 = r1.f34029b
                java.lang.Object r2 = r2.get()
                android.app.Activity r2 = (android.app.Activity) r2
                if (r2 == 0) goto L21
                android.view.Window r0 = r2.getWindow()
                if (r0 == 0) goto L21
                android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
                if (r0 == 0) goto L21
                android.os.IBinder r0 = r0.token
                goto L22
            L21:
                r0 = 0
            L22:
                if (r2 != 0) goto L25
                goto L27
            L25:
                if (r0 != 0) goto L28
            L27:
                return
            L28:
                androidx.window.layout.adapter.sidecar.SidecarCompat r1 = r1.f34028a
                r1.c(r0, r2)
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r1) {
                r0 = this;
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }
    }

    public SidecarCompat(android.content.Context r3) {
            r2 = this;
            androidx.window.sidecar.SidecarInterface r3 = androidx.window.layout.adapter.sidecar.SidecarCompat.a.a(r3)
            J5.e r0 = new J5.e
            r1 = 0
            r0.<init>(r1)
            r2.<init>()
            r2.f34019a = r3
            r2.f34020b = r0
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.f34021c = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.f34022d = r3
            return
    }

    public final G5.n a(android.app.Activity r3) {
            r2 = this;
            android.view.Window r3 = r3.getWindow()
            r0 = 0
            if (r3 == 0) goto L10
            android.view.WindowManager$LayoutParams r3 = r3.getAttributes()
            if (r3 == 0) goto L10
            android.os.IBinder r3 = r3.token
            goto L11
        L10:
            r3 = r0
        L11:
            if (r3 != 0) goto L1b
            G5.n r2 = new G5.n
            bi.x r3 = p042bi.x.f36258a
            r2.<init>(r3)
            return r2
        L1b:
            androidx.window.sidecar.SidecarInterface r1 = r2.f34019a
            if (r1 == 0) goto L23
            androidx.window.sidecar.SidecarWindowLayoutInfo r0 = r1.getWindowLayoutInfo(r3)
        L23:
            androidx.window.sidecar.SidecarInterface r3 = r2.f34019a
            if (r3 == 0) goto L2d
            androidx.window.sidecar.SidecarDeviceState r3 = r3.getDeviceState()
            if (r3 != 0) goto L32
        L2d:
            androidx.window.sidecar.SidecarDeviceState r3 = new androidx.window.sidecar.SidecarDeviceState
            r3.<init>()
        L32:
            J5.e r2 = r2.f34020b
            G5.n r2 = r2.c(r0, r3)
            return r2
    }

    public final void b(android.app.Activity r6) {
            r5 = this;
            android.view.Window r0 = r6.getWindow()
            r1 = 0
            if (r0 == 0) goto L10
            android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
            if (r0 == 0) goto L10
            android.os.IBinder r0 = r0.token
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 != 0) goto L14
            goto L64
        L14:
            androidx.window.sidecar.SidecarInterface r2 = r5.f34019a
            if (r2 == 0) goto L1b
            r2.onWindowLayoutChangeListenerRemoved(r0)
        L1b:
            java.util.LinkedHashMap r2 = r5.f34022d
            java.lang.Object r3 = r2.get(r6)
            w2.a r3 = (p448w2.a) r3
            if (r3 != 0) goto L26
            goto L33
        L26:
            boolean r4 = r6 instanceof p235l2.b
            if (r4 == 0) goto L30
            r4 = r6
            l2.b r4 = (p235l2.b) r4
            r4.a(r3)
        L30:
            r2.remove(r6)
        L33:
            androidx.window.layout.adapter.sidecar.SidecarCompat$b r2 = r5.f34023e
            if (r2 == 0) goto L4c
            java.util.concurrent.locks.ReentrantLock r3 = r2.f34026b
            r3.lock()
            java.util.WeakHashMap<android.app.Activity, G5.n> r2 = r2.f34027c     // Catch: java.lang.Throwable -> L47
            r2.put(r6, r1)     // Catch: java.lang.Throwable -> L47
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L47
            r3.unlock()
            goto L4c
        L47:
            r5 = move-exception
            r3.unlock()
            throw r5
        L4c:
            java.util.LinkedHashMap r6 = r5.f34021c
            int r1 = r6.size()
            r2 = 1
            if (r1 != r2) goto L57
            r1 = r2
            goto L58
        L57:
            r1 = 0
        L58:
            r6.remove(r0)
            if (r1 == 0) goto L64
            androidx.window.sidecar.SidecarInterface r5 = r5.f34019a
            if (r5 == 0) goto L64
            r5.onDeviceStateListenersChanged(r2)
        L64:
            return
    }

    public final void c(android.os.IBinder r3, android.app.Activity r4) {
            r2 = this;
            java.util.LinkedHashMap r0 = r2.f34021c
            r0.put(r3, r4)
            androidx.window.sidecar.SidecarInterface r1 = r2.f34019a
            if (r1 == 0) goto Lc
            r1.onWindowLayoutChangeListenerAdded(r3)
        Lc:
            int r3 = r0.size()
            r0 = 1
            if (r3 != r0) goto L1b
            androidx.window.sidecar.SidecarInterface r3 = r2.f34019a
            if (r3 == 0) goto L1b
            r0 = 0
            r3.onDeviceStateListenersChanged(r0)
        L1b:
            androidx.window.layout.adapter.sidecar.SidecarCompat$b r3 = r2.f34023e
            if (r3 == 0) goto L26
            G5.n r0 = r2.a(r4)
            r3.a(r4, r0)
        L26:
            java.util.LinkedHashMap r3 = r2.f34022d
            java.lang.Object r0 = r3.get(r4)
            if (r0 != 0) goto L3f
            boolean r0 = r4 instanceof p235l2.b
            if (r0 == 0) goto L3f
            J5.f r0 = new J5.f
            r0.<init>(r2, r4)
            r3.put(r4, r0)
            l2.b r4 = (p235l2.b) r4
            r4.F(r0)
        L3f:
            return
    }

    public final void d(J5.g.a r3) {
            r2 = this;
            androidx.window.layout.adapter.sidecar.SidecarCompat$b r0 = new androidx.window.layout.adapter.sidecar.SidecarCompat$b
            r0.<init>(r3)
            r2.f34023e = r0
            androidx.window.sidecar.SidecarInterface r3 = r2.f34019a
            if (r3 == 0) goto L1e
            androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback r0 = new androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback
            androidx.window.layout.adapter.sidecar.SidecarCompat$TranslatingCallback r1 = new androidx.window.layout.adapter.sidecar.SidecarCompat$TranslatingCallback
            r1.<init>(r2)
            androidx.window.sidecar.SidecarInterface$SidecarCallback r1 = (androidx.window.sidecar.SidecarInterface.SidecarCallback) r1
            J5.e r2 = r2.f34020b
            r0.<init>(r2, r1)
            androidx.window.sidecar.SidecarInterface$SidecarCallback r0 = (androidx.window.sidecar.SidecarInterface.SidecarCallback) r0
            r3.setSidecarCallback(r0)
        L1e:
            return
    }

    @android.annotation.SuppressLint({"BanUncheckedReflection"})
    public final boolean e() {
            r11 = this;
            java.lang.String r0 = "Illegal return type for 'onWindowLayoutChangeListenerRemoved': "
            java.lang.String r1 = "Illegal return type for 'onWindowLayoutChangeListenerAdded': "
            java.lang.String r2 = "Illegal return type for 'getWindowLayoutInfo': "
            java.lang.String r3 = "Illegal return type for 'setSidecarCallback': "
            r4 = 0
            androidx.window.sidecar.SidecarInterface r5 = r11.f34019a     // Catch: java.lang.Throwable -> L1a1
            r6 = 0
            if (r5 == 0) goto L21
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L1a1
            if (r5 == 0) goto L21
            java.lang.String r7 = "setSidecarCallback"
            java.lang.Class<androidx.window.sidecar.SidecarInterface$SidecarCallback> r8 = androidx.window.sidecar.SidecarInterface.SidecarCallback.class
            java.lang.Class[] r8 = new java.lang.Class[]{r8}     // Catch: java.lang.Throwable -> L1a1
            java.lang.reflect.Method r5 = r5.getMethod(r7, r8)     // Catch: java.lang.Throwable -> L1a1
            goto L22
        L21:
            r5 = r6
        L22:
            if (r5 == 0) goto L29
            java.lang.Class r5 = r5.getReturnType()     // Catch: java.lang.Throwable -> L1a1
            goto L2a
        L29:
            r5 = r6
        L2a:
            java.lang.Class r7 = java.lang.Void.TYPE     // Catch: java.lang.Throwable -> L1a1
            boolean r8 = kotlin.jvm.internal.l.c(r5, r7)     // Catch: java.lang.Throwable -> L1a1
            if (r8 == 0) goto L18f
            androidx.window.sidecar.SidecarInterface r3 = r11.f34019a     // Catch: java.lang.Throwable -> L1a1
            if (r3 == 0) goto L39
            r3.getDeviceState()     // Catch: java.lang.Throwable -> L1a1
        L39:
            androidx.window.sidecar.SidecarInterface r3 = r11.f34019a     // Catch: java.lang.Throwable -> L1a1
            r5 = 1
            if (r3 == 0) goto L41
            r3.onDeviceStateListenersChanged(r5)     // Catch: java.lang.Throwable -> L1a1
        L41:
            androidx.window.sidecar.SidecarInterface r3 = r11.f34019a     // Catch: java.lang.Throwable -> L1a1
            java.lang.Class<android.os.IBinder> r8 = android.os.IBinder.class
            if (r3 == 0) goto L58
            java.lang.Class r3 = r3.getClass()     // Catch: java.lang.Throwable -> L1a1
            if (r3 == 0) goto L58
            java.lang.String r9 = "getWindowLayoutInfo"
            java.lang.Class[] r10 = new java.lang.Class[]{r8}     // Catch: java.lang.Throwable -> L1a1
            java.lang.reflect.Method r3 = r3.getMethod(r9, r10)     // Catch: java.lang.Throwable -> L1a1
            goto L59
        L58:
            r3 = r6
        L59:
            if (r3 == 0) goto L60
            java.lang.Class r3 = r3.getReturnType()     // Catch: java.lang.Throwable -> L1a1
            goto L61
        L60:
            r3 = r6
        L61:
            java.lang.Class<androidx.window.sidecar.SidecarWindowLayoutInfo> r9 = androidx.window.sidecar.SidecarWindowLayoutInfo.class
            boolean r9 = kotlin.jvm.internal.l.c(r3, r9)     // Catch: java.lang.Throwable -> L1a1
            if (r9 == 0) goto L17d
            androidx.window.sidecar.SidecarInterface r2 = r11.f34019a     // Catch: java.lang.Throwable -> L1a1
            if (r2 == 0) goto L7e
            java.lang.Class r2 = r2.getClass()     // Catch: java.lang.Throwable -> L1a1
            if (r2 == 0) goto L7e
            java.lang.String r3 = "onWindowLayoutChangeListenerAdded"
            java.lang.Class[] r9 = new java.lang.Class[]{r8}     // Catch: java.lang.Throwable -> L1a1
            java.lang.reflect.Method r2 = r2.getMethod(r3, r9)     // Catch: java.lang.Throwable -> L1a1
            goto L7f
        L7e:
            r2 = r6
        L7f:
            if (r2 == 0) goto L86
            java.lang.Class r2 = r2.getReturnType()     // Catch: java.lang.Throwable -> L1a1
            goto L87
        L86:
            r2 = r6
        L87:
            boolean r3 = kotlin.jvm.internal.l.c(r2, r7)     // Catch: java.lang.Throwable -> L1a1
            if (r3 == 0) goto L16b
            androidx.window.sidecar.SidecarInterface r11 = r11.f34019a     // Catch: java.lang.Throwable -> L1a1
            if (r11 == 0) goto La2
            java.lang.Class r11 = r11.getClass()     // Catch: java.lang.Throwable -> L1a1
            if (r11 == 0) goto La2
            java.lang.String r1 = "onWindowLayoutChangeListenerRemoved"
            java.lang.Class[] r2 = new java.lang.Class[]{r8}     // Catch: java.lang.Throwable -> L1a1
            java.lang.reflect.Method r11 = r11.getMethod(r1, r2)     // Catch: java.lang.Throwable -> L1a1
            goto La3
        La2:
            r11 = r6
        La3:
            if (r11 == 0) goto La9
            java.lang.Class r6 = r11.getReturnType()     // Catch: java.lang.Throwable -> L1a1
        La9:
            boolean r11 = kotlin.jvm.internal.l.c(r6, r7)     // Catch: java.lang.Throwable -> L1a1
            if (r11 == 0) goto L159
            androidx.window.sidecar.SidecarDeviceState r11 = new androidx.window.sidecar.SidecarDeviceState     // Catch: java.lang.Throwable -> L1a1
            r11.<init>()     // Catch: java.lang.Throwable -> L1a1
            r0 = 3
            r11.posture = r0     // Catch: java.lang.NoSuchFieldError -> Lb8 java.lang.Throwable -> L1a1
            goto Lee
        Lb8:
            java.lang.Class<androidx.window.sidecar.SidecarDeviceState> r1 = androidx.window.sidecar.SidecarDeviceState.class
            java.lang.String r2 = "setPosture"
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L1a1
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch: java.lang.Throwable -> L1a1
            java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L1a1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L1a1
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L1a1
            r1.invoke(r11, r2)     // Catch: java.lang.Throwable -> L1a1
            java.lang.Class<androidx.window.sidecar.SidecarDeviceState> r1 = androidx.window.sidecar.SidecarDeviceState.class
            java.lang.String r2 = "getPosture"
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L1a1
            java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L1a1
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L1a1
            java.lang.Object r11 = r1.invoke(r11, r2)     // Catch: java.lang.Throwable -> L1a1
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r11, r1)     // Catch: java.lang.Throwable -> L1a1
            java.lang.Integer r11 = (java.lang.Integer) r11     // Catch: java.lang.Throwable -> L1a1
            int r11 = r11.intValue()     // Catch: java.lang.Throwable -> L1a1
            if (r11 != r0) goto L151
        Lee:
            androidx.window.sidecar.SidecarDisplayFeature r11 = new androidx.window.sidecar.SidecarDisplayFeature     // Catch: java.lang.Throwable -> L1a1
            r11.<init>()     // Catch: java.lang.Throwable -> L1a1
            android.graphics.Rect r0 = r11.getRect()     // Catch: java.lang.Throwable -> L1a1
            java.lang.String r1 = "getRect(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Throwable -> L1a1
            r11.setRect(r0)     // Catch: java.lang.Throwable -> L1a1
            r11.getType()     // Catch: java.lang.Throwable -> L1a1
            r11.setType(r5)     // Catch: java.lang.Throwable -> L1a1
            androidx.window.sidecar.SidecarWindowLayoutInfo r0 = new androidx.window.sidecar.SidecarWindowLayoutInfo     // Catch: java.lang.Throwable -> L1a1
            r0.<init>()     // Catch: java.lang.Throwable -> L1a1
            java.util.List r11 = r0.displayFeatures     // Catch: java.lang.NoSuchFieldError -> L10d java.lang.Throwable -> L1a1
            goto L147
        L10d:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1a1
            r1.<init>()     // Catch: java.lang.Throwable -> L1a1
            r1.add(r11)     // Catch: java.lang.Throwable -> L1a1
            java.lang.Class<androidx.window.sidecar.SidecarWindowLayoutInfo> r11 = androidx.window.sidecar.SidecarWindowLayoutInfo.class
            java.lang.String r2 = "setDisplayFeatures"
            java.lang.Class<java.util.List> r3 = java.util.List.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch: java.lang.Throwable -> L1a1
            java.lang.reflect.Method r11 = r11.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L1a1
            java.lang.Object[] r2 = new java.lang.Object[]{r1}     // Catch: java.lang.Throwable -> L1a1
            r11.invoke(r0, r2)     // Catch: java.lang.Throwable -> L1a1
            java.lang.Class<androidx.window.sidecar.SidecarWindowLayoutInfo> r11 = androidx.window.sidecar.SidecarWindowLayoutInfo.class
            java.lang.String r2 = "getDisplayFeatures"
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L1a1
            java.lang.reflect.Method r11 = r11.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L1a1
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L1a1
            java.lang.Object r11 = r11.invoke(r0, r2)     // Catch: java.lang.Throwable -> L1a1
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>"
            kotlin.jvm.internal.l.e(r11, r0)     // Catch: java.lang.Throwable -> L1a1
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Throwable -> L1a1
            boolean r11 = r1.equals(r11)     // Catch: java.lang.Throwable -> L1a1
            if (r11 == 0) goto L149
        L147:
            r4 = r5
            goto L1a1
        L149:
            java.lang.Exception r11 = new java.lang.Exception     // Catch: java.lang.Throwable -> L1a1
            java.lang.String r0 = "Invalid display feature getter/setter"
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L1a1
            throw r11     // Catch: java.lang.Throwable -> L1a1
        L151:
            java.lang.Exception r11 = new java.lang.Exception     // Catch: java.lang.Throwable -> L1a1
            java.lang.String r0 = "Invalid device posture getter/setter"
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L1a1
            throw r11     // Catch: java.lang.Throwable -> L1a1
        L159:
            java.lang.NoSuchMethodException r11 = new java.lang.NoSuchMethodException     // Catch: java.lang.Throwable -> L1a1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a1
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L1a1
            r1.append(r6)     // Catch: java.lang.Throwable -> L1a1
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L1a1
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L1a1
            throw r11     // Catch: java.lang.Throwable -> L1a1
        L16b:
            java.lang.NoSuchMethodException r11 = new java.lang.NoSuchMethodException     // Catch: java.lang.Throwable -> L1a1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a1
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1a1
            r0.append(r2)     // Catch: java.lang.Throwable -> L1a1
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L1a1
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L1a1
            throw r11     // Catch: java.lang.Throwable -> L1a1
        L17d:
            java.lang.NoSuchMethodException r11 = new java.lang.NoSuchMethodException     // Catch: java.lang.Throwable -> L1a1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a1
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L1a1
            r0.append(r3)     // Catch: java.lang.Throwable -> L1a1
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L1a1
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L1a1
            throw r11     // Catch: java.lang.Throwable -> L1a1
        L18f:
            java.lang.NoSuchMethodException r11 = new java.lang.NoSuchMethodException     // Catch: java.lang.Throwable -> L1a1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a1
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L1a1
            r0.append(r5)     // Catch: java.lang.Throwable -> L1a1
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L1a1
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L1a1
            throw r11     // Catch: java.lang.Throwable -> L1a1
        L1a1:
            return r4
    }
}
