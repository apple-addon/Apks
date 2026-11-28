package Re;

/* JADX INFO: renamed from: Re.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1973r2 implements android.app.Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f18088a;

    public C1973r2(Re.I1 r1) {
            r0 = this;
            r0.<init>()
            r0.f18088a = r1
            return
    }

    public final void a(com.google.android.gms.internal.measurement.A0 r3) {
            r2 = this;
            Re.I1 r2 = r2.f18088a
            Re.F2 r2 = r2.i()
            java.lang.Object r0 = r2.f17255x
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.A0 r1 = r2.f17251g     // Catch: java.lang.Throwable -> L15
            boolean r1 = java.util.Objects.equals(r1, r3)     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L17
            r1 = 0
            r2.f17251g = r1     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r2 = move-exception
            goto L2f
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            Re.R0 r0 = r2.f18141a
            Re.j r0 = r0.f17595g
            boolean r0 = r0.t()
            if (r0 != 0) goto L23
            return
        L23:
            java.util.concurrent.ConcurrentHashMap r2 = r2.f17250f
            int r3 = r3.f53383a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.remove(r3)
            return
        L2f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r2
    }

    public final void b(com.google.android.gms.internal.measurement.A0 r10, android.os.Bundle r11) {
            r9 = this;
            Re.I1 r1 = r9.f18088a
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            Re.o0 r0 = r0.f17987H     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            java.lang.String r2 = "onActivityCreated"
            r0.b(r2)     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            android.content.Intent r0 = r10.f53385c     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            if (r0 != 0) goto L19
            Re.F2 r9 = r1.i()
            r9.s(r10, r11)
            return
        L19:
            android.net.Uri r2 = r0.getData()     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            if (r2 == 0) goto L2e
            boolean r3 = r2.isHierarchical()     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            if (r3 == 0) goto L2e
        L25:
            r6 = r2
            goto L47
        L27:
            r0 = move-exception
            r9 = r0
            goto L9d
        L2b:
            r0 = move-exception
            r9 = r0
            goto L8a
        L2e:
            android.os.Bundle r2 = r0.getExtras()     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            if (r2 == 0) goto L45
            java.lang.String r3 = "com.android.vending.referral_url"
            java.lang.String r2 = r2.getString(r3)     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            if (r3 != 0) goto L45
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            goto L25
        L45:
            r2 = 0
            goto L25
        L47:
            if (r6 == 0) goto L82
            boolean r2 = r6.isHierarchical()     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            if (r2 != 0) goto L50
            goto L82
        L50:
            r1.e()     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            boolean r0 = Re.o4.S(r0)     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            if (r0 == 0) goto L5d
            java.lang.String r0 = "gs"
        L5b:
            r7 = r0
            goto L60
        L5d:
            java.lang.String r0 = "auto"
            goto L5b
        L60:
            java.lang.String r0 = "referrer"
            java.lang.String r8 = r6.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            if (r11 != 0) goto L6b
            r0 = 1
        L69:
            r5 = r0
            goto L6d
        L6b:
            r0 = 0
            goto L69
        L6d:
            Re.O0 r0 = r1.k()     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            Re.t2 r3 = new Re.t2     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            r4 = r9
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            r0.r(r3)     // Catch: java.lang.Throwable -> L27 java.lang.RuntimeException -> L2b
            Re.F2 r9 = r1.i()
            r9.s(r10, r11)
            return
        L82:
            Re.F2 r9 = r1.i()
            r9.s(r10, r11)
            return
        L8a:
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> L27
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = "Throwable caught in onActivityCreated"
            r0.a(r9, r2)     // Catch: java.lang.Throwable -> L27
            Re.F2 r9 = r1.i()
            r9.s(r10, r11)
            return
        L9d:
            Re.F2 r0 = r1.i()
            r0.s(r10, r11)
            throw r9
    }

    public final void c(com.google.android.gms.internal.measurement.A0 r6) {
            r5 = this;
            Re.I1 r0 = r5.f18088a
            Re.F2 r0 = r0.i()
            java.lang.Object r1 = r0.f17255x
            monitor-enter(r1)
            r2 = 0
            r0.l = r2     // Catch: java.lang.Throwable -> L69
            r2 = 1
            r0.f17252h = r2     // Catch: java.lang.Throwable -> L69
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L69
            Re.R0 r1 = r0.f18141a
            se.a r1 = r1.f17572H
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            Re.R0 r3 = r0.f18141a
            Re.j r3 = r3.f17595g
            boolean r3 = r3.t()
            r4 = 0
            if (r3 != 0) goto L35
            r0.f17247c = r4
            Re.O0 r6 = r0.k()
            Re.J2 r3 = new Re.J2
            r3.<init>(r0, r1)
            r6.r(r3)
            goto L4b
        L35:
            Re.D2 r6 = r0.v(r6)
            Re.D2 r3 = r0.f17247c
            r0.f17248d = r3
            r0.f17247c = r4
            Re.O0 r3 = r0.k()
            Re.I2 r4 = new Re.I2
            r4.<init>(r0, r6, r1)
            r3.r(r4)
        L4b:
            Re.I1 r5 = r5.f18088a
            Re.B3 r5 = r5.l()
            Re.R0 r6 = r5.f18141a
            se.a r6 = r6.f17572H
            r6.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            Re.O0 r6 = r5.k()
            Re.D3 r2 = new Re.D3
            r2.<init>(r5, r0)
            r6.r(r2)
            return
        L69:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L69
            throw r5
    }

    public final void d(com.google.android.gms.internal.measurement.A0 r4, android.os.Bundle r5) {
            r3 = this;
            Re.I1 r3 = r3.f18088a
            Re.F2 r3 = r3.i()
            Re.R0 r0 = r3.f18141a
            Re.j r0 = r0.f17595g
            boolean r0 = r0.t()
            if (r0 != 0) goto L11
            goto L24
        L11:
            if (r5 != 0) goto L14
            goto L24
        L14:
            java.util.concurrent.ConcurrentHashMap r3 = r3.f17250f
            int r4 = r4.f53383a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r3 = r3.get(r4)
            Re.D2 r3 = (Re.D2) r3
            if (r3 != 0) goto L25
        L24:
            return
        L25:
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r0 = "id"
            long r1 = r3.f17227c
            r4.putLong(r0, r1)
            java.lang.String r0 = "name"
            java.lang.String r1 = r3.f17225a
            r4.putString(r0, r1)
            java.lang.String r0 = "referrer_name"
            java.lang.String r3 = r3.f17226b
            r4.putString(r0, r3)
            java.lang.String r3 = "com.google.app_measurement.screen_service"
            r5.putBundle(r3, r4)
            return
    }

    public final void e(com.google.android.gms.internal.measurement.A0 r6) {
            r5 = this;
            Re.I1 r0 = r5.f18088a
            Re.B3 r0 = r0.l()
            Re.R0 r1 = r0.f18141a
            se.a r1 = r1.f17572H
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            Re.O0 r3 = r0.k()
            Re.A3 r4 = new Re.A3
            r4.<init>(r0, r1)
            r3.r(r4)
            Re.I1 r5 = r5.f18088a
            Re.F2 r5 = r5.i()
            java.lang.Object r0 = r5.f17255x
            monitor-enter(r0)
            r1 = 1
            r5.l = r1     // Catch: java.lang.Throwable -> L54
            com.google.android.gms.internal.measurement.A0 r1 = r5.f17251g     // Catch: java.lang.Throwable -> L54
            boolean r1 = java.util.Objects.equals(r6, r1)     // Catch: java.lang.Throwable -> L54
            r2 = 0
            if (r1 != 0) goto L59
            java.lang.Object r1 = r5.f17255x     // Catch: java.lang.Throwable -> L54
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L54
            r5.f17251g = r6     // Catch: java.lang.Throwable -> L56
            r5.f17252h = r2     // Catch: java.lang.Throwable -> L56
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            Re.R0 r1 = r5.f18141a     // Catch: java.lang.Throwable -> L54
            Re.j r1 = r1.f17595g     // Catch: java.lang.Throwable -> L54
            boolean r1 = r1.t()     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto L59
            r1 = 0
            r5.f17253j = r1     // Catch: java.lang.Throwable -> L54
            Re.O0 r1 = r5.k()     // Catch: java.lang.Throwable -> L54
            Re.L2 r3 = new Re.L2     // Catch: java.lang.Throwable -> L54
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L54
            r1.r(r3)     // Catch: java.lang.Throwable -> L54
            goto L59
        L54:
            r5 = move-exception
            goto L9e
        L56:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            throw r5     // Catch: java.lang.Throwable -> L54
        L59:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            Re.R0 r0 = r5.f18141a
            Re.j r0 = r0.f17595g
            boolean r0 = r0.t()
            if (r0 != 0) goto L76
            Re.D2 r6 = r5.f17253j
            r5.f17247c = r6
            Re.O0 r6 = r5.k()
            Re.G2 r0 = new Re.G2
            r1 = 0
            r0.<init>(r5, r1)
            r6.r(r0)
            return
        L76:
            Re.D2 r0 = r5.v(r6)
            java.lang.String r6 = r6.f53384b
            r5.t(r6, r0, r2)
            Re.R0 r5 = r5.f18141a
            Re.w r5 = r5.f17575Q
            Re.R0.d(r5)
            Re.R0 r6 = r5.f18141a
            se.a r6 = r6.f17572H
            r6.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            Re.O0 r6 = r5.k()
            Re.L r2 = new Re.L
            r2.<init>(r5, r0)
            r6.r(r2)
            return
        L9e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            throw r5
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.b(r1, r2)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(android.app.Activity r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.a(r1)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(android.app.Activity r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.c(r1)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(android.app.Activity r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.e(r1)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.d(r1, r2)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(android.app.Activity r1) {
            r0 = this;
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(android.app.Activity r1) {
            r0 = this;
            return
    }
}
