package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.SharedPreferences f77757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p229kg.f f77758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f77759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ve.l<java.lang.Void> f77760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f77761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Boolean f77762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ve.l<java.lang.Void> f77763g;

    public E(p229kg.f r7) {
            r6 = this;
            r6.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r6.f77759c = r0
            Ve.l r1 = new Ve.l
            r1.<init>()
            r6.f77760d = r1
            r1 = 0
            r6.f77761e = r1
            Ve.l r2 = new Ve.l
            r2.<init>()
            r6.f77763g = r2
            r7.a()
            android.content.Context r2 = r7.f62893a
            r6.f77758b = r7
            java.lang.String r7 = "com.google.firebase.crashlytics"
            android.content.SharedPreferences r7 = r2.getSharedPreferences(r7, r1)
            r6.f77757a = r7
            java.lang.String r1 = "firebase_crashlytics_collection_enabled"
            boolean r3 = r7.contains(r1)
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L3d
            boolean r7 = r7.getBoolean(r1, r5)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L3e
        L3d:
            r7 = r4
        L3e:
            if (r7 != 0) goto L44
            java.lang.Boolean r7 = r6.a(r2)
        L44:
            r6.f77762f = r7
            monitor-enter(r0)
            boolean r7 = r6.b()     // Catch: java.lang.Throwable -> L55
            if (r7 == 0) goto L57
            Ve.l<java.lang.Void> r7 = r6.f77760d     // Catch: java.lang.Throwable -> L55
            r7.d(r4)     // Catch: java.lang.Throwable -> L55
            r6.f77761e = r5     // Catch: java.lang.Throwable -> L55
            goto L57
        L55:
            r6 = move-exception
            goto L59
        L57:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
            return
        L59:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
            throw r6
    }

    public final java.lang.Boolean a(android.content.Context r4) {
            r3 = this;
            java.lang.String r3 = "firebase_crashlytics_collection_enabled"
            r0 = 0
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            if (r1 == 0) goto L2a
            java.lang.String r4 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            r2 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r4 = r1.getApplicationInfo(r4, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            if (r4 == 0) goto L2a
            android.os.Bundle r1 = r4.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            if (r1 == 0) goto L2a
            boolean r1 = r1.containsKey(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            if (r1 == 0) goto L2a
            android.os.Bundle r4 = r4.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            boolean r3 = r4.getBoolean(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            goto L2b
        L2a:
            r3 = r0
        L2b:
            if (r3 != 0) goto L2e
            return r0
        L2e:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = r4.equals(r3)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
    }

    public final synchronized boolean b() {
            r3 = this;
            monitor-enter(r3)
            java.lang.Boolean r0 = r3.f77762f     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto Lc
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> La
            goto L14
        La:
            r0 = move-exception
            goto L1c
        Lc:
            kg.f r0 = r3.f77758b     // Catch: java.lang.Throwable -> La java.lang.IllegalStateException -> L13
            boolean r0 = r0.g()     // Catch: java.lang.Throwable -> La java.lang.IllegalStateException -> L13
            goto L14
        L13:
            r0 = 0
        L14:
            java.lang.String r1 = "FirebaseCrashlytics"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> La
            monitor-exit(r3)
            return r0
        L1c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
