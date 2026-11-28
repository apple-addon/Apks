package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.regex.Pattern f77773g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f77774h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p443vg.M f77775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f77776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f77777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Qg.g f77778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p443vg.E f77779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p443vg.C6348c f77780f;

    static {
            java.lang.String r0 = "[^\\p{Alnum}]"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            p443vg.K.f77773g = r0
            java.lang.String r0 = "/"
            java.lang.String r0 = java.util.regex.Pattern.quote(r0)
            p443vg.K.f77774h = r0
            return
    }

    public K(android.content.Context r1, java.lang.String r2, Qg.g r3, p443vg.E r4) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L1f
            if (r2 == 0) goto L17
            r0.f77776b = r1
            r0.f77777c = r2
            r0.f77778d = r3
            r0.f77779e = r4
            vg.M r1 = new vg.M
            r1.<init>()
            r0.f77775a = r1
            return
        L17:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "appIdentifier must not be null"
            r0.<init>(r1)
            throw r0
        L1f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "appContext must not be null"
            r0.<init>(r1)
            throw r0
    }

    public final synchronized java.lang.String a(android.content.SharedPreferences r4, java.lang.String r5) {
            r3 = this;
            monitor-enter(r3)
            java.util.UUID r0 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L36
            java.util.regex.Pattern r1 = p443vg.K.f77773g     // Catch: java.lang.Throwable -> L36
            java.util.regex.Matcher r0 = r1.matcher(r0)     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = ""
            java.lang.String r0 = r0.replaceAll(r1)     // Catch: java.lang.Throwable -> L36
            java.util.Locale r1 = java.util.Locale.US     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = r0.toLowerCase(r1)     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = "FirebaseCrashlytics"
            r2 = 2
            android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L36
            android.content.SharedPreferences$Editor r4 = r4.edit()     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = "crashlytics.installation.id"
            android.content.SharedPreferences$Editor r4 = r4.putString(r1, r0)     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = "firebase.installation.id"
            android.content.SharedPreferences$Editor r4 = r4.putString(r1, r5)     // Catch: java.lang.Throwable -> L36
            r4.apply()     // Catch: java.lang.Throwable -> L36
            monitor-exit(r3)
            return r0
        L36:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            throw r4
    }

    public final p443vg.J b(boolean r8) {
            r7 = this;
            wg.i$a r2 = p462wg.i.f82337d
            r2.getClass()
            wg.g r0 = new wg.g
            java.lang.String r5 = "isNotMainThread()Z"
            r6 = 0
            r1 = 0
            java.lang.Class<wg.i$a> r3 = wg.i.a.class
            java.lang.String r4 = "isNotMainThread"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            wg.h r1 = p462wg.h.f82336a
            wg.i.a.a(r0, r1)
            r0 = 10000(0x2710, double:4.9407E-320)
            Qg.g r7 = r7.f77778d
            r2 = 0
            if (r8 == 0) goto L2f
            Ve.F r8 = r7.getToken()     // Catch: java.lang.Exception -> L2f
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L2f
            java.lang.Object r8 = Ve.n.b(r8, r0, r3)     // Catch: java.lang.Exception -> L2f
            Qg.k r8 = (Qg.k) r8     // Catch: java.lang.Exception -> L2f
            java.lang.String r8 = r8.a()     // Catch: java.lang.Exception -> L2f
            goto L30
        L2f:
            r8 = r2
        L30:
            Ve.F r7 = r7.getId()     // Catch: java.lang.Exception -> L3d
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L3d
            java.lang.Object r7 = Ve.n.b(r7, r0, r3)     // Catch: java.lang.Exception -> L3d
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L3d
            r2 = r7
        L3d:
            vg.J r7 = new vg.J
            r7.<init>(r2, r8)
            return r7
    }

    public final synchronized p443vg.L c() {
            r7 = this;
            monitor-enter(r7)
            vg.c r0 = r7.f77780f     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L19
            java.lang.String r0 = r0.f77806b     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L12
            vg.E r0 = r7.f77779e     // Catch: java.lang.Throwable -> L16
            boolean r0 = r0.b()     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L12
            goto L19
        L12:
            vg.c r0 = r7.f77780f     // Catch: java.lang.Throwable -> L16
            monitor-exit(r7)
            return r0
        L16:
            r0 = move-exception
            goto Ldb
        L19:
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 2
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L16
            android.content.Context r0 = r7.f77776b     // Catch: java.lang.Throwable -> L16
            java.lang.String r2 = "com.google.firebase.crashlytics"
            r3 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r2, r3)     // Catch: java.lang.Throwable -> L16
            java.lang.String r2 = "firebase.installation.id"
            r4 = 0
            java.lang.String r2 = r0.getString(r2, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.String r5 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r5, r1)     // Catch: java.lang.Throwable -> L16
            vg.E r5 = r7.f77779e     // Catch: java.lang.Throwable -> L16
            boolean r5 = r5.b()     // Catch: java.lang.Throwable -> L16
            if (r5 == 0) goto L94
            vg.J r3 = r7.b(r3)     // Catch: java.lang.Throwable -> L16
            java.lang.String r5 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r5, r1)     // Catch: java.lang.Throwable -> L16
            java.lang.String r5 = r3.f77771a     // Catch: java.lang.Throwable -> L16
            if (r5 != 0) goto L68
            vg.J r3 = new vg.J     // Catch: java.lang.Throwable -> L16
            if (r2 != 0) goto L64
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L16
            java.lang.String r6 = "SYN_"
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L16
            java.util.UUID r6 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L16
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L16
            r5.append(r6)     // Catch: java.lang.Throwable -> L16
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L16
            goto L65
        L64:
            r5 = r2
        L65:
            r3.<init>(r5, r4)     // Catch: java.lang.Throwable -> L16
        L68:
            java.lang.String r5 = r3.f77771a     // Catch: java.lang.Throwable -> L16
            boolean r2 = java.util.Objects.equals(r5, r2)     // Catch: java.lang.Throwable -> L16
            if (r2 == 0) goto L82
            java.lang.String r2 = "crashlytics.installation.id"
            java.lang.String r0 = r0.getString(r2, r4)     // Catch: java.lang.Throwable -> L16
            vg.c r2 = new vg.c     // Catch: java.lang.Throwable -> L16
            java.lang.String r4 = r3.f77771a     // Catch: java.lang.Throwable -> L16
            java.lang.String r3 = r3.f77772b     // Catch: java.lang.Throwable -> L16
            r2.<init>(r0, r4, r3)     // Catch: java.lang.Throwable -> L16
            r7.f77780f = r2     // Catch: java.lang.Throwable -> L16
            goto Lcd
        L82:
            java.lang.String r2 = r3.f77771a     // Catch: java.lang.Throwable -> L16
            java.lang.String r0 = r7.a(r0, r2)     // Catch: java.lang.Throwable -> L16
            vg.c r2 = new vg.c     // Catch: java.lang.Throwable -> L16
            java.lang.String r4 = r3.f77771a     // Catch: java.lang.Throwable -> L16
            java.lang.String r3 = r3.f77772b     // Catch: java.lang.Throwable -> L16
            r2.<init>(r0, r4, r3)     // Catch: java.lang.Throwable -> L16
            r7.f77780f = r2     // Catch: java.lang.Throwable -> L16
            goto Lcd
        L94:
            if (r2 == 0) goto Lac
            java.lang.String r3 = "SYN_"
            boolean r2 = r2.startsWith(r3)     // Catch: java.lang.Throwable -> L16
            if (r2 == 0) goto Lac
            java.lang.String r2 = "crashlytics.installation.id"
            java.lang.String r0 = r0.getString(r2, r4)     // Catch: java.lang.Throwable -> L16
            vg.c r2 = new vg.c     // Catch: java.lang.Throwable -> L16
            r2.<init>(r0, r4, r4)     // Catch: java.lang.Throwable -> L16
            r7.f77780f = r2     // Catch: java.lang.Throwable -> L16
            goto Lcd
        Lac:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L16
            java.lang.String r3 = "SYN_"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L16
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L16
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L16
            r2.append(r3)     // Catch: java.lang.Throwable -> L16
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L16
            java.lang.String r0 = r7.a(r0, r2)     // Catch: java.lang.Throwable -> L16
            vg.c r2 = new vg.c     // Catch: java.lang.Throwable -> L16
            r2.<init>(r0, r4, r4)     // Catch: java.lang.Throwable -> L16
            r7.f77780f = r2     // Catch: java.lang.Throwable -> L16
        Lcd:
            vg.c r0 = r7.f77780f     // Catch: java.lang.Throwable -> L16
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L16
            java.lang.String r0 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L16
            vg.c r0 = r7.f77780f     // Catch: java.lang.Throwable -> L16
            monitor-exit(r7)
            return r0
        Ldb:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L16
            throw r0
    }

    public final java.lang.String d() {
            r2 = this;
            vg.M r0 = r2.f77775a
            android.content.Context r2 = r2.f77776b
            monitor-enter(r0)
            java.lang.String r1 = r0.f77781a     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L1e
            android.content.pm.PackageManager r1 = r2.getPackageManager()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = r1.getInstallerPackageName(r2)     // Catch: java.lang.Throwable -> L1c
            if (r2 != 0) goto L19
            java.lang.String r2 = ""
        L19:
            r0.f77781a = r2     // Catch: java.lang.Throwable -> L1c
            goto L1e
        L1c:
            r2 = move-exception
            goto L2e
        L1e:
            java.lang.String r2 = ""
            java.lang.String r1 = r0.f77781a     // Catch: java.lang.Throwable -> L1c
            boolean r2 = r2.equals(r1)     // Catch: java.lang.Throwable -> L1c
            if (r2 == 0) goto L2a
            r2 = 0
            goto L2c
        L2a:
            java.lang.String r2 = r0.f77781a     // Catch: java.lang.Throwable -> L1c
        L2c:
            monitor-exit(r0)
            return r2
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r2
    }
}
