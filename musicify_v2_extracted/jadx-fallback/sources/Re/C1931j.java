package Re;

/* JADX INFO: renamed from: Re.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1931j extends Re.C1987u1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Boolean f17896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f17897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Re.InterfaceC1941l f17898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Boolean f17899e;

    public final double h(java.lang.String r3, Re.S<java.lang.Double> r4) {
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Object r2 = r4.a(r1)
            java.lang.Double r2 = (java.lang.Double) r2
            double r2 = r2.doubleValue()
            return r2
        L12:
            Re.l r2 = r2.f17898d
            java.lang.String r0 = r4.f17617a
            java.lang.String r2 = r2.c(r3, r0)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L2b
            java.lang.Object r2 = r4.a(r1)
            java.lang.Double r2 = (java.lang.Double) r2
            double r2 = r2.doubleValue()
            return r2
        L2b:
            double r2 = java.lang.Double.parseDouble(r2)     // Catch: java.lang.NumberFormatException -> L3e
            java.lang.Double r2 = java.lang.Double.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L3e
            java.lang.Object r2 = r4.a(r2)     // Catch: java.lang.NumberFormatException -> L3e
            java.lang.Double r2 = (java.lang.Double) r2     // Catch: java.lang.NumberFormatException -> L3e
            double r2 = r2.doubleValue()     // Catch: java.lang.NumberFormatException -> L3e
            return r2
        L3e:
            java.lang.Object r2 = r4.a(r1)
            java.lang.Double r2 = (java.lang.Double) r2
            double r2 = r2.doubleValue()
            return r2
    }

    public final java.lang.String i(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = ""
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.String r2 = "android.os.SystemProperties"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L25 java.lang.NoSuchMethodException -> L27 java.lang.ClassNotFoundException -> L29
            java.lang.String r3 = "get"
            java.lang.Class[] r1 = new java.lang.Class[]{r1, r1}     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L25 java.lang.NoSuchMethodException -> L27 java.lang.ClassNotFoundException -> L29
            java.lang.reflect.Method r1 = r2.getMethod(r3, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L25 java.lang.NoSuchMethodException -> L27 java.lang.ClassNotFoundException -> L29
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r0}     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L25 java.lang.NoSuchMethodException -> L27 java.lang.ClassNotFoundException -> L29
            r2 = 0
            java.lang.Object r5 = r1.invoke(r2, r5)     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L25 java.lang.NoSuchMethodException -> L27 java.lang.ClassNotFoundException -> L29
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L25 java.lang.NoSuchMethodException -> L27 java.lang.ClassNotFoundException -> L29
            p283ne.C5538m.h(r5)     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L25 java.lang.NoSuchMethodException -> L27 java.lang.ClassNotFoundException -> L29
            return r5
        L23:
            r5 = move-exception
            goto L2b
        L25:
            r5 = move-exception
            goto L37
        L27:
            r5 = move-exception
            goto L43
        L29:
            r5 = move-exception
            goto L4f
        L2b:
            Re.m0 r4 = r4.j()
            java.lang.String r1 = "SystemProperties.get() threw an exception"
            Re.o0 r4 = r4.f17991f
            r4.a(r5, r1)
            goto L5a
        L37:
            Re.m0 r4 = r4.j()
            java.lang.String r1 = "Could not access SystemProperties.get()"
            Re.o0 r4 = r4.f17991f
            r4.a(r5, r1)
            goto L5a
        L43:
            Re.m0 r4 = r4.j()
            java.lang.String r1 = "Could not find SystemProperties.get() method"
            Re.o0 r4 = r4.f17991f
            r4.a(r5, r1)
            goto L5a
        L4f:
            Re.m0 r4 = r4.j()
            java.lang.String r1 = "Could not find SystemProperties class"
            Re.o0 r4 = r4.f17991f
            r4.a(r5, r1)
        L5a:
            return r0
    }

    public final android.os.Bundle l() {
            r4 = this;
            Re.R0 r0 = r4.f18141a
            r1 = 0
            android.content.Context r2 = r0.f17583a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            if (r2 != 0) goto L19
            Re.m0 r0 = r4.j()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            Re.o0 r0 = r0.f17991f     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            java.lang.String r2 = "Failed to load metadata: PackageManager is null"
            r0.b(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            return r1
        L17:
            r0 = move-exception
            goto L3c
        L19:
            android.content.Context r2 = r0.f17583a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            ue.b r2 = p423ue.c.a(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            android.content.Context r0 = r0.f17583a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            java.lang.String r0 = r0.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r0 = r2.a(r3, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            if (r0 != 0) goto L39
            Re.m0 r0 = r4.j()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            Re.o0 r0 = r0.f17991f     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            java.lang.String r2 = "Failed to load metadata: ApplicationInfo is null"
            r0.b(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            return r1
        L39:
            android.os.Bundle r4 = r0.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17
            return r4
        L3c:
            Re.m0 r4 = r4.j()
            java.lang.String r2 = "Failed to load metadata: Package name not found"
            Re.o0 r4 = r4.f17991f
            r4.a(r0, r2)
            return r1
    }

    public final int m(java.lang.String r3, Re.S<java.lang.Integer> r4) {
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Object r2 = r4.a(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            return r2
        L12:
            Re.l r2 = r2.f17898d
            java.lang.String r0 = r4.f17617a
            java.lang.String r2 = r2.c(r3, r0)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L2b
            java.lang.Object r2 = r4.a(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            return r2
        L2b:
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L3e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L3e
            java.lang.Object r2 = r4.a(r2)     // Catch: java.lang.NumberFormatException -> L3e
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.NumberFormatException -> L3e
            int r2 = r2.intValue()     // Catch: java.lang.NumberFormatException -> L3e
            return r2
        L3e:
            java.lang.Object r2 = r4.a(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            return r2
    }

    public final long n(java.lang.String r3, Re.S<java.lang.Long> r4) {
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Object r2 = r4.a(r1)
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            return r2
        L12:
            Re.l r2 = r2.f17898d
            java.lang.String r0 = r4.f17617a
            java.lang.String r2 = r2.c(r3, r0)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L2b
            java.lang.Object r2 = r4.a(r1)
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            return r2
        L2b:
            long r2 = java.lang.Long.parseLong(r2)     // Catch: java.lang.NumberFormatException -> L3e
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L3e
            java.lang.Object r2 = r4.a(r2)     // Catch: java.lang.NumberFormatException -> L3e
            java.lang.Long r2 = (java.lang.Long) r2     // Catch: java.lang.NumberFormatException -> L3e
            long r2 = r2.longValue()     // Catch: java.lang.NumberFormatException -> L3e
            return r2
        L3e:
            java.lang.Object r2 = r4.a(r1)
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            return r2
    }

    public final Re.A1 o(java.lang.String r3, boolean r4) {
            r2 = this;
            p283ne.C5538m.e(r3)
            android.os.Bundle r0 = r2.l()
            if (r0 != 0) goto L16
            Re.m0 r0 = r2.j()
            java.lang.String r1 = "Failed to load metadata: Metadata bundle is null"
            Re.o0 r0 = r0.f17991f
            r0.b(r1)
            r0 = 0
            goto L1a
        L16:
            java.lang.Object r0 = r0.get(r3)
        L1a:
            if (r0 != 0) goto L1f
            Re.A1 r2 = Re.A1.zza
            return r2
        L1f:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L2a
            Re.A1 r2 = Re.A1.zzd
            return r2
        L2a:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L35
            Re.A1 r2 = Re.A1.zzc
            return r2
        L35:
            if (r4 == 0) goto L42
            java.lang.String r4 = "eu_consent_policy"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L42
            Re.A1 r2 = Re.A1.zzb
            return r2
        L42:
            Re.m0 r2 = r2.j()
            java.lang.String r4 = "Invalid manifest metadata for"
            Re.o0 r2 = r2.f17994j
            r2.a(r3, r4)
            Re.A1 r2 = Re.A1.zza
            return r2
    }

    public final java.lang.String p(java.lang.String r2, Re.S<java.lang.String> r3) {
            r1 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto Le
            r1 = 0
            java.lang.Object r1 = r3.a(r1)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        Le:
            Re.l r1 = r1.f17898d
            java.lang.String r0 = r3.f17617a
            java.lang.String r1 = r1.c(r2, r0)
            java.lang.Object r1 = r3.a(r1)
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }

    public final java.lang.Boolean q(java.lang.String r3) {
            r2 = this;
            p283ne.C5538m.e(r3)
            android.os.Bundle r0 = r2.l()
            r1 = 0
            if (r0 != 0) goto L16
            Re.m0 r2 = r2.j()
            java.lang.String r3 = "Failed to load metadata: Metadata bundle is null"
            Re.o0 r2 = r2.f17991f
            r2.b(r3)
            return r1
        L16:
            boolean r2 = r0.containsKey(r3)
            if (r2 != 0) goto L1d
            return r1
        L1d:
            boolean r2 = r0.getBoolean(r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    public final boolean r(java.lang.String r3, Re.S<java.lang.Boolean> r4) {
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Object r2 = r4.a(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
        L12:
            Re.l r2 = r2.f17898d
            java.lang.String r0 = r4.f17617a
            java.lang.String r2 = r2.c(r3, r0)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L2b
            java.lang.Object r2 = r4.a(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
        L2b:
            java.lang.String r3 = "1"
            boolean r2 = r3.equals(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Object r2 = r4.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
    }

    public final boolean s(java.lang.String r2) {
            r1 = this;
            Re.l r1 = r1.f17898d
            java.lang.String r0 = "measurement.event_sampling_enabled"
            java.lang.String r1 = r1.c(r2, r0)
            java.lang.String r2 = "1"
            boolean r1 = r2.equals(r1)
            return r1
    }

    public final boolean t() {
            r1 = this;
            java.lang.String r0 = "google_analytics_automatic_screen_reporting_enabled"
            java.lang.Boolean r1 = r1.q(r0)
            if (r1 == 0) goto L11
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }

    public final boolean u() {
            r1 = this;
            java.lang.Boolean r0 = r1.f17896b
            if (r0 != 0) goto L12
            java.lang.String r0 = "app_measurement_lite"
            java.lang.Boolean r0 = r1.q(r0)
            r1.f17896b = r0
            if (r0 != 0) goto L12
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.f17896b = r0
        L12:
            java.lang.Boolean r0 = r1.f17896b
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L23
            Re.R0 r1 = r1.f18141a
            boolean r1 = r1.f17591e
            if (r1 != 0) goto L21
            goto L23
        L21:
            r1 = 0
            return r1
        L23:
            r1 = 1
            return r1
    }
}
