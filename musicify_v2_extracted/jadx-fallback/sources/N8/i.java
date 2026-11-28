package N8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements java.util.concurrent.Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13268b;

    public /* synthetic */ i(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f13267a = r2
            r0.f13268b = r1
            r0.<init>()
            return
    }

    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() {
            r6 = this;
            int r0 = r6.f13267a
            switch(r0) {
                case 0: goto L53;
                default: goto L5;
            }
        L5:
            java.lang.Object r6 = r6.f13268b
            vg.z r6 = (p443vg.z) r6
            vg.u r6 = r6.f77872h
            r6.getClass()
            p462wg.i.a()
            vg.A r0 = r6.f77840c
            java.lang.String r1 = r0.f77743a
            Bg.g r2 = r0.f77744b
            r2.getClass()
            java.io.File r3 = new java.io.File
            java.io.File r4 = r2.f1436c
            r3.<init>(r4, r1)
            boolean r1 = r3.exists()
            r3 = 1
            if (r1 != 0) goto L39
            java.lang.String r0 = r6.e()
            if (r0 == 0) goto L37
            sg.c r6 = r6.f77847j
            boolean r6 = r6.d(r0)
            if (r6 == 0) goto L37
            goto L4e
        L37:
            r3 = 0
            goto L4e
        L39:
            java.lang.String r6 = "FirebaseCrashlytics"
            r1 = 2
            android.util.Log.isLoggable(r6, r1)
            java.lang.String r6 = r0.f77743a
            r2.getClass()
            java.io.File r0 = new java.io.File
            java.io.File r1 = r2.f1436c
            r0.<init>(r1, r6)
            r0.delete()
        L4e:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r3)
            return r6
        L53:
            java.lang.Object r6 = r6.f13268b
            N8.j r6 = (N8.j) r6
            r6.getClass()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.String r3 = "baseVersion"
            r0.put(r3, r2)
            java.lang.String r2 = "app"
            java.lang.String r3 = N8.j.f13272k
            r0.put(r2, r3)
            java.lang.String r2 = "appVersion"
            java.lang.String r3 = N8.j.l
            r0.put(r2, r3)
            java.lang.String r2 = "appBuildNumber"
            java.lang.String r3 = N8.j.f13273m
            r0.put(r2, r3)
            java.lang.String r2 = "osVersion"
            java.lang.String r3 = android.os.Build.VERSION.RELEASE
            r0.put(r2, r3)
            int r2 = android.os.Build.VERSION.SDK_INT
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "osBuildNumber"
            r0.put(r3, r2)
            java.lang.String r2 = "xpSendMethod"
            java.lang.String r3 = "android_metrics"
            r0.put(r2, r3)
            N8.m r6 = r6.f13279c
            int r6 = r6.f13296b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r2 = "xpPostFrequency"
            r0.put(r2, r6)
            lb.a r6 = Oc.c.h()
            Ck.b0 r6 = r6.a()
            java.lang.Object r6 = r6.f2301a
            android.content.Context r6 = (android.content.Context) r6
            android.content.res.Resources r6 = r6.getResources()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            int r2 = r6.widthPixels
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "screenWidth"
            r0.put(r3, r2)
            int r2 = r6.heightPixels
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "screenHeight"
            r0.put(r3, r2)
            int r2 = r6.widthPixels
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "windowInnerWidth"
            r0.put(r3, r2)
            int r2 = r6.heightPixels
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "windowInnerHeight"
            r0.put(r3, r2)
            int r2 = r6.widthPixels
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "windowOuterWidth"
            r0.put(r3, r2)
            int r6 = r6.heightPixels
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r2 = "windowOuterHeight"
            r0.put(r2, r6)
            lb.b r6 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r6 = r6.a()
            long r2 = r6.dsid()
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L121
            lb.b r6 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r6 = r6.a()
            long r2 = r6.dsid()
            java.lang.Long r6 = java.lang.Long.valueOf(r2)
            java.lang.String r2 = "dsId"
            r0.put(r2, r6)
        L121:
            java.util.Calendar r6 = java.util.Calendar.getInstance()
            r2 = 15
            int r2 = r6.get(r2)
            r3 = 16
            int r6 = r6.get(r3)
            int r6 = r6 + r2
            int r6 = -r6
            r2 = 60000(0xea60, float:8.4078E-41)
            int r6 = r6 / r2
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r2 = "timezoneOffset"
            r0.put(r2, r6)
            lb.b r6 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r6 = r6.a()
            boolean r6 = r6.isLoggedIn()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.String r2 = "isSignedIn"
            r0.put(r2, r6)
            lb.a r6 = Oc.c.h()
            Ck.b0 r6 = r6.a()
            java.lang.Object r6 = r6.f2301a
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r2 = "connectivity"
            java.lang.Object r6 = r6.getSystemService(r2)
            android.net.ConnectivityManager r6 = (android.net.ConnectivityManager) r6
            if (r6 == 0) goto L184
            android.net.NetworkInfo r6 = r6.getActiveNetworkInfo()
            if (r6 == 0) goto L184
            int r2 = r6.getType()
            if (r2 == 0) goto L17f
            if (r2 == r1) goto L17a
            goto L184
        L17a:
            java.lang.String r6 = r6.getTypeName()
            goto L186
        L17f:
            java.lang.String r6 = r6.getSubtypeName()
            goto L186
        L184:
            java.lang.String r6 = "unknown"
        L186:
            java.lang.String r2 = "connection"
            r0.put(r2, r6)
            F.a<java.lang.String, java.lang.String> r6 = N8.j.f13276p
            if (r6 == 0) goto L190
            goto L191
        L190:
            r1 = 0
        L191:
            if (r1 == 0) goto L196
            java.lang.String r6 = "subscribed"
            goto L198
        L196:
            java.lang.String r6 = "notSubscribed"
        L198:
            java.lang.String r1 = "userType"
            r0.put(r1, r6)
            java.lang.String r6 = "os"
            java.lang.String r1 = "android"
            r0.put(r6, r1)
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.String r2 = "explicitEnabled"
            r6.put(r2, r1)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.String r3 = "notificationsEnabled"
            r6.put(r3, r2)
            java.lang.String r2 = "displayCriteria"
            r0.put(r2, r6)
            java.lang.String r6 = "isInternalInstall"
            r0.put(r6, r1)
            java.lang.String r6 = "hardwareBrand"
            java.lang.String r1 = android.os.Build.MANUFACTURER
            r0.put(r6, r1)
            java.lang.String r6 = android.os.Build.MODEL
            if (r6 == 0) goto L1d7
            java.lang.String r1 = "hardwareFamily"
            r2 = 0
            r0.put(r1, r2)
            java.lang.String r1 = "hardwareModel"
            r0.put(r1, r6)
        L1d7:
            return r0
    }
}
