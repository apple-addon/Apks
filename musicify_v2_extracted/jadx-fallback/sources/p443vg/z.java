package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f77865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p443vg.E f77866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Re.C3 f77867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f77868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p443vg.A f77869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p443vg.A f77870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f77871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p443vg.u f77872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p443vg.K f77873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bg.g f77874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final G8.p f77875k;
    public final J4.P0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p443vg.C6357l f77876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p385sg.c f77877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p385sg.h f77878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p462wg.i f77879p;

    public z(p229kg.f r1, p443vg.K r2, p385sg.c r3, p443vg.E r4, G8.p r5, J4.P0 r6, Bg.g r7, p443vg.C6357l r8, p385sg.h r9, p462wg.i r10) {
            r0 = this;
            r0.<init>()
            r0.f77866b = r4
            r1.a()
            android.content.Context r1 = r1.f62893a
            r0.f77865a = r1
            r0.f77873i = r2
            r0.f77877n = r3
            r0.f77875k = r5
            r0.l = r6
            r0.f77874j = r7
            r0.f77876m = r8
            r0.f77878o = r9
            r0.f77879p = r10
            long r1 = java.lang.System.currentTimeMillis()
            r0.f77868d = r1
            Re.C3 r1 = new Re.C3
            r1.<init>()
            r0.f77867c = r1
            return
    }

    public final void a(Dg.h r6) {
            r5 = this;
            p462wg.i.a()
            p462wg.i.a()
            vg.A r0 = r5.f77869e
            r0.getClass()
            java.lang.String r1 = r0.f77743a     // Catch: java.io.IOException -> L1c
            Bg.g r0 = r0.f77744b     // Catch: java.io.IOException -> L1c
            r0.getClass()     // Catch: java.io.IOException -> L1c
            java.io.File r2 = new java.io.File     // Catch: java.io.IOException -> L1c
            java.io.File r0 = r0.f1436c     // Catch: java.io.IOException -> L1c
            r2.<init>(r0, r1)     // Catch: java.io.IOException -> L1c
            r2.createNewFile()     // Catch: java.io.IOException -> L1c
        L1c:
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 2
            android.util.Log.isLoggable(r0, r1)
            G8.p r2 = r5.f77875k     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            vg.y r3 = new vg.y     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            r2.a(r3)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            vg.u r2 = r5.f77872h     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            r2.f()     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            Dg.d r2 = r6.b()     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            Dg.d$a r2 = r2.f2868b     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            boolean r2 = r2.f2873a     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            if (r2 == 0) goto L87
            vg.u r2 = r5.f77872h     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            r2.getClass()     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            p462wg.i.a()     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            vg.D r3 = r2.f77850n     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            r4 = 1
            if (r3 == 0) goto L52
            java.util.concurrent.atomic.AtomicBoolean r3 = r3.f77756e     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            boolean r3 = r3.get()     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            if (r3 == 0) goto L52
            r3 = r4
            goto L53
        L52:
            r3 = 0
        L53:
            if (r3 == 0) goto L56
            goto L5f
        L56:
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            r2.b(r4, r6, r4)     // Catch: java.lang.Exception -> L5f java.lang.Throwable -> L85
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
        L5f:
            vg.u r0 = r5.f77872h     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            java.util.concurrent.atomic.AtomicReference<Ve.l<Dg.d>> r6 = r6.f2888i     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            Ve.l r6 = (Ve.l) r6     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            Ve.F r6 = r6.f24187a     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            r0.g(r6)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            p462wg.i.a()
            vg.A r5 = r5.f77869e     // Catch: java.lang.Exception -> Lbe
            java.lang.String r6 = r5.f77743a     // Catch: java.lang.Exception -> Lbe
            Bg.g r5 = r5.f77744b     // Catch: java.lang.Exception -> Lbe
            r5.getClass()     // Catch: java.lang.Exception -> Lbe
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> Lbe
            java.io.File r5 = r5.f1436c     // Catch: java.lang.Exception -> Lbe
            r0.<init>(r5, r6)     // Catch: java.lang.Exception -> Lbe
        L81:
            r0.delete()     // Catch: java.lang.Exception -> Lbe
            goto Lbe
        L85:
            r6 = move-exception
            goto L93
        L87:
            r6 = 3
            android.util.Log.isLoggable(r0, r6)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            java.lang.RuntimeException r6 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            java.lang.String r0 = "Collection of crash reports disabled in Crashlytics settings."
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
            throw r6     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> Laa
        L93:
            p462wg.i.a()
            vg.A r5 = r5.f77869e     // Catch: java.lang.Exception -> La9
            java.lang.String r0 = r5.f77743a     // Catch: java.lang.Exception -> La9
            Bg.g r5 = r5.f77744b     // Catch: java.lang.Exception -> La9
            r5.getClass()     // Catch: java.lang.Exception -> La9
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> La9
            java.io.File r5 = r5.f1436c     // Catch: java.lang.Exception -> La9
            r1.<init>(r5, r0)     // Catch: java.lang.Exception -> La9
            r1.delete()     // Catch: java.lang.Exception -> La9
        La9:
            throw r6
        Laa:
            p462wg.i.a()
            vg.A r5 = r5.f77869e     // Catch: java.lang.Exception -> Lbe
            java.lang.String r6 = r5.f77743a     // Catch: java.lang.Exception -> Lbe
            Bg.g r5 = r5.f77744b     // Catch: java.lang.Exception -> Lbe
            r5.getClass()     // Catch: java.lang.Exception -> Lbe
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> Lbe
            java.io.File r5 = r5.f1436c     // Catch: java.lang.Exception -> Lbe
            r0.<init>(r5, r6)     // Catch: java.lang.Exception -> Lbe
            goto L81
        Lbe:
            return
    }

    public final void b(java.lang.Boolean r3) {
            r2 = this;
            vg.E r2 = r2.f77866b
            monitor-enter(r2)
            if (r3 == 0) goto L7
            r0 = r3
            goto L12
        L7:
            kg.f r0 = r2.f77758b     // Catch: java.lang.Throwable -> L58
            r0.a()     // Catch: java.lang.Throwable -> L58
            android.content.Context r0 = r0.f62893a     // Catch: java.lang.Throwable -> L58
            java.lang.Boolean r0 = r2.a(r0)     // Catch: java.lang.Throwable -> L58
        L12:
            r2.f77762f = r0     // Catch: java.lang.Throwable -> L58
            android.content.SharedPreferences r0 = r2.f77757a     // Catch: java.lang.Throwable -> L58
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L58
            java.lang.String r1 = "firebase_crashlytics_collection_enabled"
            if (r3 == 0) goto L26
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L58
            r0.putBoolean(r1, r3)     // Catch: java.lang.Throwable -> L58
            goto L29
        L26:
            r0.remove(r1)     // Catch: java.lang.Throwable -> L58
        L29:
            r0.apply()     // Catch: java.lang.Throwable -> L58
            java.lang.Object r3 = r2.f77759c     // Catch: java.lang.Throwable -> L58
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L58
            boolean r0 = r2.b()     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L45
            boolean r0 = r2.f77761e     // Catch: java.lang.Throwable -> L43
            if (r0 != 0) goto L53
            Ve.l<java.lang.Void> r0 = r2.f77760d     // Catch: java.lang.Throwable -> L43
            r1 = 0
            r0.d(r1)     // Catch: java.lang.Throwable -> L43
            r0 = 1
            r2.f77761e = r0     // Catch: java.lang.Throwable -> L43
            goto L53
        L43:
            r0 = move-exception
            goto L56
        L45:
            boolean r0 = r2.f77761e     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L53
            Ve.l r0 = new Ve.l     // Catch: java.lang.Throwable -> L43
            r0.<init>()     // Catch: java.lang.Throwable -> L43
            r2.f77760d = r0     // Catch: java.lang.Throwable -> L43
            r0 = 0
            r2.f77761e = r0     // Catch: java.lang.Throwable -> L43
        L53:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L43
            monitor-exit(r2)
            return
        L56:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L43
            throw r0     // Catch: java.lang.Throwable -> L58
        L58:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L58
            throw r3
    }

    public final void c(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            wg.i r0 = r2.f77879p
            wg.b r0 = r0.f82338a
            vg.v r1 = new vg.v
            r1.<init>(r2, r3, r4)
            r0.a(r1)
            return
    }
}
