package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static boolean a(android.media.MediaRouter2 r0) {
                boolean r0 = r0.showSystemOutputSwitcher()
                return r0
        }
    }

    public static boolean a(android.content.Context r5) {
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            r1 = 268435456(0x10000000, float:2.524355E-29)
            android.content.Intent r0 = r0.addFlags(r1)
            java.lang.String r1 = "com.android.settings.panel.action.MEDIA_OUTPUT"
            android.content.Intent r0 = r0.setAction(r1)
            java.lang.String r1 = r5.getPackageName()
            java.lang.String r2 = "com.android.settings.panel.extra.PACKAGE_NAME"
            android.content.Intent r0 = r0.putExtra(r2, r1)
            android.content.pm.PackageManager r1 = r5.getPackageManager()
            r2 = 0
            java.util.List r1 = r1.queryIntentActivities(r0, r2)
            java.util.Iterator r1 = r1.iterator()
        L28:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L4d
            java.lang.Object r3 = r1.next()
            android.content.pm.ResolveInfo r3 = (android.content.pm.ResolveInfo) r3
            android.content.pm.ActivityInfo r3 = r3.activityInfo
            if (r3 == 0) goto L28
            android.content.pm.ApplicationInfo r3 = r3.applicationInfo
            if (r3 != 0) goto L3d
            goto L28
        L3d:
            int r4 = r3.flags
            r4 = r4 & 129(0x81, float:1.81E-43)
            if (r4 == 0) goto L28
            java.lang.String r1 = r3.packageName
            r0.setPackage(r1)
            r5.startActivity(r0)
            r5 = 1
            return r5
        L4d:
            return r2
    }
}
