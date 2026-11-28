package com.google.firebase.provider;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FirebaseInitProvider extends android.content.ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p229kg.a f55604a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicBoolean f55605b = null;

    static {
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r5 = android.os.SystemClock.uptimeMillis()
            kg.a r0 = new kg.a
            r0.<init>(r1, r3, r5)
            com.google.firebase.provider.FirebaseInitProvider.f55604a = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            com.google.firebase.provider.FirebaseInitProvider.f55605b = r0
            return
    }

    public FirebaseInitProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(android.content.Context r3, android.content.pm.ProviderInfo r4) {
            r2 = this;
            java.lang.String r0 = "FirebaseInitProvider ProviderInfo cannot be null."
            p283ne.C5538m.i(r4, r0)
            java.lang.String r0 = "com.google.firebase.firebaseinitprovider"
            java.lang.String r1 = r4.authority
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L13
            super.attachInfo(r3, r4)
            return
        L13:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle."
            r2.<init>(r3)
            throw r2
    }

    @Override // android.content.ContentProvider
    public final int delete(android.net.Uri r1, java.lang.String r2, java.lang.String[] r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.ContentProvider
    public final java.lang.String getType(android.net.Uri r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.ContentProvider
    public final android.net.Uri insert(android.net.Uri r1, android.content.ContentValues r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
            r5 = this;
            r0 = 0
            java.util.concurrent.atomic.AtomicBoolean r1 = com.google.firebase.provider.FirebaseInitProvider.f55605b     // Catch: java.lang.Throwable -> L31
            r2 = 1
            r1.set(r2)     // Catch: java.lang.Throwable -> L31
            android.content.Context r5 = r5.getContext()     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = p229kg.f.f62892k     // Catch: java.lang.Throwable -> L31
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L31
            F.a r3 = p229kg.f.l     // Catch: java.lang.Throwable -> L1d
            java.lang.String r4 = "[DEFAULT]"
            boolean r3 = r3.containsKey(r4)     // Catch: java.lang.Throwable -> L1d
            if (r3 == 0) goto L1f
            p229kg.f.c()     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            goto L2b
        L1d:
            r5 = move-exception
            goto L2f
        L1f:
            kg.g r3 = p229kg.g.a(r5)     // Catch: java.lang.Throwable -> L1d
            if (r3 != 0) goto L27
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            goto L2b
        L27:
            p229kg.f.f(r5, r3)     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
        L2b:
            r1.set(r0)
            return r0
        L2f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r5     // Catch: java.lang.Throwable -> L31
        L31:
            r5 = move-exception
            java.util.concurrent.atomic.AtomicBoolean r1 = com.google.firebase.provider.FirebaseInitProvider.f55605b
            r1.set(r0)
            throw r5
    }

    @Override // android.content.ContentProvider
    public final android.database.Cursor query(android.net.Uri r1, java.lang.String[] r2, java.lang.String r3, java.lang.String[] r4, java.lang.String r5) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.ContentProvider
    public final int update(android.net.Uri r1, android.content.ContentValues r2, java.lang.String r3, java.lang.String[] r4) {
            r0 = this;
            r0 = 0
            return r0
    }
}
