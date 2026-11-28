package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K2 extends Re.AbstractC1932j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Re.ServiceConnectionC1955n3 f17446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Re.U f17447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile java.lang.Boolean f17448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Re.Q2 f17449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Re.L3 f17450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayList f17451h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Re.C1900c3 f17452j;

    public K2(Re.R0 r3) {
            r2 = this;
            r2.<init>(r3)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f17451h = r0
            Re.L3 r0 = new Re.L3
            se.a r1 = r3.f17572H
            r0.<init>(r1)
            r2.f17450g = r0
            Re.n3 r0 = new Re.n3
            r0.<init>(r2)
            r2.f17446c = r0
            Re.Q2 r0 = new Re.Q2
            r0.<init>(r2, r3)
            r2.f17449f = r0
            Re.c3 r0 = new Re.c3
            r0.<init>(r2, r3)
            r2.f17452j = r0
            return
    }

    public final void A() {
            r3 = this;
            r3.g()
            Re.L3 r0 = r3.f17450g
            se.a r1 = r0.f17474a
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.f17475b = r1
            Re.S<java.lang.Long> r0 = Re.I.f17342X
            r1 = 0
            java.lang.Object r0 = r0.a(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            Re.Q2 r3 = r3.f17449f
            r3.b(r0)
            return
    }

    public final Re.k4 B(boolean r49) {
            r48 = this;
            r0 = r48
            Re.R0 r1 = r0.f18141a
            Re.b0 r1 = r1.o()
            r2 = 0
            if (r49 == 0) goto La5
            Re.m0 r0 = r0.j()
            Re.x0 r3 = r0.d()
            Re.B0 r3 = r3.f18200f
            r4 = 0
            if (r3 != 0) goto L1a
            goto La2
        L1a:
            Re.x0 r0 = r0.d()
            Re.B0 r0 = r0.f18200f
            Re.x0 r3 = r0.f17184e
            r3.g()
            r3.g()
            Re.x0 r5 = r0.f17184e
            android.content.SharedPreferences r5 = r5.q()
            java.lang.String r6 = r0.f17180a
            r7 = 0
            long r5 = r5.getLong(r6, r7)
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 != 0) goto L3f
            r0.a()
            r5 = r7
            goto L4f
        L3f:
            Re.R0 r9 = r3.f18141a
            se.a r9 = r9.f17572H
            r9.getClass()
            long r9 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r9
            long r5 = java.lang.Math.abs(r5)
        L4f:
            long r9 = r0.f17183d
            int r11 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r11 >= 0) goto L57
        L55:
            r0 = r4
            goto L8b
        L57:
            r11 = 1
            long r9 = r9 << r11
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 <= 0) goto L61
            r0.a()
            goto L55
        L61:
            android.content.SharedPreferences r5 = r3.q()
            java.lang.String r6 = r0.f17182c
            java.lang.String r5 = r5.getString(r6, r4)
            android.content.SharedPreferences r3 = r3.q()
            java.lang.String r6 = r0.f17181b
            long r9 = r3.getLong(r6, r7)
            r0.a()
            if (r5 == 0) goto L89
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 > 0) goto L7f
            goto L89
        L7f:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Long r3 = java.lang.Long.valueOf(r9)
            r0.<init>(r5, r3)
            goto L8b
        L89:
            android.util.Pair<java.lang.String, java.lang.Long> r0 = Re.C2001x0.f18183c0
        L8b:
            if (r0 == 0) goto La2
            android.util.Pair<java.lang.String, java.lang.Long> r3 = Re.C2001x0.f18183c0
            if (r0 != r3) goto L92
            goto La2
        L92:
            java.lang.Object r3 = r0.second
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.Object r0 = r0.first
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r4 = ":"
            java.lang.String r4 = J3.C1334e.a(r3, r4, r0)
        La2:
            r16 = r4
            goto La7
        La5:
            r16 = r2
        La7:
            r1.g()
            Re.k4 r5 = new Re.k4
            java.lang.String r6 = r1.p()
            java.lang.String r7 = r1.q()
            r1.n()
            java.lang.String r8 = r1.f17716d
            r1.n()
            int r0 = r1.f17717e
            long r9 = (long) r0
            r1.n()
            java.lang.String r0 = r1.f17718f
            p283ne.C5538m.h(r0)
            java.lang.String r11 = r1.f17718f
            r1.n()
            r1.g()
            long r3 = r1.f17720h
            r12 = 0
            int r0 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            r3 = 0
            Re.R0 r4 = r1.f18141a
            if (r0 != 0) goto L155
            Re.o4 r14 = r4.f17602x
            Re.R0.g(r14)
            android.content.Context r0 = r4.f17583a
            java.lang.String r15 = r0.getPackageName()
            r14.g()
            p283ne.C5538m.e(r15)
            android.content.pm.PackageManager r17 = r0.getPackageManager()
            r48 = r12
            java.security.MessageDigest r12 = Re.o4.u0()
            r18 = -1
            if (r12 != 0) goto L107
            Re.m0 r0 = r14.j()
            java.lang.String r12 = "Could not get MD5 instance"
            Re.o0 r0 = r0.f17991f
            r0.b(r12)
        L104:
            r12 = r18
            goto L152
        L107:
            if (r17 == 0) goto L150
            boolean r13 = r14.h0(r0, r15)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            if (r13 != 0) goto L150
            ue.b r0 = p423ue.c.a(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            Re.R0 r13 = r14.f18141a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            android.content.Context r13 = r13.f17583a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            java.lang.String r13 = r13.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            r15 = 64
            android.content.pm.PackageInfo r0 = r0.b(r15, r13)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            android.content.pm.Signature[] r0 = r0.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            if (r0 == 0) goto L139
            int r13 = r0.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            if (r13 <= 0) goto L139
            r0 = r0[r3]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            byte[] r0 = r0.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            byte[] r0 = r12.digest(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            long r18 = Re.o4.q(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            goto L104
        L137:
            r0 = move-exception
            goto L145
        L139:
            Re.m0 r0 = r14.j()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            Re.o0 r0 = r0.f17994j     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            java.lang.String r12 = "Could not get signatures"
            r0.b(r12)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L137
            goto L104
        L145:
            Re.m0 r12 = r14.j()
            java.lang.String r13 = "Package name not found"
            Re.o0 r12 = r12.f17991f
            r12.a(r0, r13)
        L150:
            r12 = r48
        L152:
            r1.f17720h = r12
            goto L157
        L155:
            r48 = r12
        L157:
            long r14 = r1.f17720h
            boolean r17 = r4.i()
            android.content.Context r0 = r4.f17583a
            Re.x0 r12 = r1.d()
            boolean r12 = r12.f18189U
            r13 = 1
            r18 = r12 ^ 1
            r1.g()
            boolean r12 = r4.i()
            Re.j r13 = r4.f17595g
            if (r12 != 0) goto L178
        L173:
            r21 = r5
        L175:
            r12 = r2
            goto L1ea
        L178:
            com.google.android.gms.internal.measurement.S5 r12 = com.google.android.gms.internal.measurement.S5.f53598b
            r12.get()
            Re.S<java.lang.Boolean> r12 = Re.I.f17307F0
            boolean r12 = r13.r(r2, r12)
            if (r12 == 0) goto L191
            Re.m0 r0 = r1.j()
            java.lang.String r12 = "Disabled IID for tests."
            Re.o0 r0 = r0.f17987H
            r0.b(r12)
            goto L173
        L191:
            java.lang.ClassLoader r12 = r0.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L1b5
            java.lang.String r3 = "com.google.firebase.analytics.FirebaseAnalytics"
            java.lang.Class r3 = r12.loadClass(r3)     // Catch: java.lang.ClassNotFoundException -> L1b5
            if (r3 != 0) goto L19e
            goto L173
        L19e:
            java.lang.String r12 = "getInstance"
            java.lang.Class<android.content.Context> r21 = android.content.Context.class
            java.lang.Class[] r2 = new java.lang.Class[]{r21}     // Catch: java.lang.Exception -> L1dc
            java.lang.reflect.Method r2 = r3.getDeclaredMethod(r12, r2)     // Catch: java.lang.Exception -> L1dc
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Exception -> L1dc
            r12 = 0
            java.lang.Object r0 = r2.invoke(r12, r0)     // Catch: java.lang.Exception -> L1dc
            if (r0 != 0) goto L1b9
        L1b5:
            r21 = r5
        L1b7:
            r2 = 0
            goto L175
        L1b9:
            java.lang.String r2 = "getFirebaseInstanceId"
            r21 = r5
            r12 = 0
            java.lang.Class[] r5 = new java.lang.Class[r12]     // Catch: java.lang.Exception -> L1d0
            java.lang.reflect.Method r2 = r3.getDeclaredMethod(r2, r5)     // Catch: java.lang.Exception -> L1d0
            java.lang.Object[] r3 = new java.lang.Object[r12]     // Catch: java.lang.Exception -> L1d0
            java.lang.Object r0 = r2.invoke(r0, r3)     // Catch: java.lang.Exception -> L1d0
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L1d0
            r2 = r0
            goto L175
        L1ce:
            r21 = r5
        L1d0:
            Re.m0 r0 = r1.j()
            java.lang.String r2 = "Failed to retrieve Firebase Instance Id"
            Re.o0 r0 = r0.l
            r0.b(r2)
            goto L1b7
        L1dc:
            r21 = r5
            Re.m0 r0 = r1.j()
            java.lang.String r2 = "Failed to obtain Firebase Analytics instance"
            Re.o0 r0 = r0.f17995k
            r0.b(r2)
            goto L1b7
        L1ea:
            Re.x0 r0 = r4.f17597h
            Re.R0.g(r0)
            Re.y0 r0 = r0.f18201g
            long r2 = r0.a()
            int r0 = (r2 > r48 ? 1 : (r2 == r48 ? 0 : -1))
            r23 = r6
            long r5 = r4.f17599i0
            if (r0 != 0) goto L1fe
            goto L202
        L1fe:
            long r5 = java.lang.Math.min(r5, r2)
        L202:
            r1.n()
            int r0 = r1.f17723x
            java.lang.String r2 = "google_analytics_adid_collection_enabled"
            java.lang.Boolean r2 = r13.q(r2)
            if (r2 == 0) goto L21c
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L216
            goto L21c
        L216:
            r2 = r5
            r6 = r23
            r23 = 0
            goto L221
        L21c:
            r2 = r5
            r6 = r23
            r23 = 1
        L221:
            Re.x0 r5 = r1.d()
            r5.g()
            android.content.SharedPreferences r5 = r5.q()
            r24 = r0
            java.lang.String r0 = "deferred_analytics_collection"
            r25 = r2
            r2 = 0
            boolean r0 = r5.getBoolean(r0, r2)
            r1.n()
            java.lang.String r2 = r1.f17711H
            java.lang.String r3 = "google_analytics_default_allow_ad_personalization_signals"
            r27 = r0
            r5 = 1
            Re.A1 r0 = r13.o(r3, r5)
            Re.A1 r5 = Re.A1.zzd
            if (r0 == r5) goto L24b
            r0 = 1
            goto L24c
        L24b:
            r0 = 0
        L24c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.util.List<java.lang.String> r5 = r1.f17722k
            Re.x0 r28 = r1.d()
            Re.y1 r28 = r28.s()
            java.lang.String r30 = r28.l()
            r28 = r0
            java.lang.String r0 = r1.l
            if (r0 != 0) goto L26e
            Re.o4 r0 = r1.e()
            java.lang.String r0 = r0.t0()
            r1.l = r0
        L26e:
            java.lang.String r0 = r1.l
            Re.x0 r29 = r1.d()
            r31 = r0
            Re.y1 r0 = r29.s()
            r29 = r2
            Re.y1$a r2 = Re.C2007y1.a.zzb
            boolean r0 = r0.i(r2)
            if (r0 != 0) goto L289
            r32 = r5
            r2 = r6
            r0 = 0
            goto L2c3
        L289:
            r1.g()
            r0 = r5
            r2 = r6
            long r5 = r1.f17713M
            int r5 = (r5 > r48 ? 1 : (r5 == r48 ? 0 : -1))
            if (r5 == 0) goto L2b8
            se.a r5 = r4.f17572H
            r5.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            r32 = r5
            long r5 = r1.f17713M
            long r5 = r32 - r5
            r32 = r0
            java.lang.String r0 = r1.f17712L
            if (r0 == 0) goto L2ba
            r33 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r5 > r33 ? 1 : (r5 == r33 ? 0 : -1))
            if (r0 <= 0) goto L2ba
            java.lang.String r0 = r1.f17714Q
            if (r0 != 0) goto L2ba
            r1.r()
            goto L2ba
        L2b8:
            r32 = r0
        L2ba:
            java.lang.String r0 = r1.f17712L
            if (r0 != 0) goto L2c1
            r1.r()
        L2c1:
            java.lang.String r0 = r1.f17712L
        L2c3:
            java.lang.String r5 = "google_analytics_sgtm_upload_enabled"
            java.lang.Boolean r5 = r13.q(r5)
            if (r5 != 0) goto L2ce
            r33 = 0
            goto L2d4
        L2ce:
            boolean r5 = r5.booleanValue()
            r33 = r5
        L2d4:
            Re.o4 r5 = r1.e()
            java.lang.String r6 = r1.p()
            r34 = r0
            Re.R0 r0 = r5.f18141a
            r35 = r2
            android.content.Context r2 = r0.f17583a
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            if (r2 != 0) goto L2ee
            r5 = r48
            r2 = 0
            goto L30c
        L2ee:
            android.content.Context r0 = r0.f17583a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2fe
            ue.b r0 = p423ue.c.a(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2fe
            r2 = 0
            android.content.pm.ApplicationInfo r0 = r0.a(r2, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2ff
            if (r0 == 0) goto L30a
            int r0 = r0.targetSdkVersion     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2ff
            goto L30b
        L2fe:
            r2 = 0
        L2ff:
            Re.m0 r0 = r5.j()
            java.lang.String r5 = "PackageManager failed to find running app: app_id"
            Re.o0 r0 = r0.f17996x
            r0.a(r6, r5)
        L30a:
            r0 = r2
        L30b:
            long r5 = (long) r0
        L30c:
            Re.x0 r0 = r1.d()
            Re.y1 r0 = r0.s()
            Re.x0 r20 = r1.d()
            r20.g()
            android.content.SharedPreferences r2 = r20.q()
            r37 = r5
            java.lang.String r5 = "dma_consent_settings"
            r6 = 0
            java.lang.String r2 = r2.getString(r5, r6)
            Re.y r2 = Re.C2005y.b(r2)
            java.lang.String r2 = r2.f18219b
            com.google.android.gms.internal.measurement.C4697t5.a()
            Re.S<java.lang.Boolean> r5 = Re.I.f17339V0
            boolean r20 = r13.r(r6, r5)
            if (r20 == 0) goto L365
            r1.e()
            r6 = 30
            int r6 = android.os.ext.SdkExtensions.getExtensionVersion(r6)
            r20 = r2
            r2 = 3
            if (r6 <= r2) goto L34f
            r2 = 1000000(0xf4240, float:1.401298E-39)
            int r2 = android.os.ext.SdkExtensions.getExtensionVersion(r2)
            goto L350
        L34f:
            r2 = 0
        L350:
            r46 = r37
            r38 = r2
            r37 = r20
        L356:
            r6 = r35
            r2 = r21
            r20 = r25
            r25 = r29
            r29 = r32
            r32 = r34
            r34 = r46
            goto L36c
        L365:
            r46 = r37
            r37 = r2
            r38 = 0
            goto L356
        L36c:
            com.google.android.gms.internal.measurement.C4697t5.a()
            r26 = r2
            r2 = 0
            boolean r5 = r13.r(r2, r5)
            if (r5 == 0) goto L381
            Re.o4 r2 = r1.e()
            long r39 = r2.q0()
            goto L383
        L381:
            r39 = r48
        L383:
            java.lang.String r2 = r13.f17897c
            r5 = 1
            Re.A1 r3 = r13.o(r3, r5)
            char r3 = Re.C2007y1.a(r3)
            java.lang.String r42 = java.lang.String.valueOf(r3)
            Re.S<java.lang.Boolean> r3 = Re.I.f17329Q0
            r5 = 0
            boolean r3 = r13.r(r5, r3)
            if (r3 == 0) goto L3ac
            Re.z2 r3 = r4.r()
            com.google.android.gms.internal.measurement.S1$b r3 = r3.q()
            int r3 = r3.a()
            r45 = r3
        L3a9:
            r41 = r2
            goto L3af
        L3ac:
            r45 = 0
            goto L3a9
        L3af:
            long r1 = r1.f17721j
            long r3 = r4.f17599i0
            r19 = r12
            r12 = 118003(0x1ccf3, double:5.8301E-319)
            int r0 = r0.f18230b
            r36 = r0
            r43 = r3
            r22 = r24
            r5 = r26
            r24 = r27
            r26 = r28
            r27 = r1
            r5.<init>(r6, r7, r8, r9, r11, r12, r14, r16, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r29, r30, r31, r32, r33, r34, r36, r37, r38, r39, r41, r42, r43, r45)
            r2 = r5
            return r2
    }

    @Override // Re.AbstractC1932j0
    public final boolean m() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void p(Re.C1926i r8) {
            r7 = this;
            r7.g()
            r7.n()
            Re.R0 r0 = r7.f18141a
            Re.e0 r0 = r0.p()
            r0.e()
            byte[] r1 = Re.o4.Y(r8)
            int r2 = r1.length
            r3 = 131072(0x20000, float:1.83671E-40)
            if (r2 <= r3) goto L26
            Re.m0 r0 = r0.j()
            java.lang.String r1 = "Conditional user property too long for local database. Sending directly to service"
            Re.o0 r0 = r0.f17992g
            r0.b(r1)
            r0 = 0
        L24:
            r4 = r0
            goto L2c
        L26:
            r2 = 2
            boolean r0 = r0.q(r2, r1)
            goto L24
        L2c:
            Re.i r5 = new Re.i
            r5.<init>(r8)
            r0 = 1
            Re.k4 r3 = r7.B(r0)
            Re.j3 r1 = new Re.j3
            r2 = r7
            r6 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            r2.t(r1)
            return
    }

    public final void q(Re.U r31, p304oe.a r32, Re.k4 r33) {
            r30 = this;
            r1 = r31
            r2 = r32
            r3 = r33
            r30.g()
            r30.n()
            r4 = 100
            r5 = 0
            r0 = r4
            r6 = r5
        L11:
            r7 = 1001(0x3e9, float:1.403E-42)
            if (r6 >= r7) goto L43c
            if (r0 != r4) goto L43c
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r8 = r30
            Re.R0 r9 = r8.f18141a
            Re.e0 r10 = r9.p()
            java.lang.String r11 = "Error reading entries from local database"
            r10.g()
            boolean r0 = r10.f17810d
            if (r0 == 0) goto L34
        L2d:
            r27 = r4
            r17 = r6
        L31:
            r13 = 0
            goto L30d
        L34:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            Re.R0 r0 = r10.f18141a
            android.content.Context r0 = r0.f17583a
            java.lang.String r14 = "google_app_measurement_local.db"
            java.io.File r0 = r0.getDatabasePath(r14)
            boolean r0 = r0.exists()
            if (r0 != 0) goto L4f
            r27 = r4
            r17 = r6
            goto L30d
        L4f:
            r14 = 5
            r15 = r5
            r12 = r14
        L52:
            if (r15 >= r14) goto L2fc
            r14 = 1
            android.database.sqlite.SQLiteDatabase r16 = r10.t()     // Catch: java.lang.Throwable -> L283 android.database.sqlite.SQLiteException -> L288 android.database.sqlite.SQLiteDatabaseLockedException -> L2b2 android.database.sqlite.SQLiteFullException -> L2c9
            if (r16 != 0) goto L87
            r10.f17810d = r14     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteException -> L69 android.database.sqlite.SQLiteDatabaseLockedException -> L74 android.database.sqlite.SQLiteFullException -> L7c
            if (r16 == 0) goto L2d
            r16.close()
            goto L2d
        L63:
            r0 = move-exception
            r14 = r16
            r12 = 0
            goto L2f1
        L69:
            r0 = move-exception
            r27 = r4
        L6c:
            r17 = r6
            r14 = r16
        L70:
            r18 = 0
            goto L290
        L74:
            r27 = r4
        L76:
            r17 = r6
            r14 = r16
            goto L280
        L7c:
            r0 = move-exception
            r27 = r4
        L7f:
            r17 = r6
            r14 = r16
        L83:
            r18 = 0
            goto L2d1
        L87:
            r16.beginTransaction()     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteException -> L69 android.database.sqlite.SQLiteDatabaseLockedException -> L74 android.database.sqlite.SQLiteFullException -> L7c
            long r17 = Re.C1907e0.p(r16)     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteException -> L69 android.database.sqlite.SQLiteDatabaseLockedException -> L74 android.database.sqlite.SQLiteFullException -> L7c
            r25 = -1
            int r0 = (r17 > r25 ? 1 : (r17 == r25 ? 0 : -1))
            if (r0 == 0) goto La9
            java.lang.String r0 = "rowid<?"
            r27 = r4
            java.lang.String[] r4 = new java.lang.String[r14]     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteDatabaseLockedException -> L76 android.database.sqlite.SQLiteException -> La5 android.database.sqlite.SQLiteFullException -> La7
            java.lang.String r17 = java.lang.String.valueOf(r17)     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteDatabaseLockedException -> L76 android.database.sqlite.SQLiteException -> La5 android.database.sqlite.SQLiteFullException -> La7
            r4[r5] = r17     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteDatabaseLockedException -> L76 android.database.sqlite.SQLiteException -> La5 android.database.sqlite.SQLiteFullException -> La7
            r19 = r0
            r20 = r4
            goto Laf
        La5:
            r0 = move-exception
            goto L6c
        La7:
            r0 = move-exception
            goto L7f
        La9:
            r27 = r4
            r19 = 0
            r20 = 0
        Laf:
            java.lang.String r17 = "messages"
            java.lang.String r0 = "rowid"
            java.lang.String r4 = "type"
            java.lang.String r14 = "entry"
            java.lang.String[] r18 = new java.lang.String[]{r0, r4, r14}     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteDatabaseLockedException -> L76 android.database.sqlite.SQLiteException -> La5 android.database.sqlite.SQLiteFullException -> La7
            java.lang.String r23 = "rowid asc"
            java.lang.String r24 = java.lang.Integer.toString(r27)     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteDatabaseLockedException -> L76 android.database.sqlite.SQLiteException -> La5 android.database.sqlite.SQLiteFullException -> La7
            r21 = 0
            r22 = 0
            android.database.Cursor r4 = r16.query(r17, r18, r19, r20, r21, r22, r23, r24)     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteDatabaseLockedException -> L76 android.database.sqlite.SQLiteException -> La5 android.database.sqlite.SQLiteFullException -> La7
            r14 = r16
        Lcb:
            boolean r0 = r4.moveToNext()     // Catch: java.lang.Throwable -> L134 android.database.sqlite.SQLiteException -> L23a android.database.sqlite.SQLiteDatabaseLockedException -> L240 android.database.sqlite.SQLiteFullException -> L246
            if (r0 == 0) goto L24d
            long r25 = r4.getLong(r5)     // Catch: java.lang.Throwable -> L134 android.database.sqlite.SQLiteException -> L23a android.database.sqlite.SQLiteDatabaseLockedException -> L240 android.database.sqlite.SQLiteFullException -> L246
            r5 = 1
            int r0 = r4.getInt(r5)     // Catch: java.lang.Throwable -> L134 android.database.sqlite.SQLiteException -> L227 android.database.sqlite.SQLiteDatabaseLockedException -> L22e android.database.sqlite.SQLiteFullException -> L234
            r5 = 2
            r17 = r6
            byte[] r6 = r4.getBlob(r5)     // Catch: java.lang.Throwable -> L134 android.database.sqlite.SQLiteException -> L138 android.database.sqlite.SQLiteDatabaseLockedException -> L13c android.database.sqlite.SQLiteFullException -> L223
            if (r0 != 0) goto L144
            android.os.Parcel r5 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L134 android.database.sqlite.SQLiteException -> L138 android.database.sqlite.SQLiteDatabaseLockedException -> L13c android.database.sqlite.SQLiteFullException -> L13f
            int r0 = r6.length     // Catch: java.lang.Throwable -> L11b oe.b.a -> L11f
            r18 = r4
            r4 = 0
            r5.unmarshall(r6, r4, r0)     // Catch: java.lang.Throwable -> L119 oe.b.a -> L121
            r5.setDataPosition(r4)     // Catch: java.lang.Throwable -> L119 oe.b.a -> L121
            android.os.Parcelable$Creator<Re.G> r0 = Re.G.CREATOR     // Catch: java.lang.Throwable -> L119 oe.b.a -> L121
            java.lang.Object r0 = r0.createFromParcel(r5)     // Catch: java.lang.Throwable -> L119 oe.b.a -> L121
            Re.G r0 = (Re.G) r0     // Catch: java.lang.Throwable -> L119 oe.b.a -> L121
            r5.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            if (r0 == 0) goto L116
            Re.g0 r4 = new Re.g0     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            r13.add(r4)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            goto L116
        L107:
            r0 = move-exception
        L108:
            r12 = r18
            goto L2f1
        L10c:
            r0 = move-exception
        L10d:
            r5 = 0
            goto L290
        L110:
            r5 = 0
            goto L2b8
        L113:
            r0 = move-exception
            goto L2d1
        L116:
            r5 = 0
            goto L21d
        L119:
            r0 = move-exception
            goto L130
        L11b:
            r0 = move-exception
            r18 = r4
            goto L130
        L11f:
            r18 = r4
        L121:
            Re.m0 r0 = r10.j()     // Catch: java.lang.Throwable -> L119
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L119
            java.lang.String r4 = "Failed to load event from local database"
            r0.b(r4)     // Catch: java.lang.Throwable -> L119
            r5.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            goto L116
        L130:
            r5.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            throw r0     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
        L134:
            r0 = move-exception
            r18 = r4
            goto L108
        L138:
            r0 = move-exception
            r18 = r4
            goto L10d
        L13c:
            r18 = r4
            goto L110
        L13f:
            r0 = move-exception
            r18 = r4
            goto L2d1
        L144:
            r18 = r4
            r4 = 1
            if (r0 != r4) goto L181
            android.os.Parcel r4 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            int r0 = r6.length     // Catch: java.lang.Throwable -> L161 oe.b.a -> L163
            r5 = 0
            r4.unmarshall(r6, r5, r0)     // Catch: java.lang.Throwable -> L161 oe.b.a -> L163
            r4.setDataPosition(r5)     // Catch: java.lang.Throwable -> L161 oe.b.a -> L163
            android.os.Parcelable$Creator<Re.i4> r0 = Re.i4.CREATOR     // Catch: java.lang.Throwable -> L161 oe.b.a -> L163
            java.lang.Object r0 = r0.createFromParcel(r4)     // Catch: java.lang.Throwable -> L161 oe.b.a -> L163
            Re.i4 r0 = (Re.i4) r0     // Catch: java.lang.Throwable -> L161 oe.b.a -> L163
            r4.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            goto L172
        L161:
            r0 = move-exception
            goto L17d
        L163:
            Re.m0 r0 = r10.j()     // Catch: java.lang.Throwable -> L161
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L161
            java.lang.String r5 = "Failed to load user property from local database"
            r0.b(r5)     // Catch: java.lang.Throwable -> L161
            r4.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            r0 = 0
        L172:
            if (r0 == 0) goto L116
            Re.g0 r4 = new Re.g0     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            r13.add(r4)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            goto L116
        L17d:
            r4.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            throw r0     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
        L181:
            if (r0 != r5) goto L1bc
            android.os.Parcel r4 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            int r0 = r6.length     // Catch: java.lang.Throwable -> L19b oe.b.a -> L19d
            r5 = 0
            r4.unmarshall(r6, r5, r0)     // Catch: java.lang.Throwable -> L19b oe.b.a -> L19d
            r4.setDataPosition(r5)     // Catch: java.lang.Throwable -> L19b oe.b.a -> L19d
            android.os.Parcelable$Creator<Re.i> r0 = Re.C1926i.CREATOR     // Catch: java.lang.Throwable -> L19b oe.b.a -> L19d
            java.lang.Object r0 = r0.createFromParcel(r4)     // Catch: java.lang.Throwable -> L19b oe.b.a -> L19d
            Re.i r0 = (Re.C1926i) r0     // Catch: java.lang.Throwable -> L19b oe.b.a -> L19d
            r4.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            goto L1ac
        L19b:
            r0 = move-exception
            goto L1b8
        L19d:
            Re.m0 r0 = r10.j()     // Catch: java.lang.Throwable -> L19b
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L19b
            java.lang.String r5 = "Failed to load conditional user property from local database"
            r0.b(r5)     // Catch: java.lang.Throwable -> L19b
            r4.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            r0 = 0
        L1ac:
            if (r0 == 0) goto L116
            Re.g0 r4 = new Re.g0     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            r13.add(r4)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            goto L116
        L1b8:
            r4.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
            throw r0     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L113
        L1bc:
            r4 = 4
            if (r0 != r4) goto L202
            android.os.Parcel r4 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteException -> L10c android.database.sqlite.SQLiteDatabaseLockedException -> L110 android.database.sqlite.SQLiteFullException -> L1fe
            int r0 = r6.length     // Catch: java.lang.Throwable -> L1dc oe.b.a -> L1df
            r5 = 0
            r4.unmarshall(r6, r5, r0)     // Catch: java.lang.Throwable -> L1da oe.b.a -> L1e0
            r4.setDataPosition(r5)     // Catch: java.lang.Throwable -> L1da oe.b.a -> L1e0
            android.os.Parcelable$Creator<Re.F> r0 = Re.F.CREATOR     // Catch: java.lang.Throwable -> L1da oe.b.a -> L1e0
            java.lang.Object r0 = r0.createFromParcel(r4)     // Catch: java.lang.Throwable -> L1da oe.b.a -> L1e0
            Re.F r0 = (Re.F) r0     // Catch: java.lang.Throwable -> L1da oe.b.a -> L1e0
            r4.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            goto L1ef
        L1d7:
            r0 = move-exception
            goto L290
        L1da:
            r0 = move-exception
            goto L1fa
        L1dc:
            r0 = move-exception
            r5 = 0
            goto L1fa
        L1df:
            r5 = 0
        L1e0:
            Re.m0 r0 = r10.j()     // Catch: java.lang.Throwable -> L1da
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L1da
            java.lang.String r6 = "Failed to load default event parameters from local database"
            r0.b(r6)     // Catch: java.lang.Throwable -> L1da
            r4.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            r0 = 0
        L1ef:
            if (r0 == 0) goto L21d
            Re.g0 r4 = new Re.g0     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            r13.add(r4)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            goto L21d
        L1fa:
            r4.recycle()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            throw r0     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
        L1fe:
            r0 = move-exception
        L1ff:
            r5 = 0
            goto L2d1
        L202:
            r5 = 0
            r4 = 3
            if (r0 != r4) goto L212
            Re.m0 r0 = r10.j()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            Re.o0 r0 = r0.f17994j     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            java.lang.String r4 = "Skipping app launch break"
            r0.b(r4)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            goto L21d
        L212:
            Re.m0 r0 = r10.j()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            java.lang.String r4 = "Unknown record type in local database"
            r0.b(r4)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
        L21d:
            r6 = r17
            r4 = r18
            goto Lcb
        L223:
            r0 = move-exception
            r18 = r4
            goto L1ff
        L227:
            r0 = move-exception
            r18 = r4
            r17 = r6
            goto L10d
        L22e:
            r18 = r4
            r17 = r6
            goto L110
        L234:
            r0 = move-exception
            r18 = r4
            r17 = r6
            goto L1ff
        L23a:
            r0 = move-exception
            r18 = r4
            r17 = r6
            goto L290
        L240:
            r18 = r4
            r17 = r6
            goto L2b8
        L246:
            r0 = move-exception
            r18 = r4
            r17 = r6
            goto L2d1
        L24d:
            r18 = r4
            r17 = r6
            java.lang.String r0 = "messages"
            java.lang.String r4 = "rowid <= ?"
            java.lang.String r6 = java.lang.Long.toString(r25)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            java.lang.String[] r6 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            int r0 = r14.delete(r0, r4, r6)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            int r4 = r13.size()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            if (r0 >= r4) goto L272
            Re.m0 r0 = r10.j()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            java.lang.String r4 = "Fewer entries removed from local database than expected"
            r0.b(r4)     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
        L272:
            r14.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            r14.endTransaction()     // Catch: java.lang.Throwable -> L107 android.database.sqlite.SQLiteFullException -> L113 android.database.sqlite.SQLiteException -> L1d7 android.database.sqlite.SQLiteDatabaseLockedException -> L2b8
            r18.close()
            r14.close()
            goto L30d
        L280:
            r18 = 0
            goto L2b8
        L283:
            r0 = move-exception
            r12 = 0
            r14 = 0
            goto L2f1
        L288:
            r0 = move-exception
            r27 = r4
            r17 = r6
            r14 = 0
            goto L70
        L290:
            if (r14 == 0) goto L29b
            boolean r4 = r14.inTransaction()     // Catch: java.lang.Throwable -> L107
            if (r4 == 0) goto L29b
            r14.endTransaction()     // Catch: java.lang.Throwable -> L107
        L29b:
            Re.m0 r4 = r10.j()     // Catch: java.lang.Throwable -> L107
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L107
            r4.a(r0, r11)     // Catch: java.lang.Throwable -> L107
            r4 = 1
            r10.f17810d = r4     // Catch: java.lang.Throwable -> L107
            if (r18 == 0) goto L2ac
            r18.close()
        L2ac:
            if (r14 == 0) goto L2e7
            r14.close()
            goto L2e7
        L2b2:
            r27 = r4
            r17 = r6
            r14 = 0
            goto L280
        L2b8:
            long r5 = (long) r12
            android.os.SystemClock.sleep(r5)     // Catch: java.lang.Throwable -> L107
            int r12 = r12 + 20
            if (r18 == 0) goto L2c3
            r18.close()
        L2c3:
            if (r14 == 0) goto L2e7
            r14.close()
            goto L2e7
        L2c9:
            r0 = move-exception
            r27 = r4
            r17 = r6
            r14 = 0
            goto L83
        L2d1:
            Re.m0 r4 = r10.j()     // Catch: java.lang.Throwable -> L107
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L107
            r4.a(r0, r11)     // Catch: java.lang.Throwable -> L107
            r4 = 1
            r10.f17810d = r4     // Catch: java.lang.Throwable -> L107
            if (r18 == 0) goto L2e2
            r18.close()
        L2e2:
            if (r14 == 0) goto L2e7
            r14.close()
        L2e7:
            int r15 = r15 + 1
            r6 = r17
            r4 = r27
            r5 = 0
            r14 = 5
            goto L52
        L2f1:
            if (r12 == 0) goto L2f6
            r12.close()
        L2f6:
            if (r14 == 0) goto L2fb
            r14.close()
        L2fb:
            throw r0
        L2fc:
            r27 = r4
            r17 = r6
            Re.m0 r0 = r10.j()
            java.lang.String r4 = "Failed to read events from database in reasonable time"
            Re.o0 r0 = r0.f17994j
            r0.b(r4)
            goto L31
        L30d:
            if (r13 == 0) goto L318
            r7.addAll(r13)
            int r0 = r13.size()
            r4 = r0
            goto L319
        L318:
            r4 = 0
        L319:
            r5 = r27
            if (r2 == 0) goto L327
            if (r4 >= r5) goto L327
            Re.g0 r0 = new Re.g0
            r0.<init>(r2)
            r7.add(r0)
        L327:
            Re.S<java.lang.Boolean> r0 = Re.I.f17335T0
            Re.j r6 = r9.f17595g
            r10 = 0
            boolean r11 = r6.r(r10, r0)
            int r10 = r7.size()
            r0 = 0
        L335:
            if (r0 >= r10) goto L434
            java.lang.Object r12 = r7.get(r0)
            int r13 = r0 + 1
            Re.g0 r12 = (Re.C1917g0) r12
            oe.a r0 = r12.f17840a
            boolean r12 = r0 instanceof Re.G
            if (r12 == 0) goto L3d2
            se.a r12 = r9.f17572H
            if (r11 == 0) goto L368
            r12.getClass()     // Catch: android.os.RemoteException -> L364
            long r18 = java.lang.System.currentTimeMillis()     // Catch: android.os.RemoteException -> L364
            r12.getClass()     // Catch: android.os.RemoteException -> L35c
            long r20 = android.os.SystemClock.elapsedRealtime()     // Catch: android.os.RemoteException -> L35c
            r25 = r20
            r19 = r18
            goto L36c
        L35c:
            r0 = move-exception
            r19 = r18
        L35f:
            r25 = 0
        L361:
            r28 = 0
            goto L3a4
        L364:
            r0 = move-exception
            r19 = 0
            goto L35f
        L368:
            r19 = 0
            r25 = 0
        L36c:
            Re.G r0 = (Re.G) r0     // Catch: android.os.RemoteException -> L39f
            r1.C2(r0, r3)     // Catch: android.os.RemoteException -> L39f
            if (r11 == 0) goto L3a1
            Re.m0 r0 = r8.j()     // Catch: android.os.RemoteException -> L39f
            Re.o0 r0 = r0.f17987H     // Catch: android.os.RemoteException -> L39f
            java.lang.String r5 = "Logging telemetry for logEvent from database"
            r0.b(r5)     // Catch: android.os.RemoteException -> L39f
            Re.k0 r18 = Re.C1937k0.a(r9)     // Catch: android.os.RemoteException -> L39f
            r12.getClass()     // Catch: android.os.RemoteException -> L39f
            long r23 = java.lang.System.currentTimeMillis()     // Catch: android.os.RemoteException -> L39f
            r12.getClass()     // Catch: android.os.RemoteException -> L39f
            long r21 = android.os.SystemClock.elapsedRealtime()     // Catch: android.os.RemoteException -> L39f
            r28 = 0
            long r14 = r21 - r25
            int r0 = (int) r14
            r21 = 0
            r22 = r0
            r18.b(r19, r21, r22, r23)     // Catch: android.os.RemoteException -> L39d
            goto L3a1
        L39d:
            r0 = move-exception
            goto L3a4
        L39f:
            r0 = move-exception
            goto L361
        L3a1:
            r12 = 0
            goto L42f
        L3a4:
            Re.m0 r5 = r8.j()
            java.lang.String r14 = "Failed to send event to the service"
            Re.o0 r5 = r5.f17991f
            r5.a(r0, r14)
            if (r11 == 0) goto L3a1
            int r0 = (r19 > r28 ? 1 : (r19 == r28 ? 0 : -1))
            if (r0 == 0) goto L3a1
            Re.k0 r18 = Re.C1937k0.a(r9)
            r12.getClass()
            long r23 = java.lang.System.currentTimeMillis()
            r12.getClass()
            long r14 = android.os.SystemClock.elapsedRealtime()
            long r14 = r14 - r25
            int r0 = (int) r14
            r21 = 13
            r22 = r0
            r18.b(r19, r21, r22, r23)
            goto L3a1
        L3d2:
            boolean r5 = r0 instanceof Re.i4
            if (r5 == 0) goto L3e9
            Re.i4 r0 = (Re.i4) r0     // Catch: android.os.RemoteException -> L3dc
            r1.M0(r0, r3)     // Catch: android.os.RemoteException -> L3dc
            goto L3a1
        L3dc:
            r0 = move-exception
            Re.m0 r5 = r8.j()
            java.lang.String r12 = "Failed to send user property to the service"
            Re.o0 r5 = r5.f17991f
            r5.a(r0, r12)
            goto L3a1
        L3e9:
            boolean r5 = r0 instanceof Re.C1926i
            if (r5 == 0) goto L400
            Re.i r0 = (Re.C1926i) r0     // Catch: android.os.RemoteException -> L3f3
            r1.o2(r0, r3)     // Catch: android.os.RemoteException -> L3f3
            goto L3a1
        L3f3:
            r0 = move-exception
            Re.m0 r5 = r8.j()
            java.lang.String r12 = "Failed to send conditional user property to the service"
            Re.o0 r5 = r5.f17991f
            r5.a(r0, r12)
            goto L3a1
        L400:
            Re.S<java.lang.Boolean> r5 = Re.I.f17385m1
            r12 = 0
            boolean r5 = r6.r(r12, r5)
            if (r5 == 0) goto L424
            boolean r5 = r0 instanceof Re.F
            if (r5 == 0) goto L424
            Re.F r0 = (Re.F) r0     // Catch: android.os.RemoteException -> L417
            android.os.Bundle r0 = r0.b0()     // Catch: android.os.RemoteException -> L417
            r1.mo6C(r3, r0)     // Catch: android.os.RemoteException -> L417
            goto L42f
        L417:
            r0 = move-exception
            Re.m0 r5 = r8.j()
            java.lang.String r14 = "Failed to send default event parameters to the service"
            Re.o0 r5 = r5.f17991f
            r5.a(r0, r14)
            goto L42f
        L424:
            Re.m0 r0 = r8.j()
            java.lang.String r5 = "Discarding data. Unrecognized parcel type."
            Re.o0 r0 = r0.f17991f
            r0.b(r5)
        L42f:
            r0 = r13
            r5 = 100
            goto L335
        L434:
            int r6 = r17 + 1
            r0 = r4
            r4 = 100
            r5 = 0
            goto L11
        L43c:
            return
    }

    public final void r(android.os.Bundle r7) {
            r6 = this;
            r6.g()
            r6.n()
            Re.F r4 = new Re.F
            r4.<init>(r7)
            Re.R0 r0 = r6.f18141a
            Re.j r1 = r0.f17595g
            Re.S<java.lang.Boolean> r2 = Re.I.f17385m1
            r3 = 0
            boolean r1 = r1.r(r3, r2)
            r2 = 0
            if (r1 == 0) goto L4e
            Re.e0 r0 = r0.p()
            r0.e()
            byte[] r1 = Re.o4.Y(r4)
            if (r1 != 0) goto L33
            Re.m0 r0 = r0.j()
            java.lang.String r1 = "Null default event parameters; not writing to database"
            Re.o0 r0 = r0.f17992g
            r0.b(r1)
        L31:
            r0 = r2
            goto L49
        L33:
            int r3 = r1.length
            r5 = 131072(0x20000, float:1.83671E-40)
            if (r3 <= r5) goto L44
            Re.m0 r0 = r0.j()
            java.lang.String r1 = "Default event parameters too long for local database. Sending directly to service"
            Re.o0 r0 = r0.f17992g
            r0.b(r1)
            goto L31
        L44:
            r3 = 4
            boolean r0 = r0.q(r3, r1)
        L49:
            if (r0 == 0) goto L4e
            r0 = 1
            r3 = r0
            goto L4f
        L4e:
            r3 = r2
        L4f:
            Re.k4 r2 = r6.B(r2)
            Re.d3 r0 = new Re.d3
            r1 = r6
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r1.t(r0)
            return
    }

    public final void s(java.util.concurrent.atomic.AtomicReference<java.lang.String> r3) {
            r2 = this;
            r2.g()
            r2.n()
            r0 = 0
            Re.k4 r0 = r2.B(r0)
            Re.Y2 r1 = new Re.Y2
            r1.<init>(r2, r3, r0)
            r2.t(r1)
            return
    }

    public final void t(java.lang.Runnable r6) throws java.lang.IllegalStateException {
            r5 = this;
            r5.g()
            boolean r0 = r5.w()
            if (r0 == 0) goto Ld
            r6.run()
            return
        Ld:
            java.util.ArrayList r0 = r5.f17451h
            int r1 = r0.size()
            long r1 = (long) r1
            r3 = 1000(0x3e8, double:4.94E-321)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L26
            Re.m0 r5 = r5.j()
            java.lang.String r6 = "Discarding data. Max runnable queue size reached"
            Re.o0 r5 = r5.f17991f
            r5.b(r6)
            return
        L26:
            r0.add(r6)
            Re.c3 r6 = r5.f17452j
            r0 = 60000(0xea60, double:2.9644E-319)
            r6.b(r0)
            r5.u()
            return
    }

    public final void u() {
            r11 = this;
            r11.g()
            r11.n()
            boolean r0 = r11.w()
            if (r0 == 0) goto Le
            goto L121
        Le:
            boolean r0 = r11.y()
            r1 = 1
            if (r0 == 0) goto L8e
            Re.n3 r8 = r11.f17446c
            Re.K2 r11 = r8.f18016c
            r11.g()
            Re.K2 r11 = r8.f18016c
            Re.R0 r11 = r11.f18141a
            android.content.Context r3 = r11.f17583a
            monitor-enter(r8)
            boolean r11 = r8.f18014a     // Catch: java.lang.Throwable -> L36
            if (r11 == 0) goto L39
            Re.K2 r11 = r8.f18016c     // Catch: java.lang.Throwable -> L36
            Re.m0 r11 = r11.j()     // Catch: java.lang.Throwable -> L36
            Re.o0 r11 = r11.f17987H     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = "Connection attempt already in progress"
            r11.b(r0)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L36
            return
        L36:
            r0 = move-exception
            r11 = r0
            goto L8c
        L39:
            Re.h0 r11 = r8.f18015b     // Catch: java.lang.Throwable -> L36
            if (r11 == 0) goto L5c
            Re.h0 r11 = r8.f18015b     // Catch: java.lang.Throwable -> L36
            boolean r11 = r11.b()     // Catch: java.lang.Throwable -> L36
            if (r11 != 0) goto L4d
            Re.h0 r11 = r8.f18015b     // Catch: java.lang.Throwable -> L36
            boolean r11 = r11.k()     // Catch: java.lang.Throwable -> L36
            if (r11 == 0) goto L5c
        L4d:
            Re.K2 r11 = r8.f18016c     // Catch: java.lang.Throwable -> L36
            Re.m0 r11 = r11.j()     // Catch: java.lang.Throwable -> L36
            Re.o0 r11 = r11.f17987H     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = "Already awaiting connection attempt"
            r11.b(r0)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L36
            return
        L5c:
            Re.h0 r2 = new Re.h0     // Catch: java.lang.Throwable -> L36
            android.os.Looper r4 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L36
            ne.f0 r5 = p283ne.AbstractC5533h.a(r3)     // Catch: java.lang.Throwable -> L36
            je.f r6 = p206je.C5159f.f61155b     // Catch: java.lang.Throwable -> L36
            r7 = 93
            r10 = 0
            r9 = r8
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L36
            r8.f18015b = r2     // Catch: java.lang.Throwable -> L36
            Re.K2 r11 = r8.f18016c     // Catch: java.lang.Throwable -> L36
            Re.m0 r11 = r11.j()     // Catch: java.lang.Throwable -> L36
            Re.o0 r11 = r11.f17987H     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = "Connecting to remote service"
            r11.b(r0)     // Catch: java.lang.Throwable -> L36
            r8.f18014a = r1     // Catch: java.lang.Throwable -> L36
            Re.h0 r11 = r8.f18015b     // Catch: java.lang.Throwable -> L36
            p283ne.C5538m.h(r11)     // Catch: java.lang.Throwable -> L36
            Re.h0 r11 = r8.f18015b     // Catch: java.lang.Throwable -> L36
            r11.q()     // Catch: java.lang.Throwable -> L36
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L36
            return
        L8c:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L36
            throw r11
        L8e:
            Re.R0 r0 = r11.f18141a
            Re.j r0 = r0.f17595g
            boolean r0 = r0.u()
            if (r0 != 0) goto L121
            Re.R0 r0 = r11.f18141a
            android.content.Context r0 = r0.f17583a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            Re.R0 r3 = r11.f18141a
            android.content.Context r3 = r3.f17583a
            java.lang.String r4 = "com.google.android.gms.measurement.AppMeasurementService"
            android.content.Intent r2 = r2.setClassName(r3, r4)
            r3 = 65536(0x10000, float:9.1835E-41)
            java.util.List r0 = r0.queryIntentServices(r2, r3)
            if (r0 == 0) goto L116
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L116
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r2 = "com.google.android.gms.measurement.START"
            r0.<init>(r2)
            android.content.ComponentName r2 = new android.content.ComponentName
            Re.R0 r3 = r11.f18141a
            android.content.Context r3 = r3.f17583a
            java.lang.String r4 = "com.google.android.gms.measurement.AppMeasurementService"
            r2.<init>(r3, r4)
            r0.setComponent(r2)
            Re.n3 r2 = r11.f17446c
            Re.K2 r11 = r2.f18016c
            r11.g()
            Re.K2 r11 = r2.f18016c
            Re.R0 r11 = r11.f18141a
            android.content.Context r11 = r11.f17583a
            re.a r3 = p364re.a.b()
            monitor-enter(r2)
            boolean r4 = r2.f18014a     // Catch: java.lang.Throwable -> Lf7
            if (r4 == 0) goto Lfa
            Re.K2 r11 = r2.f18016c     // Catch: java.lang.Throwable -> Lf7
            Re.m0 r11 = r11.j()     // Catch: java.lang.Throwable -> Lf7
            Re.o0 r11 = r11.f17987H     // Catch: java.lang.Throwable -> Lf7
            java.lang.String r0 = "Connection attempt already in progress"
            r11.b(r0)     // Catch: java.lang.Throwable -> Lf7
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf7
            return
        Lf7:
            r0 = move-exception
            r11 = r0
            goto L114
        Lfa:
            Re.K2 r4 = r2.f18016c     // Catch: java.lang.Throwable -> Lf7
            Re.m0 r4 = r4.j()     // Catch: java.lang.Throwable -> Lf7
            Re.o0 r4 = r4.f17987H     // Catch: java.lang.Throwable -> Lf7
            java.lang.String r5 = "Using local app measurement service"
            r4.b(r5)     // Catch: java.lang.Throwable -> Lf7
            r2.f18014a = r1     // Catch: java.lang.Throwable -> Lf7
            Re.K2 r1 = r2.f18016c     // Catch: java.lang.Throwable -> Lf7
            Re.n3 r1 = r1.f17446c     // Catch: java.lang.Throwable -> Lf7
            r4 = 129(0x81, float:1.81E-43)
            r3.a(r11, r0, r1, r4)     // Catch: java.lang.Throwable -> Lf7
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf7
            return
        L114:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf7
            throw r11
        L116:
            Re.m0 r11 = r11.j()
            Re.o0 r11 = r11.f17991f
            java.lang.String r0 = "Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest"
            r11.b(r0)
        L121:
            return
    }

    public final void v() {
            r4 = this;
            r4.g()
            r4.n()
            Re.n3 r0 = r4.f17446c
            Re.h0 r1 = r0.f18015b
            if (r1 == 0) goto L21
            Re.h0 r1 = r0.f18015b
            boolean r1 = r1.k()
            if (r1 != 0) goto L1c
            Re.h0 r1 = r0.f18015b
            boolean r1 = r1.b()
            if (r1 == 0) goto L21
        L1c:
            Re.h0 r1 = r0.f18015b
            r1.j()
        L21:
            r1 = 0
            r0.f18015b = r1
            re.a r0 = p364re.a.b()     // Catch: java.lang.Throwable -> L31
            Re.R0 r2 = r4.f18141a     // Catch: java.lang.Throwable -> L31
            android.content.Context r2 = r2.f17583a     // Catch: java.lang.Throwable -> L31
            Re.n3 r3 = r4.f17446c     // Catch: java.lang.Throwable -> L31
            r0.c(r2, r3)     // Catch: java.lang.Throwable -> L31
        L31:
            r4.f17447d = r1
            return
    }

    public final boolean w() {
            r0 = this;
            r0.g()
            r0.n()
            Re.U r0 = r0.f17447d
            if (r0 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public final boolean x() {
            r3 = this;
            r3.g()
            r3.n()
            boolean r0 = r3.y()
            r1 = 1
            if (r0 != 0) goto Le
            return r1
        Le:
            Re.o4 r3 = r3.e()
            int r3 = r3.n0()
            Re.S<java.lang.Integer> r0 = Re.I.f17311H0
            r2 = 0
            java.lang.Object r0 = r0.a(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r3 < r0) goto L26
            return r1
        L26:
            r3 = 0
            return r3
    }

    public final boolean y() {
            r7 = this;
            r7.g()
            r7.n()
            java.lang.Boolean r0 = r7.f17448e
            if (r0 != 0) goto L120
            r7.g()
            r7.n()
            Re.x0 r0 = r7.d()
            r0.g()
            android.content.SharedPreferences r1 = r0.q()
            java.lang.String r2 = "use_service"
            boolean r1 = r1.contains(r2)
            r3 = 0
            if (r1 != 0) goto L26
            r0 = 0
            goto L32
        L26:
            android.content.SharedPreferences r0 = r0.q()
            boolean r0 = r0.getBoolean(r2, r3)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L32:
            r1 = 1
            if (r0 == 0) goto L3d
            boolean r4 = r0.booleanValue()
            if (r4 == 0) goto L3d
            goto L11a
        L3d:
            Re.R0 r4 = r7.f18141a
            Re.b0 r4 = r4.o()
            r4.n()
            int r4 = r4.f17723x
            if (r4 != r1) goto L4d
        L4a:
            r0 = r1
            goto Lea
        L4d:
            Re.m0 r4 = r7.j()
            Re.o0 r4 = r4.f17987H
            java.lang.String r5 = "Checking service availability"
            r4.b(r5)
            Re.o4 r4 = r7.e()
            je.f r5 = p206je.C5159f.f61155b
            Re.R0 r4 = r4.f18141a
            android.content.Context r4 = r4.f17583a
            r6 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r4 = r5.b(r4, r6)
            if (r4 == 0) goto Ldd
            if (r4 == r1) goto Ld1
            r5 = 2
            if (r4 == r5) goto Lb1
            r0 = 3
            if (r4 == r0) goto La5
            r0 = 9
            if (r4 == r0) goto L99
            r0 = 18
            if (r4 == r0) goto L8d
            Re.m0 r0 = r7.j()
            Re.o0 r0 = r0.f17994j
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.String r4 = "Unexpected service status"
            r0.a(r1, r4)
        L8a:
            r0 = r3
            r1 = r0
            goto Lea
        L8d:
            Re.m0 r0 = r7.j()
            Re.o0 r0 = r0.f17994j
            java.lang.String r4 = "Service updating"
            r0.b(r4)
            goto L4a
        L99:
            Re.m0 r0 = r7.j()
            Re.o0 r0 = r0.f17994j
            java.lang.String r1 = "Service invalid"
            r0.b(r1)
            goto L8a
        La5:
            Re.m0 r0 = r7.j()
            Re.o0 r0 = r0.f17994j
            java.lang.String r1 = "Service disabled"
            r0.b(r1)
            goto L8a
        Lb1:
            Re.m0 r4 = r7.j()
            Re.o0 r4 = r4.f17997y
            java.lang.String r5 = "Service container out of date"
            r4.b(r5)
            Re.o4 r4 = r7.e()
            int r4 = r4.n0()
            r5 = 17443(0x4423, float:2.4443E-41)
            if (r4 >= r5) goto Lcb
        Lc8:
            r0 = r1
            r1 = r3
            goto Lea
        Lcb:
            if (r0 != 0) goto Lce
            goto Lcf
        Lce:
            r1 = r3
        Lcf:
            r0 = r3
            goto Lea
        Ld1:
            Re.m0 r0 = r7.j()
            Re.o0 r0 = r0.f17987H
            java.lang.String r4 = "Service missing"
            r0.b(r4)
            goto Lc8
        Ldd:
            Re.m0 r0 = r7.j()
            Re.o0 r0 = r0.f17987H
            java.lang.String r4 = "Service available"
            r0.b(r4)
            goto L4a
        Lea:
            if (r1 != 0) goto L102
            Re.R0 r4 = r7.f18141a
            Re.j r4 = r4.f17595g
            boolean r4 = r4.u()
            if (r4 == 0) goto L102
            Re.m0 r0 = r7.j()
            Re.o0 r0 = r0.f17991f
            java.lang.String r4 = "No way to upload. Consider using the full version of Analytics"
            r0.b(r4)
            goto L103
        L102:
            r3 = r0
        L103:
            if (r3 == 0) goto L11a
            Re.x0 r0 = r7.d()
            r0.g()
            android.content.SharedPreferences r0 = r0.q()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r0.putBoolean(r2, r1)
            r0.apply()
        L11a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r7.f17448e = r0
        L120:
            java.lang.Boolean r7 = r7.f17448e
            boolean r7 = r7.booleanValue()
            return r7
    }

    public final void z() {
            r5 = this;
            r5.g()
            Re.m0 r0 = r5.j()
            java.util.ArrayList r1 = r5.f17451h
            int r2 = r1.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            Re.o0 r0 = r0.f17987H
            java.lang.String r3 = "Processing queued up service tasks"
            r0.a(r2, r3)
            java.util.Iterator r0 = r1.iterator()
        L1c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L39
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()     // Catch: java.lang.RuntimeException -> L2c
            goto L1c
        L2c:
            r2 = move-exception
            Re.m0 r3 = r5.j()
            java.lang.String r4 = "Task exception while flushing queue"
            Re.o0 r3 = r3.f17991f
            r3.a(r2, r4)
            goto L1c
        L39:
            r1.clear()
            Re.c3 r5 = r5.f17452j
            r5.a()
            return
    }
}
