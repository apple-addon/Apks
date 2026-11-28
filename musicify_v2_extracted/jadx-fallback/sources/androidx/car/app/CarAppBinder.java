package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
final class CarAppBinder extends androidx.car.app.ICarApp.Stub {
    private androidx.car.app.v mCurrentSession;
    private final androidx.car.app.SessionInfo mCurrentSessionInfo;
    private androidx.car.app.HandshakeInfo mHandshakeInfo;
    private B.a mHostValidator;
    private androidx.car.app.n mService;

    public CarAppBinder(androidx.car.app.n r1, androidx.car.app.SessionInfo r2) {
            r0 = this;
            r0.<init>()
            r0.mService = r1
            r0.mCurrentSessionInfo = r2
            return
    }

    public static /* synthetic */ java.lang.Object A(androidx.car.app.CarAppBinder r0) {
            java.lang.Object r0 = r0.lambda$onAppResume$2()
            return r0
    }

    public static /* synthetic */ void M3(androidx.car.app.CarAppBinder r0, java.lang.String r1, androidx.car.app.IOnDoneCallback r2) {
            r0.lambda$getManager$7(r1, r2)
            return
    }

    public static /* synthetic */ java.lang.Object N3(androidx.car.app.CarAppBinder r0) {
            java.lang.Object r0 = r0.lambda$onAppStart$1()
            return r0
    }

    public static /* synthetic */ java.lang.Object O3(androidx.car.app.CarAppBinder r0, android.content.res.Configuration r1) {
            java.lang.Object r0 = r0.lambda$onConfigurationChanged$6(r1)
            return r0
    }

