package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements Zg.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p229kg.f f28471a;

    public J(p229kg.f r1) {
            r0 = this;
            r0.<init>()
            r0.f28471a = r1
            return
    }

    @Override // Zg.I
    public final void a(android.os.Messenger r3, Zg.F.b r4) {
            r2 = this;
            java.lang.String r0 = "serviceConnection"
            kotlin.jvm.internal.l.g(r4, r0)
            kg.f r2 = r2.f28471a
            r2.a()
            android.content.Context r2 = r2.f62893a
            android.content.Context r2 = r2.getApplicationContext()
            java.lang.String r0 = "firebaseApp.applicationContext.applicationContext"
            kotlin.jvm.internal.l.f(r2, r0)
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.google.firebase.sessions.SessionLifecycleService> r1 = com.google.firebase.sessions.SessionLifecycleService.class
            r0.<init>(r2, r1)
            int r1 = android.os.Process.myPid()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.setAction(r1)
            java.lang.String r1 = "ClientCallbackMessenger"
            r0.putExtra(r1, r3)
            java.lang.String r3 = r2.getPackageName()
            r0.setPackage(r3)
            r3 = 65
            boolean r3 = r2.bindService(r0, r4, r3)     // Catch: java.lang.SecurityException -> L3a
            goto L3b
        L3a:
            r3 = 0
        L3b:
            if (r3 != 0) goto L42
            r2.unbindService(r4)     // Catch: java.lang.IllegalArgumentException -> L42
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.IllegalArgumentException -> L42
        L42:
            return
    }
}
