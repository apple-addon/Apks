package T5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Q5.g, N5.InterfaceC1651b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f21139k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N5.Z f21140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V5.b f21141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f21142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public U5.r f21143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashMap f21144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.HashMap f21145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.HashMap f21146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Q5.i f21147h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.work.impl.foreground.SystemForegroundService f21148j;

    static {
            java.lang.String r0 = "SystemFgDispatcher"
            M5.r.b(r0)
            return
    }

    public b(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f21142c = r0
            N5.Z r3 = N5.Z.f(r3)
            r2.f21140a = r3
            V5.b r0 = r3.f13012d
            r2.f21141b = r0
            r0 = 0
            r2.f21143d = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.f21144e = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f21146g = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f21145f = r0
            Q5.i r0 = new Q5.i
            S5.p r1 = r3.f13018j
            r0.<init>(r1)
            r2.f21147h = r0
            N5.p r3 = r3.f13014f
            r3.a(r2)
            return
    }

    public static android.content.Intent a(android.content.Context r2, U5.r r3, M5.k r4) {
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<androidx.work.impl.foreground.SystemForegroundService> r1 = androidx.work.impl.foreground.SystemForegroundService.class
            r0.<init>(r2, r1)
            java.lang.String r2 = "ACTION_START_FOREGROUND"
            r0.setAction(r2)
            java.lang.String r2 = "KEY_WORKSPEC_ID"
            java.lang.String r1 = r3.f22155a
            r0.putExtra(r2, r1)
            java.lang.String r2 = "KEY_GENERATION"
            int r3 = r3.f22156b
            r0.putExtra(r2, r3)
            int r2 = r4.f12268a
            java.lang.String r3 = "KEY_NOTIFICATION_ID"
            r0.putExtra(r3, r2)
            java.lang.String r2 = "KEY_FOREGROUND_SERVICE_TYPE"
            int r3 = r4.f12269b
            r0.putExtra(r2, r3)
            android.app.Notification r2 = r4.f12270c
            java.lang.String r3 = "KEY_NOTIFICATION"
            r0.putExtra(r3, r2)
            return r0
    }

    public final void b(android.content.Intent r7) {
            r6 = this;
            androidx.work.impl.foreground.SystemForegroundService r0 = r6.f21148j
            if (r0 == 0) goto L8c
            java.lang.String r0 = "KEY_NOTIFICATION_ID"
            r1 = 0
            int r0 = r7.getIntExtra(r0, r1)
            java.lang.String r2 = "KEY_FOREGROUND_SERVICE_TYPE"
            int r2 = r7.getIntExtra(r2, r1)
            java.lang.String r3 = "KEY_WORKSPEC_ID"
            java.lang.String r3 = r7.getStringExtra(r3)
            java.lang.String r4 = "KEY_GENERATION"
            int r4 = r7.getIntExtra(r4, r1)
            U5.r r5 = new U5.r
            r5.<init>(r3, r4)
            java.lang.String r3 = "KEY_NOTIFICATION"
            android.os.Parcelable r7 = r7.getParcelableExtra(r3)
            android.app.Notification r7 = (android.app.Notification) r7
            M5.r r3 = M5.r.a()
            r3.getClass()
            if (r7 == 0) goto L84
            M5.k r3 = new M5.k
            r3.<init>(r0, r2, r7)
            java.util.LinkedHashMap r2 = r6.f21144e
            r2.put(r5, r3)
            U5.r r4 = r6.f21143d
            java.lang.Object r4 = r2.get(r4)
            M5.k r4 = (M5.k) r4
            if (r4 != 0) goto L4a
            r6.f21143d = r5
            goto L78
        L4a:
            androidx.work.impl.foreground.SystemForegroundService r3 = r6.f21148j
            android.app.NotificationManager r3 = r3.f34081d
            r3.notify(r0, r7)
            java.util.Set r7 = r2.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L59:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            M5.k r0 = (M5.k) r0
            int r0 = r0.f12269b
            r1 = r1 | r0
            goto L59
        L6f:
            M5.k r3 = new M5.k
            android.app.Notification r7 = r4.f12270c
            int r0 = r4.f12268a
            r3.<init>(r0, r1, r7)
        L78:
            androidx.work.impl.foreground.SystemForegroundService r6 = r6.f21148j
            android.app.Notification r7 = r3.f12270c
            int r0 = r3.f12268a
            int r1 = r3.f12269b
            r6.b(r0, r1, r7)
            return
        L84:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Notification passed in the intent was null."
            r6.<init>(r7)
            throw r6
        L8c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "handleNotify was called on the destroyed dispatcher"
            r6.<init>(r7)
            throw r6
    }

    @Override // Q5.g
    public final void c(U5.z r4, Q5.b r5) {
            r3 = this;
            boolean r0 = r5 instanceof Q5.b.C0167b
            if (r0 == 0) goto L2a
            M5.r r0 = M5.r.a()
            r0.getClass()
            U5.r r4 = Gj.f.j(r4)
            Q5.b$b r5 = (Q5.b.C0167b) r5
            int r5 = r5.f15659a
            N5.Z r3 = r3.f21140a
            r3.getClass()
            androidx.work.impl.utils.o r0 = new androidx.work.impl.utils.o
            N5.v r1 = new N5.v
            r1.<init>(r4)
            r4 = 1
            N5.p r2 = r3.f13014f
            r0.<init>(r2, r1, r4, r5)
            V5.b r3 = r3.f13012d
            r3.c(r0)
        L2a:
            return
    }

    @Override // N5.InterfaceC1651b
    public final void d(U5.r r6, boolean r7) {
            r5 = this;
            java.lang.Object r7 = r5.f21142c
            monitor-enter(r7)
            java.util.HashMap r0 = r5.f21145f     // Catch: java.lang.Throwable -> L17
            java.lang.Object r0 = r0.remove(r6)     // Catch: java.lang.Throwable -> L17
            U5.z r0 = (U5.z) r0     // Catch: java.lang.Throwable -> L17
            r1 = 0
            if (r0 == 0) goto L1a
            java.util.HashMap r0 = r5.f21146g     // Catch: java.lang.Throwable -> L17
            java.lang.Object r0 = r0.remove(r6)     // Catch: java.lang.Throwable -> L17
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0     // Catch: java.lang.Throwable -> L17
            goto L1b
        L17:
            r5 = move-exception
            goto L97
        L1a:
            r0 = r1
        L1b:
            if (r0 == 0) goto L20
            r0.a(r1)     // Catch: java.lang.Throwable -> L17
        L20:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L17
            java.util.LinkedHashMap r7 = r5.f21144e
            java.lang.Object r7 = r7.remove(r6)
            M5.k r7 = (M5.k) r7
            U5.r r0 = r5.f21143d
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7f
            java.util.LinkedHashMap r0 = r5.f21144e
            int r0 = r0.size()
            if (r0 <= 0) goto L7d
            java.util.LinkedHashMap r0 = r5.f21144e
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
        L49:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L56
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            goto L49
        L56:
            java.lang.Object r0 = r1.getKey()
            U5.r r0 = (U5.r) r0
            r5.f21143d = r0
            androidx.work.impl.foreground.SystemForegroundService r0 = r5.f21148j
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r1.getValue()
            M5.k r0 = (M5.k) r0
            androidx.work.impl.foreground.SystemForegroundService r1 = r5.f21148j
            int r2 = r0.f12268a
            int r3 = r0.f12269b
            android.app.Notification r4 = r0.f12270c
            r1.b(r2, r3, r4)
            androidx.work.impl.foreground.SystemForegroundService r1 = r5.f21148j
            int r0 = r0.f12268a
            android.app.NotificationManager r1 = r1.f34081d
            r1.cancel(r0)
            goto L7f
        L7d:
            r5.f21143d = r1
        L7f:
            androidx.work.impl.foreground.SystemForegroundService r5 = r5.f21148j
            if (r7 == 0) goto L96
            if (r5 == 0) goto L96
            M5.r r0 = M5.r.a()
            r6.toString()
            r0.getClass()
            int r6 = r7.f12268a
            android.app.NotificationManager r5 = r5.f34081d
            r5.cancel(r6)
        L96:
            return
        L97:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L17
            throw r5
    }

    public final void e() {
            r4 = this;
            r0 = 0
            r4.f21148j = r0
            java.lang.Object r1 = r4.f21142c
            monitor-enter(r1)
            java.util.HashMap r2 = r4.f21146g     // Catch: java.lang.Throwable -> L20
            java.util.Collection r2 = r2.values()     // Catch: java.lang.Throwable -> L20
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L20
        L10:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L22
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L20
            Nj.r0 r3 = (Nj.InterfaceC1721r0) r3     // Catch: java.lang.Throwable -> L20
            r3.a(r0)     // Catch: java.lang.Throwable -> L20
            goto L10
        L20:
            r4 = move-exception
            goto L34
        L22:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            N5.Z r0 = r4.f21140a
            N5.p r0 = r0.f13014f
            java.lang.Object r2 = r0.f13109k
            monitor-enter(r2)
            java.util.ArrayList r0 = r0.f13108j     // Catch: java.lang.Throwable -> L31
            r0.remove(r4)     // Catch: java.lang.Throwable -> L31
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L31
            return
        L31:
            r4 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L31
            throw r4
        L34:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            throw r4
    }

    public final void f(int r8, int r9) {
            r7 = this;
            M5.r r0 = M5.r.a()
            r0.getClass()
            java.util.LinkedHashMap r0 = r7.f21144e
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r1 = r0.hasNext()
            r2 = 1
            if (r1 == 0) goto L47
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getValue()
            M5.k r3 = (M5.k) r3
            int r3 = r3.f12269b
            if (r3 != r9) goto L11
            java.lang.Object r1 = r1.getKey()
            U5.r r1 = (U5.r) r1
            N5.Z r3 = r7.f21140a
            r3.getClass()
            androidx.work.impl.utils.o r4 = new androidx.work.impl.utils.o
            N5.v r5 = new N5.v
            r5.<init>(r1)
            N5.p r1 = r3.f13014f
            r6 = -128(0xffffffffffffff80, float:NaN)
            r4.<init>(r1, r5, r2, r6)
            V5.b r1 = r3.f13012d
            r1.c(r4)
            goto L11
        L47:
            androidx.work.impl.foreground.SystemForegroundService r7 = r7.f21148j
            if (r7 == 0) goto L5a
            r7.f34079b = r2
            M5.r r9 = M5.r.a()
            r9.getClass()
            r7.stopForeground(r2)
            r7.stopSelf(r8)
        L5a:
            return
    }
}
