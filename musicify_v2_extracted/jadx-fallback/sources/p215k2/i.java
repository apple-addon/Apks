package p215k2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static android.content.Intent a(android.content.Context r2, android.content.ComponentName r3) throws android.content.pm.PackageManager.NameNotFoundException {
            java.lang.String r0 = c(r2, r3)
            if (r0 != 0) goto L8
            r2 = 0
            return r2
        L8:
            android.content.ComponentName r1 = new android.content.ComponentName
            java.lang.String r3 = r3.getPackageName()
            r1.<init>(r3, r0)
            java.lang.String r2 = c(r2, r1)
            if (r2 != 0) goto L1c
            android.content.Intent r2 = android.content.Intent.makeMainActivity(r1)
            return r2
        L1c:
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            android.content.Intent r2 = r2.setComponent(r1)
            return r2
    }

    public static android.content.Intent b(p212k.d r2) {
            android.content.Intent r0 = r2.getParentActivityIntent()
            if (r0 == 0) goto L7
            return r0
        L7:
            android.content.ComponentName r0 = r2.getComponentName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e
            java.lang.String r0 = c(r2, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e
            if (r0 != 0) goto L12
            goto L2c
        L12:
            android.content.ComponentName r1 = new android.content.ComponentName
            r1.<init>(r2, r0)
            java.lang.String r2 = c(r2, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            if (r2 != 0) goto L22
            android.content.Intent r2 = android.content.Intent.makeMainActivity(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            return r2
        L22:
            android.content.Intent r2 = new android.content.Intent     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            r2.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            android.content.Intent r2 = r2.setComponent(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            return r2
        L2c:
            r2 = 0
            return r2
        L2e:
            r2 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r2)
            throw r0
    }

    public static java.lang.String c(android.content.Context r2, android.content.ComponentName r3) throws android.content.pm.PackageManager.NameNotFoundException {
            android.content.pm.PackageManager r0 = r2.getPackageManager()
            r1 = 269222528(0x100c0280, float:2.7612058E-29)
            android.content.pm.ActivityInfo r3 = r0.getActivityInfo(r3, r1)
            java.lang.String r0 = r3.parentActivityName
            if (r0 == 0) goto L10
            return r0
        L10:
            android.os.Bundle r3 = r3.metaData
            r0 = 0
            if (r3 != 0) goto L16
            return r0
        L16:
            java.lang.String r1 = "android.support.PARENT_ACTIVITY"
            java.lang.String r3 = r3.getString(r1)
            if (r3 != 0) goto L1f
            return r0
        L1f:
            r0 = 0
            char r0 = r3.charAt(r0)
            r1 = 46
            if (r0 != r1) goto L3c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r2.getPackageName()
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            return r2
        L3c:
            return r3
    }
}
