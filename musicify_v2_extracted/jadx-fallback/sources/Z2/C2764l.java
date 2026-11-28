package Z2;

/* JADX INFO: renamed from: Z2.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2764l extends p195j3.AbstractC5090j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z2.AbstractC2753f0 f27796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Z2.C2758i f27797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p216k3.a f27798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Z2.k1 f27799h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f27800i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C0 f27801j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C0 f27802k;
    public java.lang.Object l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Nj.C1725t0 f27803m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Qj.y0 f27804n;

    /* JADX INFO: renamed from: Z2.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f27805a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f27805a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = super.equals(r2)
                if (r0 != 0) goto L19
                boolean r0 = r2 instanceof Z2.C2764l.a
                if (r0 == 0) goto L17
                Z2.l$a r2 = (Z2.C2764l.a) r2
                java.lang.String r2 = r2.f27805a
                java.lang.String r1 = r1.f27805a
                boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
                if (r1 == 0) goto L17
                goto L19
            L17:
                r1 = 0
                return r1
            L19:
                r1 = 1
                return r1
        }
    }

    /* JADX INFO: renamed from: Z2.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Bundle f27806a;

        public b(android.os.Bundle r1) {
                r0 = this;
                r0.<init>()
                r0.f27806a = r1
                return
        }
    }

    /* JADX INFO: renamed from: Z2.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Z2.C2764l.c f27807a = null;

        static {
                Z2.l$c r0 = new Z2.l$c
                r0.<init>()
                Z2.C2764l.c.f27807a = r0
                return
        }
    }

    /* JADX INFO: renamed from: Z2.l$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Nj.C1725t0 f27808a;

        public d(Nj.C1725t0 r1) {
                r0 = this;
                r0.<init>()
                r0.f27808a = r1
                return
        }
    }

    public C2764l(Z2.AbstractC2753f0 r4, Z2.C2758i r5, android.os.Bundle r6) {
            r3 = this;
            k3.f r0 = p216k3.f.f61860a
            Z2.k1 r1 = r4.c()
            int r2 = r5.f27770a
            java.lang.String r2 = Z2.C2781u.a(r2)
            r3.<init>(r2)
            r3.f27796e = r4
            r3.f27797f = r5
            r3.f27798g = r0
            r3.f27799h = r1
            r4 = 1
            r3.f27800i = r4
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r5 = r5.f27770a
            if (r4 > r5) goto L2c
            r4 = -1
            if (r5 < r4) goto L24
            goto L2c
        L24:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "If the AppWidgetSession is not created for a bound widget, you must provide a lambda action receiver"
            r3.<init>(r4)
            throw r3
        L2c:
            z0.v0 r4 = p506z0.C7004v0.f86196a
            z0.C0 r5 = new z0.C0
            r0 = 0
            r5.<init>(r0, r4)
            r3.f27801j = r5
            z0.C0 r5 = new z0.C0
            r5.<init>(r6, r4)
            r3.f27802k = r5
            bi.y r4 = p042bi.y.f36259a
            r3.l = r4
            Nj.t0 r4 = Nj.C1727u0.c()
            r3.f27803m = r4
            Qj.y0 r4 = Qj.z0.a(r0)
            r3.f27804n = r4
            return
    }

    public static java.lang.Object j(Z2.C2764l r20, android.content.Context r21, X2.p r22, p150gi.c r23) {
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            java.lang.String r4 = "No app widget info for "
            boolean r5 = r3 instanceof Z2.C2766m
            if (r5 == 0) goto L1d
            r5 = r3
            Z2.m r5 = (Z2.C2766m) r5
            int r6 = r5.f27818f
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L1d
            int r6 = r6 - r7
            r5.f27818f = r6
            goto L22
        L1d:
            Z2.m r5 = new Z2.m
            r5.<init>(r0, r3)
        L22:
            java.lang.Object r3 = r5.f27816d
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r7 = r5.f27818f
            r8 = 5
            r9 = 4
            r10 = 3
            r11 = 1
            r12 = 2
            if (r7 == 0) goto L5c
            if (r7 == r11) goto L4f
            if (r7 == r12) goto L4a
            if (r7 == r10) goto L4a
            if (r7 == r9) goto L4a
            if (r7 == r8) goto L41
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r0 = r5.f27813a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L168
        L4a:
            p020ai.r.b(r3)
            goto L114
        L4f:
            X2.p r0 = r5.f27815c
            android.content.Context r1 = r5.f27814b
            java.lang.Object r2 = r5.f27813a
            Z2.l r2 = (Z2.C2764l) r2
            p020ai.r.b(r3)
        L5a:
            r13 = r1
            goto L8a
        L5c:
            p020ai.r.b(r3)
            boolean r3 = Z2.C2786w0.b(r2)
            if (r3 == 0) goto L68
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L68:
            java.lang.String r3 = "null cannot be cast to non-null type androidx.glance.appwidget.RemoteViewsRoot"
            kotlin.jvm.internal.l.e(r2, r3)
            r3 = r2
            Z2.a1 r3 = (Z2.a1) r3
            Z2.z0$a r3 = Z2.C2792z0.f27935g
            Z2.i r7 = r0.f27797f
            int r7 = r7.f27770a
            r5.f27813a = r0
            r5.f27814b = r1
            r5.f27815c = r2
            r5.f27818f = r11
            java.lang.Object r3 = r3.a(r1, r7, r5)
            if (r3 != r6) goto L86
            goto L17b
        L86:
            r13 = r2
            r2 = r0
            r0 = r13
            goto L5a
        L8a:
            Z2.z0 r3 = (Z2.C2792z0) r3
            java.lang.String r1 = "appwidget"
            java.lang.Object r1 = r13.getSystemService(r1)
            java.lang.String r7 = "null cannot be cast to non-null type android.appwidget.AppWidgetManager"
            kotlin.jvm.internal.l.e(r1, r7)
            android.appwidget.AppWidgetManager r1 = (android.appwidget.AppWidgetManager) r1
            r2.getClass()     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            Z2.i r11 = r2.f27797f
            int r14 = r11.f27770a     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            android.appwidget.AppWidgetProviderInfo r14 = r1.getAppWidgetInfo(r14)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            if (r14 == 0) goto L11f
            android.content.ComponentName r4 = r14.provider     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r14 = r0
            Z2.a1 r14 = (Z2.a1) r14     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            Z2.M0.c(r14)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            java.util.LinkedHashMap r14 = Z2.M0.f(r0)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r2.l = r14     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            int r14 = r11.f27770a     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r15 = r0
            Z2.a1 r15 = (Z2.a1) r15     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            int r17 = r3.a(r0)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            Z2.f0 r0 = r2.f27796e     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r0.getClass()     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            Z2.t0 r0 = new Z2.t0     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            android.content.ComponentName r10 = new android.content.ComponentName     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            java.lang.Class<androidx.glance.appwidget.action.ActionTrampolineActivity> r8 = androidx.glance.appwidget.action.ActionTrampolineActivity.class
            r10.<init>(r13, r8)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            android.content.ComponentName r8 = new android.content.ComponentName     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            java.lang.Class<androidx.glance.appwidget.action.InvisibleActionTrampolineActivity> r9 = androidx.glance.appwidget.action.InvisibleActionTrampolineActivity.class
            r8.<init>(r13, r9)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            android.content.ComponentName r9 = new android.content.ComponentName     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            java.lang.Class<androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver> r12 = androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.class
            r9.<init>(r13, r12)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            android.content.ComponentName r12 = new android.content.ComponentName     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            java.lang.Class<androidx.glance.appwidget.GlanceRemoteViewsService> r7 = androidx.glance.appwidget.GlanceRemoteViewsService.class
            r12.<init>(r13, r7)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r0.<init>(r10, r8, r9, r12)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r19 = r0
            r16 = r3
            r18 = r4
            android.widget.RemoteViews r0 = Z2.d1.f(r13, r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Throwable -> L118 java.util.concurrent.CancellationException -> L11c
            r3 = r16
            boolean r4 = r2.f27800i     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            if (r4 == 0) goto Lfe
            int r4 = r11.f27770a     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r1.updateAppWidget(r4, r0)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            goto Lfe
        Lf9:
            r0 = move-exception
            goto L137
        Lfb:
            r1 = 0
            goto L16c
        Lfe:
            Qj.y0 r1 = r2.f27804n     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r1.setValue(r0)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r1 = 0
            r5.f27813a = r1
            r5.f27814b = r1
            r5.f27815c = r1
            r0 = 2
            r5.f27818f = r0
            java.lang.Object r0 = r3.b(r5)
            if (r0 != r6) goto L114
            goto L17b
        L114:
            Z2.n1.a()
            goto L17c
        L118:
            r0 = move-exception
            r3 = r16
            goto L137
        L11c:
            r3 = r16
            goto Lfb
        L11f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            int r1 = r11.f27770a     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r0.append(r1)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
            throw r1     // Catch: java.lang.Throwable -> Lf9 java.util.concurrent.CancellationException -> Lfb
        L137:
            boolean r1 = r2.f27800i     // Catch: java.lang.Throwable -> L156
            if (r1 == 0) goto L155
            Z2.i r1 = r2.f27797f     // Catch: java.lang.Throwable -> L156
            int r4 = r1.f27770a     // Catch: java.lang.Throwable -> L156
            Z2.f0 r2 = r2.f27796e     // Catch: java.lang.Throwable -> L156
            r2.d(r13, r1, r4, r0)     // Catch: java.lang.Throwable -> L156
            r1 = 0
            r5.f27813a = r1
            r5.f27814b = r1
            r5.f27815c = r1
            r1 = 4
            r5.f27818f = r1
            java.lang.Object r0 = r3.b(r5)
            if (r0 != r6) goto L114
            goto L17b
        L155:
            throw r0     // Catch: java.lang.Throwable -> L156
        L156:
            r0 = move-exception
            r5.f27813a = r0
            r1 = 0
            r5.f27814b = r1
            r5.f27815c = r1
            r1 = 5
            r5.f27818f = r1
            java.lang.Object r1 = r3.b(r5)
            if (r1 != r6) goto L168
            goto L17b
        L168:
            Z2.n1.a()
            throw r0
        L16c:
            r5.f27813a = r1
            r5.f27814b = r1
            r5.f27815c = r1
            r0 = 3
            r5.f27818f = r0
            java.lang.Object r0 = r3.b(r5)
            if (r0 != r6) goto L114
        L17b:
            return r6
        L17c:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
    }

    public static java.lang.Object k(Z2.C2764l r6, android.content.Context r7, java.lang.Object r8, p150gi.c r9) {
            boolean r0 = r9 instanceof Z2.C2768n
            if (r0 == 0) goto L13
            r0 = r9
            Z2.n r0 = (Z2.C2768n) r0
            int r1 = r0.f27827d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27827d = r1
            goto L18
        L13:
            Z2.n r0 = new Z2.n
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f27825b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27827d
            java.lang.String r3 = "Cannot create a mutable snapshot of an read-only snapshot"
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            Z2.l r6 = r0.f27824a
            p020ai.r.b(r9)
            goto L51
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            p020ai.r.b(r9)
            boolean r9 = r8 instanceof Z2.C2764l.c
            if (r9 == 0) goto L90
            Z2.f0 r8 = r6.f27796e
            k3.h r8 = r8.f27754b
            if (r8 == 0) goto L50
            r0.f27824a = r6
            r0.f27827d = r4
            k3.a r9 = r6.f27798g
            java.lang.String r2 = r6.f60082a
            java.lang.Object r9 = r9.a(r7, r8, r2, r0)
            if (r9 != r1) goto L51
            return r1
        L50:
            r9 = r5
        L51:
            M0.g r7 = M0.n.j()
            boolean r8 = r7 instanceof M0.C1640b
            if (r8 == 0) goto L5c
            M0.b r7 = (M0.C1640b) r7
            goto L5d
        L5c:
            r7 = r5
        L5d:
            if (r7 == 0) goto L8a
            M0.b r7 = r7.C(r5, r5)
            if (r7 == 0) goto L8a
            M0.g r8 = r7.j()     // Catch: java.lang.Throwable -> L7f
            z0.C0 r6 = r6.f27801j     // Catch: java.lang.Throwable -> L81
            r6.setValue(r9)     // Catch: java.lang.Throwable -> L81
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L81
            M0.g.q(r8)     // Catch: java.lang.Throwable -> L7f
            M0.i r6 = r7.w()     // Catch: java.lang.Throwable -> L7f
            r6.a()     // Catch: java.lang.Throwable -> L7f
            r7.c()
            goto L179
        L7f:
            r6 = move-exception
            goto L86
        L81:
            r6 = move-exception
            M0.g.q(r8)     // Catch: java.lang.Throwable -> L7f
            throw r6     // Catch: java.lang.Throwable -> L7f
        L86:
            r7.c()
            throw r6
        L8a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        L90:
            boolean r7 = r8 instanceof Z2.C2764l.b
            if (r7 == 0) goto Ld7
            M0.g r7 = M0.n.j()
            boolean r9 = r7 instanceof M0.C1640b
            if (r9 == 0) goto L9f
            M0.b r7 = (M0.C1640b) r7
            goto La0
        L9f:
            r7 = r5
        La0:
            if (r7 == 0) goto Ld1
            M0.b r7 = r7.C(r5, r5)
            if (r7 == 0) goto Ld1
            M0.g r9 = r7.j()     // Catch: java.lang.Throwable -> Lc6
            Z2.l$b r8 = (Z2.C2764l.b) r8     // Catch: java.lang.Throwable -> Lc8
            android.os.Bundle r8 = r8.f27806a     // Catch: java.lang.Throwable -> Lc8
            z0.C0 r6 = r6.f27802k     // Catch: java.lang.Throwable -> Lc8
            r6.setValue(r8)     // Catch: java.lang.Throwable -> Lc8
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc8
            M0.g.q(r9)     // Catch: java.lang.Throwable -> Lc6
            M0.i r6 = r7.w()     // Catch: java.lang.Throwable -> Lc6
            r6.a()     // Catch: java.lang.Throwable -> Lc6
            r7.c()
            goto L179
        Lc6:
            r6 = move-exception
            goto Lcd
        Lc8:
            r6 = move-exception
            M0.g.q(r9)     // Catch: java.lang.Throwable -> Lc6
            throw r6     // Catch: java.lang.Throwable -> Lc6
        Lcd:
            r7.c()
            throw r6
        Ld1:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        Ld7:
            boolean r7 = r8 instanceof Z2.C2764l.a
            if (r7 == 0) goto L168
            M0.g r7 = M0.n.j()
            boolean r9 = r7 instanceof M0.C1640b
            if (r9 == 0) goto Le6
            M0.b r7 = (M0.C1640b) r7
            goto Le7
        Le6:
            r7 = r5
        Le7:
            if (r7 == 0) goto L162
            M0.b r7 = r7.C(r5, r5)
            if (r7 == 0) goto L162
            M0.g r9 = r7.j()     // Catch: java.lang.Throwable -> L158
            java.lang.Object r0 = r6.l     // Catch: java.lang.Throwable -> L11a
            r1 = r8
            Z2.l$a r1 = (Z2.C2764l.a) r1     // Catch: java.lang.Throwable -> L11a
            java.lang.String r1 = r1.f27805a     // Catch: java.lang.Throwable -> L11a
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L11a
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L11a
            if (r0 == 0) goto L11e
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L11a
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L11a
        L108:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L11a
            if (r1 == 0) goto L11c
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L11a
            Y2.e r1 = (Y2.e) r1     // Catch: java.lang.Throwable -> L11a
            oi.a<kotlin.Unit> r1 = r1.f26605b     // Catch: java.lang.Throwable -> L11a
            r1.invoke()     // Catch: java.lang.Throwable -> L11a
            goto L108
        L11a:
            r6 = move-exception
            goto L15a
        L11c:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11a
        L11e:
            M0.g.q(r9)     // Catch: java.lang.Throwable -> L158
            M0.i r9 = r7.w()     // Catch: java.lang.Throwable -> L158
            r9.a()     // Catch: java.lang.Throwable -> L158
            r7.c()
            if (r5 != 0) goto L179
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "Triggering Action("
            r7.<init>(r9)
            Z2.l$a r8 = (Z2.C2764l.a) r8
            java.lang.String r8 = r8.f27805a
            r7.append(r8)
            java.lang.String r8 = ") for session("
            r7.append(r8)
            java.lang.String r6 = r6.f60082a
            r7.append(r6)
            java.lang.String r6 = ") failed"
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "AppWidgetSession"
            int r6 = android.util.Log.w(r7, r6)
            Nj.K.c(r6)
            goto L179
        L158:
            r6 = move-exception
            goto L15e
        L15a:
            M0.g.q(r9)     // Catch: java.lang.Throwable -> L158
            throw r6     // Catch: java.lang.Throwable -> L158
        L15e:
            r7.c()
            throw r6
        L162:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        L168:
            boolean r6 = r8 instanceof Z2.C2764l.d
            if (r6 == 0) goto L17c
            Z2.l$d r8 = (Z2.C2764l.d) r8
            Nj.t0 r6 = r8.f27808a
            boolean r7 = r6.isActive()
            if (r7 == 0) goto L179
            r6.z0()
        L179:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L17c:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "Sent unrecognized event type "
            r7.<init>(r9)
            java.lang.Class r8 = r8.getClass()
            r7.append(r8)
            java.lang.String r8 = " to AppWidgetSession"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }

    public static java.lang.Object l(Z2.C2764l r7, java.util.ArrayList r8, p150gi.c r9) {
            boolean r0 = r9 instanceof Z2.C2772p
            if (r0 == 0) goto L13
            r0 = r9
            Z2.p r0 = (Z2.C2772p) r0
            int r1 = r0.f27862h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27862h = r1
            goto L18
        L13:
            Z2.p r0 = new Z2.p
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f27860f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27862h
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            int r7 = r0.f27859e
            int r8 = r0.f27858d
            java.util.List r2 = r0.f27857c
            java.util.List r2 = (java.util.List) r2
            Z2.l r4 = r0.f27856b
            Z2.l r5 = r0.f27855a
            p020ai.r.b(r9)
            goto Lb0
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            p020ai.r.b(r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r2 = r8.iterator()
        L48:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r2.next()
            boolean r5 = r4 instanceof Z2.C2764l.a
            if (r5 == 0) goto L48
            r9.add(r4)
            goto L48
        L5a:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r8 = r8.iterator()
        L63:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L75
            java.lang.Object r4 = r8.next()
            boolean r5 = r4 instanceof Z2.C2764l.b
            if (r5 == 0) goto L63
            r2.add(r4)
            goto L63
        L75:
            java.lang.Object r8 = p042bi.v.m0(r2)
            Z2.l$b r8 = (Z2.C2764l.b) r8
            if (r8 == 0) goto L80
            android.os.Bundle r8 = r8.f27806a
            goto L81
        L80:
            r8 = 0
        L81:
            Z2.l r2 = new Z2.l
            Z2.f0 r4 = r7.f27796e
            Z2.i r7 = r7.f27797f
            r2.<init>(r4, r7, r8)
            int r7 = r9.size()
            r8 = 0
            r4 = r2
            r5 = r4
            r2 = r9
        L92:
            if (r8 >= r7) goto Lb2
            java.lang.Object r9 = r2.get(r8)
            Z2.l$a r9 = (Z2.C2764l.a) r9
            r0.f27855a = r5
            r0.f27856b = r4
            r6 = r2
            java.util.List r6 = (java.util.List) r6
            r0.f27857c = r6
            r0.f27858d = r8
            r0.f27859e = r7
            r0.f27862h = r3
            java.lang.Object r9 = r4.i(r9, r0)
            if (r9 != r1) goto Lb0
            return r1
        Lb0:
            int r8 = r8 + r3
            goto L92
        Lb2:
            return r5
    }

    @Override // p195j3.AbstractC5090j
    public final Z2.a1 a() {
            r1 = this;
            Z2.a1 r1 = new Z2.a1
            r0 = 50
            r1.<init>(r0)
            return r1
    }

    @Override // p195j3.AbstractC5090j
    public final void b() {
            r1 = this;
            Nj.t0 r1 = r1.f27803m
            r0 = 0
            r1.a(r0)
            return
    }

    @Override // p195j3.AbstractC5090j
    public final kotlin.Unit c(android.content.Context r3, java.lang.Throwable r4) {
            r2 = this;
            boolean r0 = r2.f27800i
            if (r0 == 0) goto L10
            Z2.i r0 = r2.f27797f
            int r1 = r0.f27770a
            Z2.f0 r2 = r2.f27796e
            r2.d(r3, r0, r1, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L10:
            throw r4
    }

    @Override // p195j3.AbstractC5090j
    public final java.lang.Object d(android.content.Context r1, X2.p r2, j3.x.a r3) {
            r0 = this;
            java.lang.Object r0 = j(r0, r1, r2, r3)
            return r0
    }

    @Override // p195j3.AbstractC5090j
    public final java.lang.Object e(android.content.Context r1, java.lang.Object r2, p195j3.C5089i r3) {
            r0 = this;
            java.lang.Object r0 = k(r0, r1, r2, r3)
            return r0
    }

    @Override // p195j3.AbstractC5090j
    public final H0.h f(android.content.Context r3) {
            r2 = this;
            Z2.j r0 = new Z2.j
            r1 = 0
            r0.<init>(r3, r1, r2)
            H0.h r2 = new H0.h
            r3 = -650544734(0xffffffffd93979a2, float:-3.262913E15)
            r1 = 1
            r2.<init>(r3, r0, r1)
            return r2
    }

    @Override // p195j3.AbstractC5090j
    public final java.lang.Object h(java.util.ArrayList r1, p195j3.o r2) {
            r0 = this;
            java.lang.Object r0 = l(r0, r1, r2)
            return r0
    }

    public final java.lang.Object m(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof Z2.C2774q
            if (r0 == 0) goto L13
            r0 = r6
            Z2.q r0 = (Z2.C2774q) r0
            int r1 = r0.f27869d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27869d = r1
            goto L18
        L13:
            Z2.q r0 = new Z2.q
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f27867b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27869d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            Z2.l$d r5 = r0.f27866a
            p020ai.r.b(r6)
            goto L4c
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r6)
            Z2.l$d r6 = new Z2.l$d
            Nj.t0 r2 = r5.f27803m
            Nj.t0 r4 = new Nj.t0
            r4.<init>(r2)
            r6.<init>(r4)
            r0.f27866a = r6
            r0.f27869d = r3
            java.lang.Object r5 = r5.i(r6, r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r5 = r6
        L4c:
            Nj.t0 r5 = r5.f27808a
            return r5
    }
}