    public static /* synthetic */ java.lang.Object P3(androidx.car.app.CarAppBinder r0, androidx.car.app.ICarHost r1, android.content.res.Configuration r2, android.content.Intent r3) {
            java.lang.Object r0 = r0.lambda$onAppCreate$0(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ java.lang.Object Q3(androidx.car.app.CarAppBinder r0, android.content.Intent r1) {
            java.lang.Object r0 = r0.lambda$onNewIntent$5(r1)
            return r0
    }

    private androidx.lifecycle.AbstractC2922u getCurrentLifecycle() {
            r0 = this;
            r0 = 0
            return r0
    }

    private B.a getHostValidator() {
            r0 = this;
            androidx.car.app.n r0 = r0.mService
            java.util.Objects.requireNonNull(r0)
            r0.a()
            r0 = 0
            return r0
    }

    public static /* synthetic */ java.lang.Object j1(androidx.car.app.CarAppBinder r0) {
            java.lang.Object r0 = r0.lambda$onAppPause$3()
            return r0
    }

    private void lambda$getManager$7(java.lang.String r3, androidx.car.app.IOnDoneCallback r4) {
            r2 = this;
            r0 = 0
            androidx.car.app.v r2 = r2.mCurrentSession
            java.util.Objects.requireNonNull(r2)
            r3.getClass()
            java.lang.String r2 = "getManager"
            java.lang.String r1 = "app"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L2b
            java.lang.String r1 = "navigation"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L2a
            java.security.InvalidParameterException r0 = new java.security.InvalidParameterException
            java.lang.String r1 = " is not a valid manager type"
            java.lang.String r3 = r3.concat(r1)
            r0.<init>(r3)
            androidx.car.app.utils.RemoteUtils.e(r4, r0, r2)
            return
        L2a:
            throw r0
        L2b:
            throw r0
    }

    private java.lang.Object lambda$onAppCreate$0(androidx.car.app.ICarHost r1, android.content.res.Configuration r2, android.content.Intent r3) throws A.f {
            r0 = this;
            androidx.car.app.n r1 = r0.mService
            java.util.Objects.requireNonNull(r1)
            androidx.car.app.SessionInfo r0 = r0.mCurrentSessionInfo
            java.util.Objects.requireNonNull(r0)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Please override and implement CarAppService#onCreateSession(SessionInfo)."
            r0.<init>(r1)
            throw r0
    }

    private /* synthetic */ java.lang.Object lambda$onAppPause$3() throws A.f {
            r1 = this;
            androidx.car.app.v r1 = r1.mCurrentSession
            java.util.Objects.requireNonNull(r1)
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_PAUSE
            r1.a(r0)
            r1 = 0
            return r1
    }

    private /* synthetic */ java.lang.Object lambda$onAppResume$2() throws A.f {
            r1 = this;
            androidx.car.app.v r1 = r1.mCurrentSession
            java.util.Objects.requireNonNull(r1)
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME
            r1.a(r0)
            r1 = 0
            return r1
    }

    private /* synthetic */ java.lang.Object lambda$onAppStart$1() throws A.f {
            r1 = this;
            androidx.car.app.v r1 = r1.mCurrentSession
            java.util.Objects.requireNonNull(r1)
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_START
            r1.a(r0)
            r1 = 0
            return r1
    }

    private /* synthetic */ java.lang.Object lambda$onAppStop$4() throws A.f {
            r1 = this;
            androidx.car.app.v r1 = r1.mCurrentSession
            java.util.Objects.requireNonNull(r1)
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_STOP
            r1.a(r0)
            r1 = 0
            return r1
    }

    private /* synthetic */ java.lang.Object lambda$onConfigurationChanged$6(android.content.res.Configuration r2) throws A.f {
            r1 = this;
            androidx.car.app.v r0 = r1.mCurrentSession
            java.util.Objects.requireNonNull(r0)
            r1.onConfigurationChangedInternal(r0, r2)
            r1 = 0
            return r1
    }

    private /* synthetic */ java.lang.Object lambda$onNewIntent$5(android.content.Intent r2) throws A.f {
            r1 = this;
            androidx.car.app.v r0 = r1.mCurrentSession
            java.util.Objects.requireNonNull(r0)
            r1.onNewIntentInternal(r0, r2)
            r1 = 0
            return r1
    }

    private void onConfigurationChangedInternal(androidx.car.app.v r2, android.content.res.Configuration r3) {
            r1 = this;
            androidx.car.app.utils.j.a()
            java.lang.String r1 = "CarApp"
            r0 = 3
            boolean r1 = android.util.Log.isLoggable(r1, r0)
            if (r1 == 0) goto Lf
            java.util.Objects.toString(r3)
        Lf:
            r2.getClass()
            r1 = 0
            throw r1
    }

    private void onNewIntentInternal(androidx.car.app.v r1, android.content.Intent r2) {
            r0 = this;
            androidx.car.app.utils.j.a()
            r1.getClass()
            return
    }

    public static /* synthetic */ java.lang.Object s(androidx.car.app.CarAppBinder r0) {
            java.lang.Object r0 = r0.lambda$onAppStop$4()
            return r0
    }

    public void destroy() {
            r1 = this;
            r1.onDestroyLifecycle()
            r0 = 0
            r1.mCurrentSession = r0
            r1.mHandshakeInfo = r0
            r1.mService = r0
            return
    }

    @Override // androidx.car.app.ICarApp
    public void getAppInfo(androidx.car.app.IOnDoneCallback r3) {
            r2 = this;
            java.lang.String r0 = "getAppInfo"
            androidx.car.app.n r2 = r2.mService     // Catch: java.lang.IllegalArgumentException -> L17
            java.util.Objects.requireNonNull(r2)     // Catch: java.lang.IllegalArgumentException -> L17
            androidx.car.app.AppInfo r1 = r2.f29927a     // Catch: java.lang.IllegalArgumentException -> L17
            if (r1 != 0) goto L11
            androidx.car.app.AppInfo r1 = androidx.car.app.AppInfo.create(r2)     // Catch: java.lang.IllegalArgumentException -> L17
            r2.f29927a = r1     // Catch: java.lang.IllegalArgumentException -> L17
        L11:
            androidx.car.app.AppInfo r2 = r2.f29927a     // Catch: java.lang.IllegalArgumentException -> L17
            androidx.car.app.utils.RemoteUtils.f(r3, r0, r2)     // Catch: java.lang.IllegalArgumentException -> L17
            return
        L17:
            r2 = move-exception
            androidx.car.app.utils.RemoteUtils.e(r3, r2, r0)
            return
    }

    public androidx.car.app.v getCurrentSession() {
            r0 = this;
            androidx.car.app.v r0 = r0.mCurrentSession
            return r0
    }

    public androidx.car.app.SessionInfo getCurrentSessionInfo() {
            r0 = this;
            androidx.car.app.SessionInfo r0 = r0.mCurrentSessionInfo
            return r0
    }

    public androidx.car.app.HandshakeInfo getHandshakeInfo() {
            r0 = this;
            androidx.car.app.HandshakeInfo r0 = r0.mHandshakeInfo
            return r0
    }

    @Override // androidx.car.app.ICarApp
    public void getManager(java.lang.String r2, androidx.car.app.IOnDoneCallback r3) {
            r1 = this;
            androidx.car.app.j r0 = new androidx.car.app.j
            r0.<init>(r1, r2, r3)
            androidx.car.app.utils.j.b(r0)
            return
    }

    @Override // androidx.car.app.ICarApp
    public void onAppCreate(androidx.car.app.ICarHost r4, android.content.Intent r5, android.content.res.Configuration r6, androidx.car.app.IOnDoneCallback r7) {
            r3 = this;
            java.lang.String r0 = "CarApp"
            r1 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r1)
            if (r2 == 0) goto Lc
            java.util.Objects.toString(r5)
        Lc:
            androidx.car.app.i r2 = new androidx.car.app.i
            r2.<init>(r3, r4, r6, r5)
            java.lang.String r3 = "onAppCreate"
            androidx.car.app.utils.RemoteUtils.b(r7, r3, r2)
            android.util.Log.isLoggable(r0, r1)
            return
    }

    @Override // androidx.car.app.ICarApp
    public void onAppPause(androidx.car.app.IOnDoneCallback r3) {
            r2 = this;
            androidx.lifecycle.u r0 = r2.getCurrentLifecycle()
            androidx.car.app.f r1 = new androidx.car.app.f
            r1.<init>(r2)
            java.lang.String r2 = "onAppPause"
            androidx.car.app.utils.RemoteUtils.c(r0, r3, r2, r1)
            return
    }

    @Override // androidx.car.app.ICarApp
    public void onAppResume(androidx.car.app.IOnDoneCallback r3) {
            r2 = this;
            androidx.lifecycle.u r0 = r2.getCurrentLifecycle()
            androidx.car.app.l r1 = new androidx.car.app.l
            r1.<init>(r2)
            java.lang.String r2 = "onAppResume"
            androidx.car.app.utils.RemoteUtils.c(r0, r3, r2, r1)
            return
    }

    @Override // androidx.car.app.ICarApp
    public void onAppStart(androidx.car.app.IOnDoneCallback r3) {
            r2 = this;
            androidx.lifecycle.u r0 = r2.getCurrentLifecycle()
            androidx.car.app.g r1 = new androidx.car.app.g
            r1.<init>(r2)
            java.lang.String r2 = "onAppStart"
            androidx.car.app.utils.RemoteUtils.c(r0, r3, r2, r1)
            return
    }

    @Override // androidx.car.app.ICarApp
    public void onAppStop(androidx.car.app.IOnDoneCallback r3) {
            r2 = this;
            androidx.lifecycle.u r0 = r2.getCurrentLifecycle()
            androidx.car.app.h r1 = new androidx.car.app.h
            r1.<init>(r2)
            java.lang.String r2 = "onAppStop"
            androidx.car.app.utils.RemoteUtils.c(r0, r3, r2, r1)
            return
    }

    public void onAutoDriveEnabled() {
            r0 = this;
            return
    }

    @Override // androidx.car.app.ICarApp
    public void onConfigurationChanged(android.content.res.Configuration r3, androidx.car.app.IOnDoneCallback r4) {
            r2 = this;
            androidx.lifecycle.u r0 = r2.getCurrentLifecycle()
            androidx.car.app.e r1 = new androidx.car.app.e
            r1.<init>(r2, r3)
            java.lang.String r2 = "onConfigurationChanged"
            androidx.car.app.utils.RemoteUtils.c(r0, r4, r2, r1)
            return
    }

    public void onDestroyLifecycle() {
            r1 = this;
            r0 = 0
            r1.mCurrentSession = r0
            return
    }

    @Override // androidx.car.app.ICarApp
    public void onHandshakeCompleted(A.a r2, androidx.car.app.IOnDoneCallback r3) {
            r1 = this;
            androidx.car.app.n r0 = r1.mService
            java.util.Objects.requireNonNull(r0)
            java.lang.Object r2 = r2.a()     // Catch: java.lang.Throwable -> L1a
            androidx.car.app.HandshakeInfo r2 = (androidx.car.app.HandshakeInfo) r2     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = r2.getHostPackageName()     // Catch: java.lang.Throwable -> L1a
            android.os.Binder.getCallingUid()     // Catch: java.lang.Throwable -> L1a
            java.util.Objects.requireNonNull(r2)     // Catch: java.lang.Throwable -> L1a
            r1.getHostValidator()     // Catch: java.lang.Throwable -> L1a
            r1 = 0
            throw r1
        L1a:
            r1 = move-exception
            java.lang.String r2 = "onHandshakeCompleted"
            androidx.car.app.utils.RemoteUtils.e(r3, r1, r2)
            return
    }

    @Override // androidx.car.app.ICarApp
    public void onNewIntent(android.content.Intent r3, androidx.car.app.IOnDoneCallback r4) {
            r2 = this;
            androidx.lifecycle.u r0 = r2.getCurrentLifecycle()
            androidx.car.app.k r1 = new androidx.car.app.k
            r1.<init>(r2, r3)
            java.lang.String r2 = "onNewIntent"
            androidx.car.app.utils.RemoteUtils.c(r0, r4, r2, r1)
            return
    }

    public void setHandshakeInfo(androidx.car.app.HandshakeInfo r3) {
            r2 = this;
            int r0 = r3.getHostCarAppApiLevel()
            r1 = 1
            if (r0 < r1) goto L10
            int r1 = C.a.a()
            if (r0 > r1) goto L10
            r2.mHandshakeInfo = r3
            return
        L10:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid Car App API level received: "
            java.lang.String r3 = F9.c.a(r0, r3)
            r2.<init>(r3)
            throw r2
    }
}
