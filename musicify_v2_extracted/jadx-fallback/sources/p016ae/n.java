package p016ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static p016ae.n f29069b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f29070a;

    public n(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            ae.b r2 = p016ae.b.a(r2)
            r1.f29070a = r2
            r2.b()
            java.lang.String r1 = "defaultGoogleSignInAccount"
            java.lang.String r1 = r2.e(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L19
            goto L28
        L19:
            java.lang.String r0 = "googleSignInOptions"
            java.lang.String r1 = p016ae.b.f(r0, r1)
            java.lang.String r1 = r2.e(r1)
            if (r1 == 0) goto L28
            com.google.android.gms.auth.api.signin.GoogleSignInOptions.a0(r1)     // Catch: org.json.JSONException -> L28
        L28:
            return
    }

    public n(org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface r1) {
            r0 = this;
            r0.<init>()
            r0.f29070a = r1
            return
    }

    public static synchronized p016ae.n a(android.content.Context r3) {
            java.lang.Class<ae.n> r0 = p016ae.n.class
            monitor-enter(r0)
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L1d
            java.lang.Class<ae.n> r1 = p016ae.n.class
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L1d
            ae.n r2 = p016ae.n.f29069b     // Catch: java.lang.Throwable -> L1a
            if (r2 == 0) goto L10
        Le:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1d
            goto L18
        L10:
            ae.n r2 = new ae.n     // Catch: java.lang.Throwable -> L1a
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L1a
            p016ae.n.f29069b = r2     // Catch: java.lang.Throwable -> L1a
            goto Le
        L18:
            monitor-exit(r0)
            return r2
        L1a:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1a
            throw r3     // Catch: java.lang.Throwable -> L1d
        L1d:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r3
    }

    public synchronized void b() {
            r2 = this;
            monitor-enter(r2)
            java.lang.Object r0 = r2.f29070a     // Catch: java.lang.Throwable -> L23
            ae.b r0 = (p016ae.b) r0     // Catch: java.lang.Throwable -> L23
            java.util.concurrent.locks.ReentrantLock r1 = r0.f29058a     // Catch: java.lang.Throwable -> L23
            r1.lock()     // Catch: java.lang.Throwable -> L23
            android.content.SharedPreferences r0 = r0.f29059b     // Catch: java.lang.Throwable -> L1c
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L1c
            android.content.SharedPreferences$Editor r0 = r0.clear()     // Catch: java.lang.Throwable -> L1c
            r0.apply()     // Catch: java.lang.Throwable -> L1c
            r1.unlock()     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)
            return
        L1c:
            r0 = move-exception
            r1.unlock()     // Catch: java.lang.Throwable -> L23
            throw r0     // Catch: java.lang.Throwable -> L23
        L21:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r0
        L23:
            r0 = move-exception
            goto L21
    }
}
