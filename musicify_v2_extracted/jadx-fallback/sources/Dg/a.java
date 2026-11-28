package Dg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p295o5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f2865a;

    public a(Bg.g r3) {
            r2 = this;
            r2.<init>()
            java.io.File r0 = new java.io.File
            java.io.File r3 = r3.f1436c
            java.lang.String r1 = "com.crashlytics.settings.json"
            r0.<init>(r3, r1)
            r2.f2865a = r0
            return
    }

    public a(android.content.Context r3) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            android.content.pm.PackageManager r0 = r3.getPackageManager()
            java.lang.String r3 = r3.getPackageName()
            r1 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo(r3, r1)
            android.os.Bundle r3 = r3.metaData
            if (r3 != 0) goto L1c
            android.os.Bundle r3 = android.os.Bundle.EMPTY
        L1c:
            r2.f2865a = r3
            return
    }

    public a(p316p5.c r2) {
            r1 = this;
            java.lang.String r0 = "openHelper"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f2865a = r2
            return
    }

    @Override // p295o5.b
    public p295o5.a a(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.l.g(r2, r0)
            g5.a r2 = new g5.a
            java.lang.Object r1 = r1.f2865a
            p5.c r1 = (p316p5.c) r1
            p5.b r1 = r1.getWritableDatabase()
            r2.<init>(r1)
            return r2
    }

    public java.lang.Boolean b() {
            r2 = this;
            java.lang.Object r2 = r2.f2865a
            android.os.Bundle r2 = (android.os.Bundle) r2
            java.lang.String r0 = "firebase_sessions_enabled"
            boolean r1 = r2.containsKey(r0)
            if (r1 == 0) goto L15
            boolean r2 = r2.getBoolean(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L15:
            r2 = 0
            return r2
    }

    public org.json.JSONObject c() {
            r3 = this;
            r0 = 3
            java.lang.String r1 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r1, r0)
            r0 = 0
            java.lang.Object r3 = r3.f2865a     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            java.io.File r3 = (java.io.File) r3     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            boolean r2 = r3.exists()     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            if (r2 == 0) goto L28
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            java.lang.String r3 = p443vg.C6353h.j(r1)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L35
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L35
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L35
            r0 = r1
            goto L2d
        L21:
            r3 = move-exception
            r0 = r1
            goto L31
        L24:
            r3 = move-exception
            goto L31
        L26:
            r1 = r0
            goto L35
        L28:
            r3 = 2
            android.util.Log.isLoggable(r1, r3)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            r2 = r0
        L2d:
            p443vg.C6353h.b(r0)
            return r2
        L31:
            p443vg.C6353h.b(r0)
            throw r3
        L35:
            p443vg.C6353h.b(r1)
            return r0
    }
}
