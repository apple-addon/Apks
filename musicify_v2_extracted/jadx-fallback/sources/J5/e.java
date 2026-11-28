package J5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f9158b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F5.i f9159a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        @android.annotation.SuppressLint({"BanUncheckedReflection"})
        public static int a(androidx.window.sidecar.SidecarDeviceState r4) {
                java.lang.String r0 = "sidecarDeviceState"
                kotlin.jvm.internal.l.g(r4, r0)
                int r4 = r4.posture     // Catch: java.lang.NoSuchFieldError -> L8
                return r4
            L8:
                r0 = 0
                java.lang.Class<androidx.window.sidecar.SidecarDeviceState> r1 = androidx.window.sidecar.SidecarDeviceState.class
                java.lang.String r2 = "getPosture"
                java.lang.Class[] r3 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L25
                java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L25
                java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L25
                java.lang.Object r4 = r1.invoke(r4, r2)     // Catch: java.lang.Throwable -> L25
                java.lang.String r1 = "null cannot be cast to non-null type kotlin.Int"
                kotlin.jvm.internal.l.e(r4, r1)     // Catch: java.lang.Throwable -> L25
                java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L25
                int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L25
                return r4
            L25:
                return r0
        }

        public static int b(androidx.window.sidecar.SidecarDeviceState r1) {
                java.lang.String r0 = "sidecarDeviceState"
                kotlin.jvm.internal.l.g(r1, r0)
                int r1 = a(r1)
                if (r1 < 0) goto L10
                r0 = 4
                if (r1 <= r0) goto Lf
                goto L10
            Lf:
                return r1
            L10:
                r1 = 0
                return r1
        }

        @android.annotation.SuppressLint({"BanUncheckedReflection"})
        public static java.util.List c(androidx.window.sidecar.SidecarWindowLayoutInfo r5) {
                bi.x r0 = p042bi.x.f36258a
                java.lang.String r1 = "info"
                kotlin.jvm.internal.l.g(r5, r1)
                java.util.List r5 = r5.displayFeatures     // Catch: java.lang.NoSuchFieldError -> Ld
                if (r5 != 0) goto Lc
                goto L26
            Lc:
                return r5
            Ld:
                java.lang.Class<androidx.window.sidecar.SidecarWindowLayoutInfo> r1 = androidx.window.sidecar.SidecarWindowLayoutInfo.class
                java.lang.String r2 = "getDisplayFeatures"
                r3 = 0
                java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L26
                java.lang.reflect.Method r1 = r1.getMethod(r2, r4)     // Catch: java.lang.Throwable -> L26
                java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L26
                java.lang.Object r5 = r1.invoke(r5, r2)     // Catch: java.lang.Throwable -> L26
                java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>"
                kotlin.jvm.internal.l.e(r5, r1)     // Catch: java.lang.Throwable -> L26
                java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> L26
                return r5
            L26:
                return r0
        }

        @android.annotation.SuppressLint({"BanUncheckedReflection"})
        public static void d(androidx.window.sidecar.SidecarDeviceState r3, int r4) {
                r3.posture = r4     // Catch: java.lang.NoSuchFieldError -> L3
                return
            L3:
                java.lang.Class<androidx.window.sidecar.SidecarDeviceState> r0 = androidx.window.sidecar.SidecarDeviceState.class
                java.lang.String r1 = "setPosture"
                java.lang.Class r2 = java.lang.Integer.TYPE     // Catch: java.lang.reflect.InvocationTargetException -> L1d java.lang.IllegalAccessException -> L20 java.lang.NoSuchMethodException -> L23
                java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L1d java.lang.IllegalAccessException -> L20 java.lang.NoSuchMethodException -> L23
                java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L1d java.lang.IllegalAccessException -> L20 java.lang.NoSuchMethodException -> L23
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.reflect.InvocationTargetException -> L1d java.lang.IllegalAccessException -> L20 java.lang.NoSuchMethodException -> L23
                java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.reflect.InvocationTargetException -> L1d java.lang.IllegalAccessException -> L20 java.lang.NoSuchMethodException -> L23
                r0.invoke(r3, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L1d java.lang.IllegalAccessException -> L20 java.lang.NoSuchMethodException -> L23
                goto L25
            L1d:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                goto L25
            L20:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                goto L25
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
            L25:
                return
        }
    }

    public e(int r2) {
            r1 = this;
            F5.i r2 = F5.i.QUIET
            java.lang.String r0 = "verificationMode"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f9159a = r2
            return
    }

    public static boolean a(androidx.window.sidecar.SidecarDisplayFeature r2, androidx.window.sidecar.SidecarDisplayFeature r3) {
            boolean r0 = kotlin.jvm.internal.l.c(r2, r3)
            if (r0 == 0) goto L8
            r2 = 1
            return r2
        L8:
            if (r2 != 0) goto Lb
            goto L18
        Lb:
            if (r3 != 0) goto Le
            goto L18
        Le:
            int r0 = r2.getType()
            int r1 = r3.getType()
            if (r0 == r1) goto L1a
        L18:
            r2 = 0
            return r2
        L1a:
            android.graphics.Rect r2 = r2.getRect()
            android.graphics.Rect r3 = r3.getRect()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
    }

    public static boolean b(java.util.List r5, java.util.List r6) {
            if (r5 != r6) goto L3
            goto L2f
        L3:
            int r0 = r5.size()
            int r1 = r6.size()
            r2 = 0
            if (r0 == r1) goto Lf
            goto L2b
        Lf:
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = r2
        L17:
            if (r1 >= r0) goto L2f
            java.lang.Object r3 = r5.get(r1)
            androidx.window.sidecar.SidecarDisplayFeature r3 = (androidx.window.sidecar.SidecarDisplayFeature) r3
            java.lang.Object r4 = r6.get(r1)
            androidx.window.sidecar.SidecarDisplayFeature r4 = (androidx.window.sidecar.SidecarDisplayFeature) r4
            boolean r3 = a(r3, r4)
            if (r3 != 0) goto L2c
        L2b:
            return r2
        L2c:
            int r1 = r1 + 1
            goto L17
        L2f:
            r5 = 1
            return r5
    }

    public static final boolean e(androidx.window.sidecar.SidecarDisplayFeature r2) {
            java.lang.String r0 = "$this$require"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.getType()
            r1 = 1
            if (r0 == r1) goto L16
            int r2 = r2.getType()
            r0 = 2
            if (r2 != r0) goto L14
            goto L16
        L14:
            r2 = 0
            return r2
        L16:
            return r1
    }

    public static final boolean f(androidx.window.sidecar.SidecarDisplayFeature r1) {
            java.lang.String r0 = "$this$require"
            kotlin.jvm.internal.l.g(r1, r0)
            android.graphics.Rect r0 = r1.getRect()
            int r0 = r0.width()
            if (r0 != 0) goto L1c
            android.graphics.Rect r1 = r1.getRect()
            int r1 = r1.height()
            if (r1 == 0) goto L1a
            goto L1c
        L1a:
            r1 = 0
            return r1
        L1c:
            r1 = 1
            return r1
    }

    public static final boolean g(androidx.window.sidecar.SidecarDisplayFeature r2) {
            java.lang.String r0 = "$this$require"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.getType()
            r1 = 1
            if (r0 != r1) goto L23
            android.graphics.Rect r0 = r2.getRect()
            int r0 = r0.width()
            if (r0 == 0) goto L23
            android.graphics.Rect r2 = r2.getRect()
            int r2 = r2.height()
            if (r2 != 0) goto L21
            goto L23
        L21:
            r2 = 0
            return r2
        L23:
            return r1
    }

    public static final boolean h(androidx.window.sidecar.SidecarDisplayFeature r1) {
            java.lang.String r0 = "$this$require"
            kotlin.jvm.internal.l.g(r1, r0)
            android.graphics.Rect r0 = r1.getRect()
            int r0 = r0.left
            if (r0 == 0) goto L18
            android.graphics.Rect r1 = r1.getRect()
            int r1 = r1.top
            if (r1 != 0) goto L16
            goto L18
        L16:
            r1 = 0
            return r1
        L18:
            r1 = 1
            return r1
    }

    public final G5.n c(androidx.window.sidecar.SidecarWindowLayoutInfo r2, androidx.window.sidecar.SidecarDeviceState r3) {
            r1 = this;
            if (r2 != 0) goto La
            G5.n r1 = new G5.n
            bi.x r2 = p042bi.x.f36258a
            r1.<init>(r2)
            return r1
        La:
            androidx.window.sidecar.SidecarDeviceState r0 = new androidx.window.sidecar.SidecarDeviceState
            r0.<init>()
            int r3 = J5.e.a.b(r3)
            J5.e.a.d(r0, r3)
            java.util.List r2 = J5.e.a.c(r2)
            java.util.ArrayList r1 = r1.d(r2, r0)
            G5.n r2 = new G5.n
            r2.<init>(r1)
            return r2
    }

    public final java.util.ArrayList d(java.util.List r3, androidx.window.sidecar.SidecarDeviceState r4) {
            r2 = this;
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r3.next()
            androidx.window.sidecar.SidecarDisplayFeature r1 = (androidx.window.sidecar.SidecarDisplayFeature) r1
            G5.c r1 = r2.i(r1, r4)
            if (r1 == 0) goto Lb
            r0.add(r1)
            goto Lb
        L21:
            return r0
    }

    public final G5.c i(androidx.window.sidecar.SidecarDisplayFeature r4, androidx.window.sidecar.SidecarDeviceState r5) {
            r3 = this;
            java.lang.String r0 = "feature"
            kotlin.jvm.internal.l.g(r4, r0)
            F5.a r0 = F5.a.f3876a
            F5.i r3 = r3.f9159a
            java.lang.String r1 = "verificationMode"
            kotlin.jvm.internal.l.g(r3, r1)
            F5.h r1 = new F5.h
            r1.<init>(r4, r3, r0)
            J5.a r3 = new J5.a
            r3.<init>()
            java.lang.String r0 = "Type must be either TYPE_FOLD or TYPE_HINGE"
            de.f r3 = r1.b1(r0, r3)
            J5.b r0 = new J5.b
            r0.<init>()
            java.lang.String r1 = "Feature bounds must not be 0"
            de.f r3 = r3.b1(r1, r0)
            J5.c r0 = new J5.c
            r0.<init>()
            java.lang.String r1 = "TYPE_FOLD must have 0 area"
            de.f r3 = r3.b1(r1, r0)
            J5.d r0 = new J5.d
            r0.<init>()
            java.lang.String r1 = "Feature be pinned to either left or top"
            de.f r3 = r3.b1(r1, r0)
            java.lang.Object r3 = r3.F0()
            androidx.window.sidecar.SidecarDisplayFeature r3 = (androidx.window.sidecar.SidecarDisplayFeature) r3
            if (r3 != 0) goto L48
            goto L81
        L48:
            int r3 = r3.getType()
            r0 = 2
            r1 = 1
            if (r3 == r1) goto L56
            if (r3 == r0) goto L53
            goto L81
        L53:
            G5.c$a r3 = G5.c.a.f5027c
            goto L58
        L56:
            G5.c$a r3 = G5.c.a.f5026b
        L58:
            int r5 = J5.e.a.b(r5)
            if (r5 == 0) goto L81
            if (r5 == r1) goto L81
            if (r5 == r0) goto L6b
            G5.b$b r0 = G5.b.C0055b.f5020b
            r1 = 3
            if (r5 == r1) goto L6d
            r1 = 4
            if (r5 == r1) goto L81
            goto L6d
        L6b:
            G5.b$b r0 = G5.b.C0055b.f5021c
        L6d:
            G5.c r5 = new G5.c
            F5.b r1 = new F5.b
            android.graphics.Rect r4 = r4.getRect()
            java.lang.String r2 = "getRect(...)"
            kotlin.jvm.internal.l.f(r4, r2)
            r1.<init>(r4)
            r5.<init>(r1, r3, r0)
            return r5
        L81:
            r3 = 0
            return r3
    }
}
