package Vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mg.c f24239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24240b;

    public a(android.content.Context r3, java.lang.String r4, Mg.c r5) {
            r2 = this;
            r2.<init>()
            android.content.Context r3 = r3.createDeviceProtectedStorageContext()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "com.google.firebase.common.prefs:"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r0 = 0
            android.content.SharedPreferences r4 = r3.getSharedPreferences(r4, r0)
            r2.f24239a = r5
            java.lang.String r5 = "firebase_data_collection_default_enabled"
            boolean r0 = r4.contains(r5)
            r1 = 1
            if (r0 == 0) goto L2a
            boolean r1 = r4.getBoolean(r5, r1)
            goto L4c
        L2a:
            android.content.pm.PackageManager r4 = r3.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            if (r4 == 0) goto L4c
            java.lang.String r3 = r3.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            r0 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r3 = r4.getApplicationInfo(r3, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            if (r3 == 0) goto L4c
            android.os.Bundle r4 = r3.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            if (r4 == 0) goto L4c
            boolean r4 = r4.containsKey(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            if (r4 == 0) goto L4c
            android.os.Bundle r3 = r3.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            boolean r1 = r3.getBoolean(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
        L4c:
            r2.f24240b = r1
            return
    }
}
