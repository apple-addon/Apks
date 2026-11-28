package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CarAppPermissionActivity extends p089e.i {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ int f29863W = 0;

    public CarAppPermissionActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            android.content.pm.PackageManager r6 = r5.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L58
            java.lang.String r0 = r5.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L58
            r1 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r6 = r6.getApplicationInfo(r0, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L58
            android.os.Bundle r6 = r6.metaData
            r0 = 0
            if (r6 == 0) goto L1d
            java.lang.String r1 = "androidx.car.app.theme"
            int r6 = r6.getInt(r1)
            goto L1e
        L1d:
            r6 = r0
        L1e:
            android.content.res.Resources r1 = r5.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            android.content.Context r1 = r5.createConfigurationContext(r1)
            if (r6 == 0) goto L2f
            r1.setTheme(r6)
        L2f:
            android.content.res.Resources r6 = r1.getResources()
            java.lang.String r2 = r5.getPackageName()
            java.lang.String r3 = "carPermissionActivityLayout"
            java.lang.String r4 = "attr"
            int r6 = r6.getIdentifier(r3, r4, r2)
            if (r6 != 0) goto L42
            goto L58
        L42:
            int[] r6 = new int[]{r6}
            android.content.res.Resources$Theme r1 = r1.getTheme()
            android.content.res.TypedArray r6 = r1.obtainStyledAttributes(r6)
            int r6 = r6.getResourceId(r0, r0)
            if (r6 != 0) goto L55
            goto L58
        L55:
            r5.setContentView(r6)
        L58:
            android.content.Intent r6 = r5.getIntent()
            if (r6 == 0) goto L9a
            java.lang.String r0 = "androidx.car.app.action.REQUEST_PERMISSIONS"
            java.lang.String r1 = r6.getAction()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L9a
            android.os.Bundle r6 = r6.getExtras()
            java.lang.String r0 = "androidx.car.app.action.EXTRA_ON_REQUEST_PERMISSIONS_RESULT_LISTENER_KEY"
            android.os.IBinder r0 = r6.getBinder(r0)
            androidx.car.app.IOnRequestPermissionsListener r0 = androidx.car.app.IOnRequestPermissionsListener.Stub.asInterface(r0)
            java.lang.String r1 = "androidx.car.app.action.EXTRA_PERMISSIONS_KEY"
            java.lang.String[] r6 = r6.getStringArray(r1)
            if (r0 == 0) goto L96
            if (r6 != 0) goto L83
            goto L96
        L83:
            i.d r1 = new i.d
            r1.<init>()
            androidx.car.app.m r2 = new androidx.car.app.m
            r2.<init>(r5, r0)
            h.c r5 = r5.L(r1, r2)
            r0 = 0
            r5.a(r6, r0)
            goto La3
        L96:
            r5.finish()
            goto La3
        L9a:
            if (r6 != 0) goto L9d
            goto La0
        L9d:
            r6.getAction()
        La0:
            r5.finish()
        La3:
            return
    }
}
