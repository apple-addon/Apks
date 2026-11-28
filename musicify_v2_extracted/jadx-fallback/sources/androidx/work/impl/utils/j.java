package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    static {
            java.lang.String r0 = "PackageManagerHelper"
            M5.r.b(r0)
            return
    }

    public static void a(android.content.Context r3, java.lang.Class<?> r4, boolean r5) {
            java.lang.String r0 = r4.getName()     // Catch: java.lang.Exception -> L40
            android.content.pm.PackageManager r1 = r3.getPackageManager()     // Catch: java.lang.Exception -> L40
            android.content.ComponentName r2 = new android.content.ComponentName     // Catch: java.lang.Exception -> L40
            r2.<init>(r3, r0)     // Catch: java.lang.Exception -> L40
            int r0 = r1.getComponentEnabledSetting(r2)     // Catch: java.lang.Exception -> L40
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L16
            goto L19
        L16:
            if (r0 != r2) goto L19
            r1 = r2
        L19:
            if (r5 != r1) goto L23
            M5.r r3 = M5.r.a()     // Catch: java.lang.Exception -> L40
            r3.getClass()     // Catch: java.lang.Exception -> L40
            return
        L23:
            android.content.pm.PackageManager r0 = r3.getPackageManager()     // Catch: java.lang.Exception -> L40
            android.content.ComponentName r1 = new android.content.ComponentName     // Catch: java.lang.Exception -> L40
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Exception -> L40
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L40
            if (r5 == 0) goto L34
            r3 = r2
            goto L35
        L34:
            r3 = 2
        L35:
            r0.setComponentEnabledSetting(r1, r3, r2)     // Catch: java.lang.Exception -> L40
            M5.r r3 = M5.r.a()     // Catch: java.lang.Exception -> L40
            r3.getClass()     // Catch: java.lang.Exception -> L40
            return
        L40:
            M5.r r3 = M5.r.a()
            r3.getClass()
            return
    }
}
