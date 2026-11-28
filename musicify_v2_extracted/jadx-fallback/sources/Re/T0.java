package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.InterfaceC1997w1 f17637c;

    public /* synthetic */ T0(Re.InterfaceC1997w1 r1, java.lang.Object r2, int r3) {
            r0 = this;
            r0.f17635a = r3
            r0.f17636b = r2
            r0.f17637c = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r28 = this;
            r1 = r28
            int r0 = r1.f17635a
            switch(r0) {
                case 0: goto L44;
                default: goto L7;
            }
        L7:
            java.lang.Object r0 = r1.f17636b
            r2 = r0
            java.util.concurrent.atomic.AtomicReference r2 = (java.util.concurrent.atomic.AtomicReference) r2
            monitor-enter(r2)
            java.lang.Object r0 = r1.f17636b     // Catch: java.lang.Throwable -> L39
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0     // Catch: java.lang.Throwable -> L39
            Re.w1 r3 = r1.f17637c     // Catch: java.lang.Throwable -> L39
            Re.I1 r3 = (Re.I1) r3     // Catch: java.lang.Throwable -> L39
            Re.R0 r3 = r3.f18141a     // Catch: java.lang.Throwable -> L39
            Re.j r4 = r3.f17595g     // Catch: java.lang.Throwable -> L39
            Re.b0 r3 = r3.o()     // Catch: java.lang.Throwable -> L39
            java.lang.String r3 = r3.p()     // Catch: java.lang.Throwable -> L39
            Re.S<java.lang.Long> r5 = Re.I.f17349a0     // Catch: java.lang.Throwable -> L39
            long r3 = r4.n(r3, r5)     // Catch: java.lang.Throwable -> L39
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L39
            r0.set(r3)     // Catch: java.lang.Throwable -> L39
            java.lang.Object r0 = r1.f17636b     // Catch: java.lang.Throwable -> L37
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0     // Catch: java.lang.Throwable -> L37
            r0.notify()     // Catch: java.lang.Throwable -> L37
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L37
            return
        L37:
            r0 = move-exception
            goto L42
        L39:
            r0 = move-exception
            java.lang.Object r1 = r1.f17636b     // Catch: java.lang.Throwable -> L37
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch: java.lang.Throwable -> L37
            r1.notify()     // Catch: java.lang.Throwable -> L37
            throw r0     // Catch: java.lang.Throwable -> L37
        L42:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L37
            throw r0
        L44:
            Re.w1 r0 = r1.f17637c
            r2 = r0
            Re.R0 r2 = (Re.R0) r2
            Re.O0 r0 = r2.f17601k
            Re.R0.h(r0)
            r0.g()
            Re.A r0 = new Re.A
            r0.<init>(r2)
            r0.i()
            r2.f17580X = r0
            Re.b0 r3 = new Re.b0
            java.lang.Object r0 = r1.f17636b
            r1 = r0
            Re.G1 r1 = (Re.G1) r1
            long r4 = r1.f17278f
            r3.<init>(r2)
            r6 = 0
            r3.f17713M = r6
            r8 = 0
            r3.f17714Q = r8
            r3.f17721j = r4
            r3.o()
            r2.f17581Y = r3
            Re.e0 r0 = new Re.e0
            r0.<init>(r2)
            r0.o()
            r2.f17578V = r0
            Re.K2 r0 = new Re.K2
            r0.<init>(r2)
            r0.o()
            r2.f17579W = r0
            Re.o4 r4 = r2.f17602x
            boolean r0 = r4.f18207b
            java.lang.String r5 = "Can't initialize twice"
            if (r0 != 0) goto L9ef
            r4.g()
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            long r9 = r0.nextLong()
            r11 = 0
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 != 0) goto Lb6
            long r9 = r0.nextLong()
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 != 0) goto Lb6
            Re.m0 r0 = r4.j()
            java.lang.String r11 = "Utils falling back to Random for random id"
            Re.o0 r0 = r0.f17994j
            r0.b(r11)
        Lb6:
            java.util.concurrent.atomic.AtomicLong r0 = r4.f18045d
            r0.set(r9)
            Re.R0 r0 = r4.f18141a
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f17598h0
            r0.incrementAndGet()
            r9 = 1
            r4.f18207b = r9
            Re.x0 r10 = r2.f17597h
            boolean r0 = r10.f18207b
            if (r0 != 0) goto L9e9
            Re.R0 r0 = r10.f18141a
            android.content.Context r0 = r0.f17583a
            java.lang.String r11 = "com.google.android.gms.measurement.prefs"
            r12 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r11, r12)
            r10.f18197c = r0
            java.lang.String r11 = "has_been_opened"
            boolean r0 = r0.getBoolean(r11, r12)
            r10.f18189U = r0
            if (r0 != 0) goto Lef
            android.content.SharedPreferences r0 = r10.f18197c
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r12 = 1
            r0.putBoolean(r11, r12)
            r0.apply()
        Lef:
            Re.B0 r0 = new Re.B0
            Re.S<java.lang.Long> r11 = Re.I.f17357d
            r12 = 0
            java.lang.Object r11 = r11.a(r12)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            r13 = 0
            long r11 = java.lang.Math.max(r13, r11)
            r0.<init>(r10, r11)
            r10.f18200f = r0
            Re.R0 r0 = r10.f18141a
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f17598h0
            r0.incrementAndGet()
            r10.f18207b = r9
            Re.b0 r11 = r2.f17581Y
            boolean r0 = r11.f17900b
            if (r0 != 0) goto L9e3
            java.lang.String r0 = "string"
            Re.R0 r12 = r11.f18141a
            android.content.Context r13 = r12.f17583a
            java.lang.String r14 = r12.f17577U
            java.lang.String r13 = r13.getPackageName()
            android.content.Context r15 = r12.f17583a
            r16 = r6
            android.content.pm.PackageManager r6 = r15.getPackageManager()
            java.lang.String r8 = ""
            java.lang.String r18 = "unknown"
            java.lang.String r19 = "Unknown"
            r20 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r6 != 0) goto L152
            Re.m0 r9 = r11.j()
            Re.n0 r7 = Re.C1947m0.m(r13)
            Re.o0 r9 = r9.f17991f
            r22 = r3
            java.lang.String r3 = "PackageManager is null, app identity information might be inaccurate. appId"
            r9.a(r7, r3)
            r23 = r6
            r3 = r18
            r6 = r19
            r7 = r6
        L14e:
            r9 = r20
            goto L1c3
        L152:
            r22 = r3
            java.lang.String r18 = r6.getInstallerPackageName(r13)     // Catch: java.lang.IllegalArgumentException -> L15b
        L158:
            r3 = r18
            goto L16b
        L15b:
            Re.m0 r3 = r11.j()
            Re.n0 r7 = Re.C1947m0.m(r13)
            Re.o0 r3 = r3.f17991f
            java.lang.String r9 = "Error retrieving app installer package name. appId"
            r3.a(r7, r9)
            goto L158
        L16b:
            if (r3 != 0) goto L172
            java.lang.String r3 = "manual_install"
        L16f:
            r18 = r3
            goto L17c
        L172:
            java.lang.String r7 = "com.android.vending"
            boolean r7 = r7.equals(r3)
            if (r7 == 0) goto L16f
            r18 = r8
        L17c:
            java.lang.String r3 = r15.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1af
            r7 = 0
            android.content.pm.PackageInfo r3 = r6.getPackageInfo(r3, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1af
            if (r3 == 0) goto L1a6
            android.content.pm.ApplicationInfo r7 = r3.applicationInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1af
            java.lang.CharSequence r7 = r6.getApplicationLabel(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1af
            boolean r9 = android.text.TextUtils.isEmpty(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1af
            if (r9 != 0) goto L198
            java.lang.String r7 = r7.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1af
            goto L19a
        L198:
            r7 = r19
        L19a:
            java.lang.String r9 = r3.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b1
            int r3 = r3.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a3
            r20 = r3
            r19 = r9
            goto L1a8
        L1a3:
            r19 = r9
            goto L1b1
        L1a6:
            r7 = r19
        L1a8:
            r23 = r6
        L1aa:
            r3 = r18
            r6 = r19
            goto L14e
        L1af:
            r7 = r19
        L1b1:
            Re.m0 r3 = r11.j()
            Re.n0 r9 = Re.C1947m0.m(r13)
            Re.o0 r3 = r3.f17991f
            r23 = r6
            java.lang.String r6 = "Error retrieving package info. appId, appName"
            r3.c(r6, r9, r7)
            goto L1aa
        L1c3:
            r11.f17715c = r13
            r11.f17718f = r3
            r11.f17716d = r6
            r11.f17717e = r9
            r11.f17719g = r7
            r6 = 0
            r11.f17720h = r6
            java.lang.String r3 = r12.f17585b
            boolean r6 = android.text.TextUtils.isEmpty(r3)
            r7 = 1
            if (r6 != 0) goto L1e6
            java.lang.String r6 = "am"
            java.lang.String r9 = r12.f17587c
            boolean r6 = r6.equals(r9)
            if (r6 == 0) goto L1e6
            r6 = r7
            goto L1e7
        L1e6:
            r6 = 0
        L1e7:
            int r9 = r12.m()
            if (r9 == 0) goto L26c
            if (r9 == r7) goto L25e
            r7 = 3
            if (r9 == r7) goto L250
            r7 = 4
            if (r9 == r7) goto L242
            r7 = 6
            if (r9 == r7) goto L234
            r7 = 7
            if (r9 == r7) goto L226
            r7 = 8
            if (r9 == r7) goto L218
            Re.m0 r7 = r11.j()
            r19 = r6
            java.lang.String r6 = "App measurement disabled"
            Re.o0 r7 = r7.f17996x
            r7.b(r6)
            Re.m0 r6 = r11.j()
            java.lang.String r7 = "Invalid scion state in identity"
            Re.o0 r6 = r6.f17992g
            r6.b(r7)
            goto L279
        L218:
            r19 = r6
            Re.m0 r6 = r11.j()
            java.lang.String r7 = "App measurement disabled due to denied storage consent"
            Re.o0 r6 = r6.f17996x
            r6.b(r7)
            goto L279
        L226:
            r19 = r6
            Re.m0 r6 = r11.j()
            java.lang.String r7 = "App measurement disabled via the global data collection setting"
            Re.o0 r6 = r6.f17996x
            r6.b(r7)
            goto L279
        L234:
            r19 = r6
            Re.m0 r6 = r11.j()
            java.lang.String r7 = "App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics"
            Re.o0 r6 = r6.l
            r6.b(r7)
            goto L279
        L242:
            r19 = r6
            Re.m0 r6 = r11.j()
            java.lang.String r7 = "App measurement disabled via the manifest"
            Re.o0 r6 = r6.f17996x
            r6.b(r7)
            goto L279
        L250:
            r19 = r6
            Re.m0 r6 = r11.j()
            java.lang.String r7 = "App measurement disabled by setAnalyticsCollectionEnabled(false)"
            Re.o0 r6 = r6.f17996x
            r6.b(r7)
            goto L279
        L25e:
            r19 = r6
            Re.m0 r6 = r11.j()
            java.lang.String r7 = "App measurement deactivated via the manifest"
            Re.o0 r6 = r6.f17996x
            r6.b(r7)
            goto L279
        L26c:
            r19 = r6
            Re.m0 r6 = r11.j()
            java.lang.String r7 = "App measurement collection enabled"
            Re.o0 r6 = r6.f17987H
            r6.b(r7)
        L279:
            if (r9 != 0) goto L27d
            r7 = 1
            goto L27e
        L27d:
            r7 = 0
        L27e:
            r11.f17724y = r8
            r11.f17711H = r8
            if (r19 == 0) goto L286
            r11.f17711H = r3
        L286:
            java.lang.String r6 = "google_app_id"
            p283ne.C5538m.h(r15)     // Catch: java.lang.IllegalStateException -> L2dc
            android.content.res.Resources r9 = r15.getResources()     // Catch: java.lang.IllegalStateException -> L2dc
            boolean r18 = android.text.TextUtils.isEmpty(r14)     // Catch: java.lang.IllegalStateException -> L2dc
            if (r18 != 0) goto L297
            r3 = r14
            goto L29d
        L297:
            java.lang.String r18 = Re.M0.a(r15)     // Catch: java.lang.IllegalStateException -> L2dc
            r3 = r18
        L29d:
            int r3 = r9.getIdentifier(r6, r0, r3)     // Catch: java.lang.IllegalStateException -> L2dc
            if (r3 != 0) goto L2a5
        L2a3:
            r3 = 0
            goto L2a9
        L2a5:
            java.lang.String r3 = r9.getString(r3)     // Catch: android.content.res.Resources.NotFoundException -> L2a3 java.lang.IllegalStateException -> L2dc
        L2a9:
            boolean r6 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.IllegalStateException -> L2dc
            if (r6 == 0) goto L2b0
            goto L2b1
        L2b0:
            r8 = r3
        L2b1:
            r11.f17724y = r8     // Catch: java.lang.IllegalStateException -> L2dc
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.IllegalStateException -> L2dc
            if (r3 != 0) goto L2de
            p283ne.C5538m.h(r15)     // Catch: java.lang.IllegalStateException -> L2dc
            android.content.res.Resources r3 = r15.getResources()     // Catch: java.lang.IllegalStateException -> L2dc
            boolean r6 = android.text.TextUtils.isEmpty(r14)     // Catch: java.lang.IllegalStateException -> L2dc
            if (r6 != 0) goto L2c7
            goto L2cb
        L2c7:
            java.lang.String r14 = Re.M0.a(r15)     // Catch: java.lang.IllegalStateException -> L2dc
        L2cb:
            java.lang.String r6 = "admob_app_id"
            int r0 = r3.getIdentifier(r6, r0, r14)     // Catch: java.lang.IllegalStateException -> L2dc
            if (r0 != 0) goto L2d5
        L2d3:
            r0 = 0
            goto L2d9
        L2d5:
            java.lang.String r0 = r3.getString(r0)     // Catch: android.content.res.Resources.NotFoundException -> L2d3 java.lang.IllegalStateException -> L2dc
        L2d9:
            r11.f17711H = r0     // Catch: java.lang.IllegalStateException -> L2dc
            goto L2de
        L2dc:
            r0 = move-exception
            goto L2fc
        L2de:
            if (r7 == 0) goto L2fa
            Re.m0 r0 = r11.j()     // Catch: java.lang.IllegalStateException -> L2dc
            Re.o0 r0 = r0.f17987H     // Catch: java.lang.IllegalStateException -> L2dc
            java.lang.String r3 = "App measurement enabled for app package, google app id"
            java.lang.String r6 = r11.f17715c     // Catch: java.lang.IllegalStateException -> L2dc
            java.lang.String r7 = r11.f17724y     // Catch: java.lang.IllegalStateException -> L2dc
            boolean r7 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.IllegalStateException -> L2dc
            if (r7 == 0) goto L2f5
            java.lang.String r7 = r11.f17711H     // Catch: java.lang.IllegalStateException -> L2dc
            goto L2f7
        L2f5:
            java.lang.String r7 = r11.f17724y     // Catch: java.lang.IllegalStateException -> L2dc
        L2f7:
            r0.c(r3, r6, r7)     // Catch: java.lang.IllegalStateException -> L2dc
        L2fa:
            r3 = 0
            goto L30c
        L2fc:
            Re.m0 r3 = r11.j()
            Re.n0 r6 = Re.C1947m0.m(r13)
            Re.o0 r3 = r3.f17991f
            java.lang.String r7 = "Fetching Google App Id failed with exception. appId"
            r3.c(r7, r6, r0)
            goto L2fa
        L30c:
            r11.f17722k = r3
            Re.j r6 = r12.f17595g
            r6.getClass()
            java.lang.String r0 = "analytics.safelisted_events"
            p283ne.C5538m.e(r0)
            android.os.Bundle r7 = r6.l()
            if (r7 != 0) goto L32b
            Re.m0 r0 = r6.j()
            java.lang.String r7 = "Failed to load metadata: Metadata bundle is null"
            Re.o0 r0 = r0.f17991f
            r0.b(r7)
        L329:
            r0 = r3
            goto L33a
        L32b:
            boolean r8 = r7.containsKey(r0)
            if (r8 != 0) goto L332
            goto L329
        L332:
            int r0 = r7.getInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L33a:
            if (r0 != 0) goto L33d
            goto L361
        L33d:
            Re.R0 r7 = r6.f18141a     // Catch: android.content.res.Resources.NotFoundException -> L355
            android.content.Context r7 = r7.f17583a     // Catch: android.content.res.Resources.NotFoundException -> L355
            android.content.res.Resources r7 = r7.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L355
            int r0 = r0.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L355
            java.lang.String[] r0 = r7.getStringArray(r0)     // Catch: android.content.res.Resources.NotFoundException -> L355
            if (r0 != 0) goto L350
            goto L361
        L350:
            java.util.List r3 = java.util.Arrays.asList(r0)     // Catch: android.content.res.Resources.NotFoundException -> L355
            goto L361
        L355:
            r0 = move-exception
            Re.m0 r6 = r6.j()
            java.lang.String r7 = "Failed to load string array from metadata: resource not found"
            Re.o0 r6 = r6.f17991f
            r6.a(r0, r7)
        L361:
            if (r3 == 0) goto L392
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L375
            Re.m0 r0 = r11.j()
            java.lang.String r3 = "Safelisted event list is empty. Ignoring"
            Re.o0 r0 = r0.l
            r0.b(r3)
            goto L394
        L375:
            java.util.Iterator r0 = r3.iterator()
        L379:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L392
            java.lang.Object r6 = r0.next()
            java.lang.String r6 = (java.lang.String) r6
            Re.o4 r7 = r11.e()
            java.lang.String r8 = "safelisted event"
            boolean r6 = r7.f0(r8, r6)
            if (r6 != 0) goto L379
            goto L394
        L392:
            r11.f17722k = r3
        L394:
            if (r23 == 0) goto L39d
            boolean r0 = p423ue.a.i(r15)
            r11.f17723x = r0
            goto L3a0
        L39d:
            r7 = 0
            r11.f17723x = r7
        L3a0:
            Re.R0 r0 = r11.f18141a
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f17598h0
            r0.incrementAndGet()
            r3 = 1
            r11.f17900b = r3
            Re.z2 r0 = new Re.z2
            r0.<init>(r2)
            r0.o()
            r2.f17582Z = r0
            boolean r3 = r0.f17900b
            if (r3 != 0) goto L9dd
            Re.R0 r3 = r0.f18141a
            android.content.Context r3 = r3.f17583a
            java.lang.String r5 = "jobscheduler"
            java.lang.Object r3 = r3.getSystemService(r5)
            android.app.job.JobScheduler r3 = (android.app.job.JobScheduler) r3
            r0.f18244c = r3
            Re.R0 r3 = r0.f18141a
            java.util.concurrent.atomic.AtomicInteger r3 = r3.f17598h0
            r3.incrementAndGet()
            r3 = 1
            r0.f17900b = r3
            Re.m0 r0 = r2.f17600j
            Re.R0.h(r0)
            r5 = 118003(0x1ccf3, double:5.8301E-319)
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            Re.o0 r5 = r0.f17996x
            java.lang.String r6 = "App measurement initialized, version"
            r5.a(r3, r6)
            Re.R0.h(r0)
            java.lang.String r3 = "To enable debug logging run: adb shell setprop log.tag.FA VERBOSE"
            r5.b(r3)
            java.lang.String r3 = r22.p()
            java.lang.String r6 = r2.f17585b
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            Re.j r7 = r2.f17595g
            if (r6 == 0) goto L41e
            java.lang.String r6 = r7.f17897c
            boolean r6 = r4.k0(r3, r6)
            if (r6 == 0) goto L40a
            Re.R0.h(r0)
            java.lang.String r3 = "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none."
            r5.b(r3)
            goto L41e
        L40a:
            Re.R0.h(r0)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app "
            r6.<init>(r8)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            r5.b(r3)
        L41e:
            Re.R0.h(r0)
            java.lang.String r3 = "Debug-level message logging enabled"
            Re.o0 r5 = r0.f17997y
            r5.b(r3)
            int r3 = r2.f17594f0
            java.util.concurrent.atomic.AtomicInteger r5 = r2.f17598h0
            int r6 = r5.get()
            if (r3 == r6) goto L44a
            Re.R0.h(r0)
            int r3 = r2.f17594f0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r5 = r5.get()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            Re.o0 r6 = r0.f17991f
            java.lang.String r8 = "Not all components initialized"
            r6.c(r8, r3, r5)
        L44a:
            r3 = 1
            r2.f17584a0 = r3
            com.google.android.gms.internal.measurement.x0 r1 = r1.f17279g
            Re.O0 r3 = r2.f17601k
            Re.R0.h(r3)
            r3.g()
            Re.S<java.lang.Boolean> r3 = Re.I.f17329Q0
            r5 = 0
            boolean r6 = r7.r(r5, r3)
            r5 = 0
            if (r6 == 0) goto L46f
            Re.z2 r6 = r2.r()
            com.google.android.gms.internal.measurement.S1$b r6 = r6.q()
            com.google.android.gms.internal.measurement.S1$b r8 = com.google.android.gms.internal.measurement.S1.b.zzb
            if (r6 != r8) goto L46f
            r6 = 1
            goto L470
        L46f:
            r6 = r5
        L470:
            com.google.android.gms.internal.measurement.C4697t5.a()
            Re.S<java.lang.Boolean> r8 = Re.I.f17339V0
            r9 = 0
            boolean r8 = r7.r(r9, r8)
            r11 = 1
            if (r8 == 0) goto L48d
            Re.R0.g(r4)
            r4.g()
            long r8 = r4.q0()
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 != 0) goto L48d
            goto L48f
        L48d:
            if (r6 == 0) goto L4c6
        L48f:
            Re.R0.g(r4)
            r4.g()
            android.content.IntentFilter r8 = new android.content.IntentFilter
            r8.<init>()
            java.lang.String r9 = "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"
            r8.addAction(r9)
            Re.R0 r9 = r4.f18141a
            Re.j r13 = r9.f17595g
            r14 = 0
            boolean r3 = r13.r(r14, r3)
            if (r3 == 0) goto L4af
            java.lang.String r3 = "com.google.android.gms.measurement.BATCHES_AVAILABLE"
            r8.addAction(r3)
        L4af:
            Re.q4 r3 = new Re.q4
            r3.<init>(r9)
            android.content.Context r9 = r9.f17583a
            r13 = 2
            r14 = 0
            p235l2.a.c(r9, r3, r8, r14, r13)
            Re.m0 r3 = r4.j()
            java.lang.String r8 = "Registered app receiver"
            Re.o0 r3 = r3.f17997y
            r3.b(r8)
        L4c6:
            if (r6 == 0) goto L4dc
            Re.z2 r3 = r2.r()
            Re.S<java.lang.Long> r6 = Re.I.f17300C
            r14 = 0
            java.lang.Object r6 = r6.a(r14)
            java.lang.Long r6 = (java.lang.Long) r6
            long r8 = r6.longValue()
            r3.p(r8)
        L4dc:
            Re.R0.g(r10)
            Re.y1 r3 = r10.s()
            java.lang.String r6 = "google_analytics_default_allow_ad_storage"
            Re.A1 r6 = r7.o(r6, r5)
            java.lang.String r8 = "google_analytics_default_allow_analytics_storage"
            Re.A1 r8 = r7.o(r8, r5)
            Re.A1 r9 = Re.A1.zza
            r13 = 100
            java.lang.String r14 = "consent_source"
            java.lang.Class<Re.y1$a> r15 = Re.C2007y1.a.class
            r18 = r11
            r11 = -10
            Re.I1 r5 = r2.f17574M
            if (r6 != r9) goto L501
            if (r8 == r9) goto L526
        L501:
            android.content.SharedPreferences r12 = r10.q()
            int r12 = r12.getInt(r14, r13)
            boolean r12 = Re.C2007y1.h(r11, r12)
            if (r12 == 0) goto L526
            java.util.EnumMap r12 = new java.util.EnumMap
            r12.<init>(r15)
            Re.y1$a r13 = Re.C2007y1.a.zza
            r12.put(r13, r6)
            Re.y1$a r6 = Re.C2007y1.a.zzb
            r12.put(r6, r8)
            Re.y1 r6 = new Re.y1
            r6.<init>(r12, r11)
            r8 = 0
            goto L59c
        L526:
            Re.b0 r6 = r2.o()
            java.lang.String r6 = r6.q()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto L549
            int r6 = r3.f18230b
            if (r6 == 0) goto L54b
            r8 = 30
            if (r6 == r8) goto L54b
            r12 = 10
            if (r6 == r12) goto L54b
            if (r6 == r8) goto L54b
            if (r6 == r8) goto L54b
            r8 = 40
            if (r6 != r8) goto L549
            goto L54b
        L549:
            r8 = 0
            goto L558
        L54b:
            Re.R0.e(r5)
            Re.y1 r6 = new Re.y1
            r6.<init>(r11)
            r8 = 0
            r5.t(r6, r8)
            goto L59b
        L558:
            Re.b0 r6 = r2.o()
            java.lang.String r6 = r6.q()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L59b
            if (r1 == 0) goto L59b
            android.os.Bundle r6 = r1.f53923g
            if (r6 == 0) goto L59b
            android.content.SharedPreferences r12 = r10.q()
            int r12 = r12.getInt(r14, r13)
            r13 = 30
            boolean r12 = Re.C2007y1.h(r13, r12)
            if (r12 == 0) goto L59b
            Re.y1 r6 = Re.C2007y1.b(r13, r6)
            java.util.EnumMap<Re.y1$a, Re.A1> r12 = r6.f18229a
            java.util.Collection r12 = r12.values()
            java.util.Iterator r12 = r12.iterator()
        L58a:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L59b
            java.lang.Object r13 = r12.next()
            Re.A1 r13 = (Re.A1) r13
            Re.A1 r14 = Re.A1.zza
            if (r13 == r14) goto L58a
            goto L59c
        L59b:
            r6 = 0
        L59c:
            if (r6 == 0) goto L5a6
            Re.R0.e(r5)
            r3 = 1
            r5.t(r6, r3)
            r3 = r6
        L5a6:
            Re.R0.e(r5)
            r5.s(r3)
            r10.g()
            android.content.SharedPreferences r3 = r10.q()
            java.lang.String r6 = "dma_consent_settings"
            r14 = 0
            java.lang.String r3 = r3.getString(r6, r14)
            Re.y r3 = Re.C2005y.b(r3)
            int r3 = r3.f18218a
            java.lang.String r6 = "google_analytics_default_allow_ad_personalization_signals"
            r12 = 1
            Re.A1 r6 = r7.o(r6, r12)
            if (r6 == r9) goto L5d3
            Re.R0.h(r0)
            java.lang.String r13 = "Default ad personalization consent from Manifest"
            Re.o0 r14 = r0.f17987H
            r14.a(r6, r13)
        L5d3:
            java.lang.String r6 = "google_analytics_default_allow_ad_user_data"
            Re.A1 r6 = r7.o(r6, r12)
            Re.R0 r12 = r5.f18141a
            if (r6 == r9) goto L5ff
            boolean r9 = Re.C2007y1.h(r11, r3)
            if (r9 == 0) goto L5ff
            Re.R0.e(r5)
            java.util.EnumMap r1 = new java.util.EnumMap
            r1.<init>(r15)
            Re.y1$a r3 = Re.C2007y1.a.zzc
            r1.put(r3, r6)
            Re.y r3 = new Re.y
            r14 = 0
            r3.<init>(r1, r11, r14, r14)
            r1 = 1
            r5.r(r3, r1)
        L5fa:
            r1 = r5
            r25 = r8
            goto L6a3
        L5ff:
            Re.b0 r6 = r2.o()
            java.lang.String r6 = r6.q()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto L621
            if (r3 == 0) goto L613
            r13 = 30
            if (r3 != r13) goto L621
        L613:
            Re.R0.e(r5)
            Re.y r1 = new Re.y
            r14 = 0
            r1.<init>(r14, r11, r14, r14)
            r3 = 1
            r5.r(r1, r3)
            goto L5fa
        L621:
            Re.b0 r6 = r2.o()
            java.lang.String r6 = r6.q()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L662
            if (r1 == 0) goto L662
            android.os.Bundle r6 = r1.f53923g
            if (r6 == 0) goto L662
            r13 = 30
            boolean r3 = Re.C2007y1.h(r13, r3)
            if (r3 == 0) goto L662
            Re.y r3 = Re.C2005y.a(r13, r6)
            java.util.EnumMap<Re.y1$a, Re.A1> r6 = r3.f18222e
            java.util.Collection r6 = r6.values()
            java.util.Iterator r6 = r6.iterator()
        L64b:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L662
            java.lang.Object r9 = r6.next()
            Re.A1 r9 = (Re.A1) r9
            Re.A1 r11 = Re.A1.zza
            if (r9 == r11) goto L64b
            Re.R0.e(r5)
            r6 = 1
            r5.r(r3, r6)
        L662:
            Re.b0 r3 = r2.o()
            java.lang.String r3 = r3.q()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L5fa
            if (r1 == 0) goto L5fa
            android.os.Bundle r3 = r1.f53923g
            if (r3 == 0) goto L5fa
            Re.A0 r6 = r10.f18184H
            java.lang.String r6 = r6.a()
            if (r6 != 0) goto L5fa
            java.lang.Boolean r3 = Re.C2005y.c(r3)
            if (r3 == 0) goto L5fa
            Re.R0.e(r5)
            java.lang.String r24 = r3.toString()
            se.a r3 = r12.f17572H
            r3.getClass()
            long r26 = java.lang.System.currentTimeMillis()
            java.lang.String r1 = r1.f53921e
            java.lang.String r23 = "allow_personalized_ads"
            r22 = r1
            r21 = r5
            r25 = r8
            r21.B(r22, r23, r24, r25, r26)
            r1 = r21
        L6a3:
            java.lang.String r3 = "google_analytics_tcf_data_enabled"
            java.lang.Boolean r3 = r7.q(r3)
            if (r3 != 0) goto L6ad
            r3 = 1
            goto L6b1
        L6ad:
            boolean r3 = r3.booleanValue()
        L6b1:
            if (r3 == 0) goto L6f5
            Re.R0.h(r0)
            java.lang.String r3 = "TCF client enabled."
            Re.o0 r5 = r0.f17997y
            r5.b(r3)
            Re.R0.e(r1)
            r1.g()
            Re.m0 r3 = r1.j()
            java.lang.String r5 = "Register tcfPrefChangeListener."
            Re.o0 r3 = r3.f17997y
            r3.b(r5)
            Re.U1 r3 = r1.f17422W
            if (r3 != 0) goto L6e2
            Re.d2 r3 = new Re.d2
            r3.<init>(r1, r12)
            r1.f17423X = r3
            Re.U1 r3 = new Re.U1
            r3.<init>()
            r3.f17649a = r1
            r1.f17422W = r3
        L6e2:
            Re.x0 r3 = r1.d()
            android.content.SharedPreferences r3 = r3.p()
            Re.U1 r5 = r1.f17422W
            r3.registerOnSharedPreferenceChangeListener(r5)
            Re.R0.e(r1)
            r1.G()
        L6f5:
            Re.y0 r3 = r10.f18201g
            long r5 = r3.a()
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            long r8 = r2.f17599i0
            if (r5 != 0) goto L712
            Re.R0.h(r0)
            java.lang.Long r5 = java.lang.Long.valueOf(r8)
            Re.o0 r6 = r0.f17987H
            java.lang.String r11 = "Persisting first open"
            r6.a(r5, r11)
            r3.b(r8)
        L712:
            Re.R0.e(r1)
            Re.t4 r5 = r1.f17419T
            boolean r6 = r5.b()
            if (r6 == 0) goto L730
            boolean r6 = r5.c()
            if (r6 == 0) goto L730
            Re.R0 r5 = r5.f18137a
            Re.x0 r5 = r5.f17597h
            Re.R0.g(r5)
            Re.A0 r5 = r5.f18194Z
            r14 = 0
            r5.b(r14)
        L730:
            boolean r5 = r2.l()
            if (r5 != 0) goto L7a4
            boolean r3 = r2.i()
            if (r3 == 0) goto L79f
            Re.R0.g(r4)
            java.lang.String r3 = "android.permission.INTERNET"
            boolean r3 = r4.l0(r3)
            if (r3 != 0) goto L751
            Re.R0.h(r0)
            java.lang.String r3 = "App is missing INTERNET permission"
            Re.o0 r5 = r0.f17991f
            r5.b(r3)
        L751:
            java.lang.String r3 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r3 = r4.l0(r3)
            if (r3 != 0) goto L763
            Re.R0.h(r0)
            java.lang.String r3 = "App is missing ACCESS_NETWORK_STATE permission"
            Re.o0 r5 = r0.f17991f
            r5.b(r3)
        L763:
            android.content.Context r3 = r2.f17583a
            ue.b r5 = p423ue.c.a(r3)
            boolean r5 = r5.c()
            if (r5 != 0) goto L795
            boolean r5 = r7.u()
            if (r5 != 0) goto L795
            boolean r5 = Re.o4.R(r3)
            if (r5 != 0) goto L785
            Re.R0.h(r0)
            java.lang.String r5 = "AppMeasurementReceiver not registered/enabled"
            Re.o0 r8 = r0.f17991f
            r8.b(r5)
        L785:
            boolean r3 = Re.o4.e0(r3)
            if (r3 != 0) goto L795
            Re.R0.h(r0)
            java.lang.String r3 = "AppMeasurementService not registered/enabled"
            Re.o0 r5 = r0.f17991f
            r5.b(r3)
        L795:
            Re.R0.h(r0)
            java.lang.String r3 = "Uploading is not possible. App measurement disabled"
            Re.o0 r5 = r0.f17991f
            r5.b(r3)
        L79f:
            r6 = r7
            r17 = r12
            goto L95f
        L7a4:
            Re.b0 r5 = r2.o()
            java.lang.String r5 = r5.q()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            Re.A0 r11 = r10.f18202h
            if (r5 == 0) goto L7ca
            Re.b0 r5 = r2.o()
            r5.n()
            java.lang.String r5 = r5.f17711H
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L7c4
            goto L7ca
        L7c4:
            r20 = r7
            r17 = r12
            goto L89e
        L7ca:
            r2.t()
            Re.b0 r5 = r2.o()
            java.lang.String r5 = r5.q()
            r10.g()
            android.content.SharedPreferences r13 = r10.q()
            java.lang.String r14 = "gmp_app_id"
            r15 = 0
            java.lang.String r13 = r13.getString(r14, r15)
            Re.b0 r6 = r2.o()
            r6.n()
            java.lang.String r6 = r6.f17711H
            r10.g()
            r17 = r12
            android.content.SharedPreferences r12 = r10.q()
            r20 = r7
            java.lang.String r7 = "admob_app_id"
            java.lang.String r12 = r12.getString(r7, r15)
            boolean r5 = Re.o4.V(r5, r13, r6, r12)
            if (r5 == 0) goto L86b
            Re.R0.h(r0)
            java.lang.String r5 = "Rechecking which service to use due to a GMP App Id change"
            Re.o0 r6 = r0.f17996x
            r6.b(r5)
            r10.g()
            r10.g()
            android.content.SharedPreferences r5 = r10.q()
            java.lang.String r6 = "measurement_enabled"
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L82d
            android.content.SharedPreferences r5 = r10.q()
            r12 = 1
            boolean r5 = r5.getBoolean(r6, r12)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L82e
        L82d:
            r5 = 0
        L82e:
            android.content.SharedPreferences r12 = r10.q()
            android.content.SharedPreferences$Editor r12 = r12.edit()
            r12.clear()
            r12.apply()
            if (r5 == 0) goto L853
            r10.g()
            android.content.SharedPreferences r12 = r10.q()
            android.content.SharedPreferences$Editor r12 = r12.edit()
            boolean r5 = r5.booleanValue()
            r12.putBoolean(r6, r5)
            r12.apply()
        L853:
            Re.e0 r5 = r2.p()
            r5.r()
            Re.K2 r5 = r2.f17579W
            r5.v()
            Re.K2 r5 = r2.f17579W
            r5.u()
            r3.b(r8)
            r15 = 0
            r11.b(r15)
        L86b:
            Re.b0 r3 = r2.o()
            java.lang.String r3 = r3.q()
            r10.g()
            android.content.SharedPreferences r5 = r10.q()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            r5.putString(r14, r3)
            r5.apply()
            Re.b0 r3 = r2.o()
            r3.n()
            java.lang.String r3 = r3.f17711H
            r10.g()
            android.content.SharedPreferences r5 = r10.q()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            r5.putString(r7, r3)
            r5.apply()
        L89e:
            Re.y1 r3 = r10.s()
            Re.y1$a r5 = Re.C2007y1.a.zzb
            boolean r3 = r3.i(r5)
            if (r3 != 0) goto L8ae
            r14 = 0
            r11.b(r14)
        L8ae:
            Re.R0.e(r1)
            java.lang.String r3 = r11.a()
            r1.J(r3)
            Re.R0.g(r4)
            Re.R0 r3 = r4.f18141a     // Catch: java.lang.ClassNotFoundException -> L8c9
            android.content.Context r3 = r3.f17583a     // Catch: java.lang.ClassNotFoundException -> L8c9
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L8c9
            java.lang.String r5 = "com.google.firebase.remoteconfig.FirebaseRemoteConfig"
            r3.loadClass(r5)     // Catch: java.lang.ClassNotFoundException -> L8c9
            goto L8e3
        L8c9:
            Re.A0 r3 = r10.f18193Y
            java.lang.String r5 = r3.a()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L8e3
            Re.R0.h(r0)
            java.lang.String r5 = "Remote config removed with active feature rollouts"
            Re.o0 r6 = r0.f17994j
            r6.b(r5)
            r14 = 0
            r3.b(r14)
        L8e3:
            Re.b0 r3 = r2.o()
            java.lang.String r3 = r3.q()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L904
            Re.b0 r3 = r2.o()
            r3.n()
            java.lang.String r3 = r3.f17711H
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L901
            goto L904
        L901:
            r6 = r20
            goto L95f
        L904:
            boolean r3 = r2.i()
            android.content.SharedPreferences r5 = r10.f18197c
            if (r5 != 0) goto L90f
            r5 = r25
            goto L915
        L90f:
            java.lang.String r6 = "deferred_analytics_collection"
            boolean r5 = r5.contains(r6)
        L915:
            if (r5 != 0) goto L932
            java.lang.String r5 = "firebase_analytics_collection_deactivated"
            r6 = r20
            java.lang.Boolean r5 = r6.q(r5)
            if (r5 == 0) goto L929
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L929
            r5 = 1
            goto L92a
        L929:
            r5 = 0
        L92a:
            if (r5 != 0) goto L934
            r5 = r3 ^ 1
            r10.o(r5)
            goto L934
        L932:
            r6 = r20
        L934:
            if (r3 == 0) goto L93c
            Re.R0.e(r1)
            r1.D()
        L93c:
            Re.B3 r3 = r2.l
            Re.R0.e(r3)
            Re.J3 r3 = r3.f17192e
            r3.a()
            Re.K2 r3 = r2.s()
            java.util.concurrent.atomic.AtomicReference r5 = new java.util.concurrent.atomic.AtomicReference
            r5.<init>()
            r3.s(r5)
            Re.K2 r3 = r2.s()
            Re.z0 r5 = r10.f18196b0
            android.os.Bundle r5 = r5.a()
            r3.r(r5)
        L95f:
            com.google.android.gms.internal.measurement.C4697t5.a()
            Re.S<java.lang.Boolean> r3 = Re.I.f17339V0
            r14 = 0
            boolean r3 = r6.r(r14, r3)
            if (r3 == 0) goto L9d6
            Re.R0.g(r4)
            r4.g()
            long r3 = r4.q0()
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r3 != 0) goto L97b
            r3 = 1
            goto L97c
        L97b:
            r3 = 0
        L97c:
            if (r3 == 0) goto L9d6
            Re.S<java.lang.Integer> r3 = Re.I.f17405v0
            r14 = 0
            java.lang.Object r3 = r3.a(r14)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            long r3 = (long) r3
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            java.util.Random r5 = new java.util.Random
            r5.<init>()
            r6 = 5000(0x1388, float:7.006E-42)
            int r5 = r5.nextInt(r6)
            long r5 = (long) r5
            long r3 = r3 + r5
            se.a r2 = r2.f17572H
            r2.getClass()
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r3 = r3 - r5
            r5 = 500(0x1f4, double:2.47E-321)
            long r2 = java.lang.Math.max(r5, r3)
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 <= 0) goto L9be
            Re.R0.h(r0)
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            Re.o0 r0 = r0.f17987H
            java.lang.String r5 = "Waiting to fetch trigger URIs until some time after boot. Delay in millis"
            r0.a(r4, r5)
        L9be:
            Re.R0.e(r1)
            r1.g()
            Re.W1 r0 = r1.f17433x
            if (r0 != 0) goto L9d1
            Re.W1 r0 = new Re.W1
            r4 = r17
            r0.<init>(r1, r4)
            r1.f17433x = r0
        L9d1:
            Re.W1 r0 = r1.f17433x
            r0.b(r2)
        L9d6:
            Re.w0 r0 = r10.f18186M
            r3 = 1
            r0.a(r3)
            return
        L9dd:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
        L9e3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
        L9e9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
        L9ef:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
    }
}
