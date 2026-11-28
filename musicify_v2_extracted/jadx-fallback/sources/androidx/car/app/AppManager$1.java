package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class AppManager$1 extends androidx.car.app.IAppManager.Stub {
    final /* synthetic */ androidx.car.app.d this$0;
    final /* synthetic */ androidx.car.app.p val$carContext;

    public AppManager$1(androidx.car.app.d r1, androidx.car.app.p r2) {
            r0 = this;
            r0.this$0 = r1
            r0.val$carContext = r2
            r0.<init>()
            return
    }

    public static /* synthetic */ java.lang.Object A(androidx.car.app.p r0) {
            java.lang.Object r0 = lambda$stopLocationUpdates$2(r0)
            return r0
    }

    public static /* synthetic */ java.lang.Object j1(androidx.car.app.p r0) {
            java.lang.Object r0 = lambda$startLocationUpdates$1(r0)
            return r0
    }

    private static java.lang.Object lambda$onBackPressed$0(androidx.car.app.p r0) throws A.f {
            r0.getClass()
            r0 = 0
            throw r0
    }

    private static java.lang.Object lambda$startLocationUpdates$1(androidx.car.app.p r1) throws A.f {
            java.lang.Class<androidx.car.app.d> r0 = androidx.car.app.d.class
            x.a r1 = r1.a(r0)
            androidx.car.app.d r1 = (androidx.car.app.d) r1
            r1.getClass()
            r1 = 0
            throw r1
    }

    private static java.lang.Object lambda$stopLocationUpdates$2(androidx.car.app.p r1) throws A.f {
            java.lang.Class<androidx.car.app.d> r0 = androidx.car.app.d.class
            x.a r1 = r1.a(r0)
            androidx.car.app.d r1 = (androidx.car.app.d) r1
            r1.getClass()
            r1 = 0
            throw r1
    }

    public static /* synthetic */ java.lang.Object s(androidx.car.app.p r0) {
            java.lang.Object r0 = lambda$onBackPressed$0(r0)
            return r0
    }

    @Override // androidx.car.app.IAppManager
    public void getTemplate(androidx.car.app.IOnDoneCallback r4) {
            r3 = this;
            androidx.car.app.d r0 = r3.this$0
            r1 = 0
            r0.getClass()
            androidx.car.app.p r3 = r3.val$carContext
            java.lang.Class<androidx.car.app.u> r0 = androidx.car.app.u.class
            x.a r3 = r3.a(r0)
            androidx.car.app.u r3 = (androidx.car.app.u) r3
            java.util.Objects.requireNonNull(r3)
            J3.g r0 = new J3.g
            r2 = 3
            r0.<init>(r3, r2)
            java.lang.String r3 = "getTemplate"
            androidx.car.app.utils.RemoteUtils.c(r1, r4, r3, r0)
            return
    }

    @Override // androidx.car.app.IAppManager
    public void onBackPressed(androidx.car.app.IOnDoneCallback r3) {
            r2 = this;
            androidx.car.app.d r2 = r2.this$0
            r0 = 0
            r2.getClass()
            androidx.car.app.a r2 = new androidx.car.app.a
            r2.<init>()
            java.lang.String r1 = "onBackPressed"
            androidx.car.app.utils.RemoteUtils.c(r0, r3, r1, r2)
            return
    }

    @Override // androidx.car.app.IAppManager
    public void startLocationUpdates(androidx.car.app.IOnDoneCallback r8) {
            r7 = this;
            androidx.car.app.p r0 = r7.val$carContext
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            androidx.car.app.p r1 = r7.val$carContext
            java.lang.String r1 = r1.getPackageName()
            java.lang.String r2 = "android.permission.ACCESS_FINE_LOCATION"
            int r1 = r0.checkPermission(r2, r1)
            r2 = 0
            r3 = 1
            r4 = -1
            if (r1 != r4) goto L19
            r1 = r3
            goto L1a
        L19:
            r1 = r2
        L1a:
            androidx.car.app.p r5 = r7.val$carContext
            java.lang.String r5 = r5.getPackageName()
            java.lang.String r6 = "android.permission.ACCESS_COARSE_LOCATION"
            int r0 = r0.checkPermission(r6, r5)
            if (r0 != r4) goto L29
            r2 = r3
        L29:
            java.lang.String r0 = "startLocationUpdates"
            if (r1 == 0) goto L39
            if (r2 == 0) goto L39
            java.lang.SecurityException r1 = new java.lang.SecurityException
            java.lang.String r2 = "Location permission(s) not granted."
            r1.<init>(r2)
            androidx.car.app.utils.RemoteUtils.e(r8, r1, r0)
        L39:
            androidx.car.app.d r7 = r7.this$0
            r1 = 0
            r7.getClass()
            androidx.car.app.c r7 = new androidx.car.app.c
            r7.<init>()
            androidx.car.app.utils.RemoteUtils.c(r1, r8, r0, r7)
            return
    }

    @Override // androidx.car.app.IAppManager
    public void stopLocationUpdates(androidx.car.app.IOnDoneCallback r3) {
            r2 = this;
            androidx.car.app.d r2 = r2.this$0
            r0 = 0
            r2.getClass()
            androidx.car.app.b r2 = new androidx.car.app.b
            r2.<init>()
            java.lang.String r1 = "stopLocationUpdates"
            androidx.car.app.utils.RemoteUtils.c(r0, r3, r1, r2)
            return
    }
}
