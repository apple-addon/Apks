package androidx.car.app;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Binder;
import android.util.Log;
import androidx.car.app.utils.RemoteUtils;
import androidx.lifecycle.AbstractC2922u;
import java.security.InvalidParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
final class CarAppBinder extends ICarApp.Stub {
    private v mCurrentSession;
    private final SessionInfo mCurrentSessionInfo;
    private HandshakeInfo mHandshakeInfo;
    private B.a mHostValidator;
    private n mService;

    public CarAppBinder(n nVar, SessionInfo sessionInfo) {
        this.mService = nVar;
        this.mCurrentSessionInfo = sessionInfo;
    }

    private AbstractC2922u getCurrentLifecycle() {
        return null;
    }

    private B.a getHostValidator() {
        n nVar = this.mService;
        Objects.requireNonNull(nVar);
        nVar.a();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$getManager$7(String str, IOnDoneCallback iOnDoneCallback) {
        Objects.requireNonNull(this.mCurrentSession);
        str.getClass();
        if (str.equals("app") || str.equals("navigation")) {
            throw null;
        }
        RemoteUtils.e(iOnDoneCallback, new InvalidParameterException(str.concat(" is not a valid manager type")), "getManager");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object lambda$onAppCreate$0(ICarHost iCarHost, Configuration configuration, Intent intent) throws A.f {
        Objects.requireNonNull(this.mService);
        Objects.requireNonNull(this.mCurrentSessionInfo);
        throw new RuntimeException("Please override and implement CarAppService#onCreateSession(SessionInfo).");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppPause$3() throws A.f {
        v vVar = this.mCurrentSession;
        Objects.requireNonNull(vVar);
        vVar.a(AbstractC2922u.a.ON_PAUSE);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppResume$2() throws A.f {
        v vVar = this.mCurrentSession;
        Objects.requireNonNull(vVar);
        vVar.a(AbstractC2922u.a.ON_RESUME);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppStart$1() throws A.f {
        v vVar = this.mCurrentSession;
        Objects.requireNonNull(vVar);
        vVar.a(AbstractC2922u.a.ON_START);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppStop$4() throws A.f {
        v vVar = this.mCurrentSession;
        Objects.requireNonNull(vVar);
        vVar.a(AbstractC2922u.a.ON_STOP);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onConfigurationChanged$6(Configuration configuration) throws A.f {
        v vVar = this.mCurrentSession;
        Objects.requireNonNull(vVar);
        onConfigurationChangedInternal(vVar, configuration);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onNewIntent$5(Intent intent) throws A.f {
        v vVar = this.mCurrentSession;
        Objects.requireNonNull(vVar);
        onNewIntentInternal(vVar, intent);
        return null;
    }

    private void onConfigurationChangedInternal(v vVar, Configuration configuration) {
        androidx.car.app.utils.j.a();
        if (Log.isLoggable("CarApp", 3)) {
            Objects.toString(configuration);
        }
        vVar.getClass();
        throw null;
    }

    private void onNewIntentInternal(v vVar, Intent intent) {
        androidx.car.app.utils.j.a();
        vVar.getClass();
    }

    public void destroy() {
        onDestroyLifecycle();
        this.mCurrentSession = null;
        this.mHandshakeInfo = null;
        this.mService = null;
    }

    @Override // androidx.car.app.ICarApp
    public void getAppInfo(IOnDoneCallback iOnDoneCallback) {
        try {
            n nVar = this.mService;
            Objects.requireNonNull(nVar);
            if (nVar.f29927a == null) {
                nVar.f29927a = AppInfo.create(nVar);
            }
            RemoteUtils.f(iOnDoneCallback, "getAppInfo", nVar.f29927a);
        } catch (IllegalArgumentException e10) {
            RemoteUtils.e(iOnDoneCallback, e10, "getAppInfo");
        }
    }

    public v getCurrentSession() {
        return this.mCurrentSession;
    }

    public SessionInfo getCurrentSessionInfo() {
        return this.mCurrentSessionInfo;
    }

    public HandshakeInfo getHandshakeInfo() {
        return this.mHandshakeInfo;
    }

    @Override // androidx.car.app.ICarApp
    public void getManager(final String str, final IOnDoneCallback iOnDoneCallback) {
        androidx.car.app.utils.j.b(new Runnable() { // from class: androidx.car.app.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f29873a.lambda$getManager$7(str, iOnDoneCallback);
            }
        });
    }

    @Override // androidx.car.app.ICarApp
    public void onAppCreate(final ICarHost iCarHost, final Intent intent, final Configuration configuration, IOnDoneCallback iOnDoneCallback) {
        if (Log.isLoggable("CarApp", 3)) {
            Objects.toString(intent);
        }
        RemoteUtils.b(iOnDoneCallback, "onAppCreate", new RemoteUtils.a() { // from class: androidx.car.app.i
            @Override // androidx.car.app.utils.RemoteUtils.a
            public final Object a() {
                return this.f29869a.lambda$onAppCreate$0(iCarHost, configuration, intent);
            }
        });
        Log.isLoggable("CarApp", 3);
    }

    @Override // androidx.car.app.ICarApp
    public void onAppPause(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.c(getCurrentLifecycle(), iOnDoneCallback, "onAppPause", new RemoteUtils.a() { // from class: androidx.car.app.f
            @Override // androidx.car.app.utils.RemoteUtils.a
            public final Object a() {
                return this.f29866a.lambda$onAppPause$3();
            }
        });
    }

    @Override // androidx.car.app.ICarApp
    public void onAppResume(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.c(getCurrentLifecycle(), iOnDoneCallback, "onAppResume", new RemoteUtils.a() { // from class: androidx.car.app.l
            @Override // androidx.car.app.utils.RemoteUtils.a
            public final Object a() {
                return this.f29878a.lambda$onAppResume$2();
            }
        });
    }

    @Override // androidx.car.app.ICarApp
    public void onAppStart(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.c(getCurrentLifecycle(), iOnDoneCallback, "onAppStart", new RemoteUtils.a() { // from class: androidx.car.app.g
            @Override // androidx.car.app.utils.RemoteUtils.a
            public final Object a() {
                return this.f29867a.lambda$onAppStart$1();
            }
        });
    }

    @Override // androidx.car.app.ICarApp
    public void onAppStop(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.c(getCurrentLifecycle(), iOnDoneCallback, "onAppStop", new RemoteUtils.a() { // from class: androidx.car.app.h
            @Override // androidx.car.app.utils.RemoteUtils.a
            public final Object a() {
                return this.f29868a.lambda$onAppStop$4();
            }
        });
    }

    @Override // androidx.car.app.ICarApp
    public void onConfigurationChanged(final Configuration configuration, IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.c(getCurrentLifecycle(), iOnDoneCallback, "onConfigurationChanged", new RemoteUtils.a() { // from class: androidx.car.app.e
            @Override // androidx.car.app.utils.RemoteUtils.a
            public final Object a() {
                return this.f29864a.lambda$onConfigurationChanged$6(configuration);
            }
        });
    }

    public void onDestroyLifecycle() {
        this.mCurrentSession = null;
    }

    @Override // androidx.car.app.ICarApp
    public void onHandshakeCompleted(A.a aVar, IOnDoneCallback iOnDoneCallback) {
        Objects.requireNonNull(this.mService);
        try {
            String hostPackageName = ((HandshakeInfo) aVar.a()).getHostPackageName();
            Binder.getCallingUid();
            Objects.requireNonNull(hostPackageName);
            getHostValidator();
            throw null;
        } catch (A.f | IllegalArgumentException e10) {
            RemoteUtils.e(iOnDoneCallback, e10, "onHandshakeCompleted");
        }
    }

    @Override // androidx.car.app.ICarApp
    public void onNewIntent(final Intent intent, IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.c(getCurrentLifecycle(), iOnDoneCallback, "onNewIntent", new RemoteUtils.a() { // from class: androidx.car.app.k
            @Override // androidx.car.app.utils.RemoteUtils.a
            public final Object a() {
                return this.f29876a.lambda$onNewIntent$5(intent);
            }
        });
    }

    public void setHandshakeInfo(HandshakeInfo handshakeInfo) {
        int hostCarAppApiLevel = handshakeInfo.getHostCarAppApiLevel();
        if (hostCarAppApiLevel < 1 || hostCarAppApiLevel > C.a.a()) {
            throw new IllegalArgumentException(F9.c.a(hostCarAppApiLevel, "Invalid Car App API level received: "));
        }
        this.mHandshakeInfo = handshakeInfo;
    }

    public void onAutoDriveEnabled() {
    }
}
