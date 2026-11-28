package androidx.startup;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class InitializationProvider extends android.content.ContentProvider {
    public InitializationProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.ContentProvider
    public final int delete(android.net.Uri r1, java.lang.String r2, java.lang.String[] r3) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Not allowed."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.content.ContentProvider
    public final java.lang.String getType(android.net.Uri r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Not allowed."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.content.ContentProvider
    public final android.net.Uri insert(android.net.Uri r1, android.content.ContentValues r2) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Not allowed."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
            r4 = this;
            android.content.Context r4 = r4.getContext()
            if (r4 == 0) goto L47
            android.content.Context r0 = r4.getApplicationContext()
            if (r0 == 0) goto L45
            s5.a r4 = p376s5.a.c(r4)
            android.content.Context r0 = r4.f75231c
            java.lang.String r1 = "Startup"
            p415u5.a.b(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39 java.lang.Throwable -> L40
            android.content.ComponentName r1 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39 java.lang.Throwable -> L40
            java.lang.String r2 = r0.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39 java.lang.Throwable -> L40
            java.lang.Class<androidx.startup.InitializationProvider> r3 = androidx.startup.InitializationProvider.class
            java.lang.String r3 = r3.getName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39 java.lang.Throwable -> L40
            r1.<init>(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39 java.lang.Throwable -> L40
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39 java.lang.Throwable -> L40
            r2 = 128(0x80, float:1.8E-43)
            android.content.pm.ProviderInfo r0 = r0.getProviderInfo(r1, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39 java.lang.Throwable -> L40
            android.os.Bundle r0 = r0.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39 java.lang.Throwable -> L40
            r4.a(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39 java.lang.Throwable -> L40
            android.os.Trace.endSection()
            goto L45
        L39:
            r4 = move-exception
            s5.c r0 = new s5.c     // Catch: java.lang.Throwable -> L40
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L40
            throw r0     // Catch: java.lang.Throwable -> L40
        L40:
            r4 = move-exception
            android.os.Trace.endSection()
            throw r4
        L45:
            r4 = 1
            return r4
        L47:
            s5.c r4 = new s5.c
            java.lang.String r0 = "Context cannot be null"
            r4.<init>(r0)
            throw r4
    }

    @Override // android.content.ContentProvider
    public final android.database.Cursor query(android.net.Uri r1, java.lang.String[] r2, java.lang.String r3, java.lang.String[] r4, java.lang.String r5) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Not allowed."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.content.ContentProvider
    public final int update(android.net.Uri r1, android.content.ContentValues r2, java.lang.String r3, java.lang.String[] r4) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Not allowed."
            r0.<init>(r1)
            throw r0
    }
}
