package Dg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Ve.j<java.lang.Void, java.lang.Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p462wg.i f2878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Dg.h f2879b;

    public g(Dg.h r1, p462wg.i r2) {
            r0 = this;
            r0.<init>()
            r0.f2879b = r1
            r0.f2878a = r2
            return
    }

    @Override // Ve.j
    public final Ve.k<java.lang.Void> a(java.lang.Void r9) throws java.lang.Exception {
            r8 = this;
            java.lang.Void r9 = (java.lang.Void) r9
            wg.i r9 = r8.f2878a
            wg.b r9 = r9.f82340c
            java.util.concurrent.ExecutorService r9 = r9.f82331a
            Dg.f r0 = new Dg.f
            r0.<init>(r8)
            java.util.concurrent.Future r9 = r9.submit(r0)
            java.lang.Object r9 = r9.get()
            org.json.JSONObject r9 = (org.json.JSONObject) r9
            r0 = 0
            if (r9 == 0) goto La0
            Dg.h r8 = r8.f2879b
            Dg.i r1 = r8.f2882c
            r1.getClass()
            java.lang.String r2 = "settings_version"
            int r2 = r9.getInt(r2)
            r3 = 3
            if (r2 == r3) goto L30
            Dg.b r2 = new Dg.b
            r2.<init>()
            goto L35
        L30:
            Dg.l r2 = new Dg.l
            r2.<init>()
        L35:
            java.lang.Object r1 = r1.f2889a
            g1.c r1 = (p133g1.c) r1
            Dg.d r1 = r2.a(r1, r9)
            long r4 = r1.f2869c
            Dg.a r2 = r8.f2884e
            r2.getClass()
            r6 = 2
            java.lang.String r7 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r7, r6)
            java.lang.String r6 = "expires_at"
            r9.put(r6, r4)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            java.io.FileWriter r4 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            java.lang.Object r2 = r2.f2865a     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            java.io.File r2 = (java.io.File) r2     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            java.lang.String r2 = r9.toString()     // Catch: java.lang.Exception -> L62 java.lang.Throwable -> L66
            r4.write(r2)     // Catch: java.lang.Exception -> L62 java.lang.Throwable -> L66
            r4.flush()     // Catch: java.lang.Exception -> L62 java.lang.Throwable -> L66
        L62:
            p443vg.C6353h.b(r4)
            goto L71
        L66:
            r8 = move-exception
            r0 = r4
            goto L6d
        L69:
            r8 = move-exception
            goto L6d
        L6b:
            r4 = r0
            goto L62
        L6d:
            p443vg.C6353h.b(r0)
            throw r8
        L71:
            r9.toString()
            android.util.Log.isLoggable(r7, r3)
            Dg.k r9 = r8.f2881b
            java.lang.String r9 = r9.f2895f
            java.lang.String r2 = "com.google.firebase.crashlytics"
            r3 = 0
            android.content.Context r4 = r8.f2880a
            android.content.SharedPreferences r2 = r4.getSharedPreferences(r2, r3)
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r3 = "existing_instance_identifier"
            r2.putString(r3, r9)
            r2.apply()
            java.util.concurrent.atomic.AtomicReference<Dg.d> r9 = r8.f2887h
            r9.set(r1)
            java.util.concurrent.atomic.AtomicReference<Ve.l<Dg.d>> r8 = r8.f2888i
            java.lang.Object r8 = r8.get()
            Ve.l r8 = (Ve.l) r8
            r8.d(r1)
        La0:
            Ve.F r8 = Ve.n.e(r0)
            return r8
    }
}
