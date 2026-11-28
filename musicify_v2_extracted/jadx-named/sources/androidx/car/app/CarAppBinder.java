package androidx.car.app;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Binder;
import android.util.Log;
import androidx.car.app.utils.C8808j;
import androidx.car.app.utils.RemoteUtils;
import androidx.lifecycle.AbstractC9187u;
import java.security.InvalidParameterException;
import java.util.Objects;
import p000A.C0000a;
import p000A.C0005f;
import p021B.C0209a;
import p043C.C0459a;
import p118F9.C1357c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
final class CarAppBinder extends ICarApp.Stub {
    private AbstractC8809v mCurrentSession;
    private final SessionInfo mCurrentSessionInfo;
    private HandshakeInfo mHandshakeInfo;
    private C0209a mHostValidator;
    private AbstractServiceC8771n mService;

    public CarAppBinder(AbstractServiceC8771n abstractServiceC8771n, SessionInfo sessionInfo) {
        this.mService = abstractServiceC8771n;
        this.mCurrentSessionInfo = sessionInfo;
    }

    private AbstractC9187u getCurrentLifecycle() {
        return null;
    }

    private C0209a getHostValidator() {
        AbstractServiceC8771n abstractServiceC8771n = this.mService;
        Objects.requireNonNull(abstractServiceC8771n);
        abstractServiceC8771n.m11419a();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$getManager$7(String str, IOnDoneCallback iOnDoneCallback) {
        Objects.requireNonNull(this.mCurrentSession);
        str.getClass();
        if (str.equals("app") || str.equals("navigation")) {
            throw null;
        }
        RemoteUtils.m11430e(iOnDoneCallback, new InvalidParameterException(str.concat(" is not a valid manager type")), "getManager");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object lambda$onAppCreate$0(ICarHost iCarHost, Configuration configuration, Intent intent) throws C0005f {
        Objects.requireNonNull(this.mService);
        Objects.requireNonNull(this.mCurrentSessionInfo);
        throw new RuntimeException("Please override and implement CarAppService#onCreateSession(SessionInfo).");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppPause$3() throws C0005f {
        AbstractC8809v abstractC8809v = this.mCurrentSession;
        Objects.requireNonNull(abstractC8809v);
        abstractC8809v.m11442a(AbstractC9187u.a.ON_PAUSE);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppResume$2() throws C0005f {
        AbstractC8809v abstractC8809v = this.mCurrentSession;
        Objects.requireNonNull(abstractC8809v);
        abstractC8809v.m11442a(AbstractC9187u.a.ON_RESUME);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppStart$1() throws C0005f {
        AbstractC8809v abstractC8809v = this.mCurrentSession;
        Objects.requireNonNull(abstractC8809v);
        abstractC8809v.m11442a(AbstractC9187u.a.ON_START);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppStop$4() throws C0005f {
        AbstractC8809v abstractC8809v = this.mCurrentSession;
        Objects.requireNonNull(abstractC8809v);
        abstractC8809v.m11442a(AbstractC9187u.a.ON_STOP);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onConfigurationChanged$6(Configuration configuration) throws C0005f {
        AbstractC8809v abstractC8809v = this.mCurrentSession;
        Objects.requireNonNull(abstractC8809v);
        onConfigurationChangedInternal(abstractC8809v, configuration);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onNewIntent$5(Intent intent) throws C0005f {
        AbstractC8809v abstractC8809v = this.mCurrentSession;
        Objects.requireNonNull(abstractC8809v);
        onNewIntentInternal(abstractC8809v, intent);
        return null;
    }

    private void onConfigurationChangedInternal(AbstractC8809v abstractC8809v, Configuration configuration) {
        C8808j.m11440a();
        if (Log.isLoggable("CarApp", 3)) {
            Objects.toString(configuration);
        }
        abstractC8809v.getClass();
        throw null;
    }

    private void onNewIntentInternal(AbstractC8809v abstractC8809v, Intent intent) {
        C8808j.m11440a();
        abstractC8809v.getClass();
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
            AbstractServiceC8771n abstractServiceC8771n = this.mService;
            Objects.requireNonNull(abstractServiceC8771n);
            if (abstractServiceC8771n.f30364a == null) {
                abstractServiceC8771n.f30364a = AppInfo.create(abstractServiceC8771n);
            }
            RemoteUtils.m11431f(iOnDoneCallback, "getAppInfo", abstractServiceC8771n.f30364a);
        } catch (IllegalArgumentException e10) {
            RemoteUtils.m11430e(iOnDoneCallback, e10, "getAppInfo");
        }
    }

    public AbstractC8809v getCurrentSession() {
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
        C8808j.m11441b(new Runnable() { // from class: androidx.car.app.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f30310a.lambda$getManager$7(str, iOnDoneCallback);
            }
        });
    }

    @Override // androidx.car.app.ICarApp
    public void onAppCreate(final ICarHost iCarHost, final Intent intent, final Configuration configuration, IOnDoneCallback iOnDoneCallback) {
        if (Log.isLoggable("CarApp", 3)) {
            Objects.toString(intent);
        }
        RemoteUtils.m11427b(iOnDoneCallback, "onAppCreate", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.i
            @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
            /* JADX INFO: renamed from: a */
            public final Object mo3986a() {
                return this.f30306a.lambda$onAppCreate$0(iCarHost, configuration, intent);
            }
        });
        Log.isLoggable("CarApp", 3);
    }

    @Override // androidx.car.app.ICarApp
    public void onAppPause(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.m11428c(getCurrentLifecycle(), iOnDoneCallback, "onAppPause", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.f
            @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
            /* JADX INFO: renamed from: a */
            public final Object mo3986a() {
                return this.f30303a.lambda$onAppPause$3();
            }
        });
    }

    @Override // androidx.car.app.ICarApp
    public void onAppResume(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.m11428c(getCurrentLifecycle(), iOnDoneCallback, "onAppResume", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.l
            @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
            /* JADX INFO: renamed from: a */
            public final Object mo3986a() {
                return this.f30315a.lambda$onAppResume$2();
            }
        });
    }

    @Override // androidx.car.app.ICarApp
    public void onAppStart(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.m11428c(getCurrentLifecycle(), iOnDoneCallback, "onAppStart", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.g
            @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
            /* JADX INFO: renamed from: a */
            public final Object mo3986a() {
                return this.f30304a.lambda$onAppStart$1();
            }
        });
    }

    @Override // androidx.car.app.ICarApp
    public void onAppStop(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.m11428c(getCurrentLifecycle(), iOnDoneCallback, "onAppStop", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.h
            @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
            /* JADX INFO: renamed from: a */
            public final Object mo3986a() {
                return this.f30305a.lambda$onAppStop$4();
            }
        });
    }

    @Override // androidx.car.app.ICarApp
    public void onConfigurationChanged(final Configuration configuration, IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.m11428c(getCurrentLifecycle(), iOnDoneCallback, "onConfigurationChanged", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.e
            @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
            /* JADX INFO: renamed from: a */
            public final Object mo3986a() {
                return this.f30301a.lambda$onConfigurationChanged$6(configuration);
            }
        });
    }

    public void onDestroyLifecycle() {
        this.mCurrentSession = null;
    }

    @Override // androidx.car.app.ICarApp
    public void onHandshakeCompleted(C0000a c0000a, IOnDoneCallback iOnDoneCallback) {
        Objects.requireNonNull(this.mService);
        try {
            String hostPackageName = ((HandshakeInfo) c0000a.m0a()).getHostPackageName();
            Binder.getCallingUid();
            Objects.requireNonNull(hostPackageName);
            getHostValidator();
            throw null;
        } catch (C0005f | IllegalArgumentException e10) {
            RemoteUtils.m11430e(iOnDoneCallback, e10, "onHandshakeCompleted");
        }
    }

    @Override // androidx.car.app.ICarApp
    public void onNewIntent(final Intent intent, IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.m11428c(getCurrentLifecycle(), iOnDoneCallback, "onNewIntent", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.k
            @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
            /* JADX INFO: renamed from: a */
            public final Object mo3986a() {
                return this.f30313a.lambda$onNewIntent$5(intent);
            }
        });
    }

    public void setHandshakeInfo(HandshakeInfo handshakeInfo) {
        int hostCarAppApiLevel = handshakeInfo.getHostCarAppApiLevel();
        if (hostCarAppApiLevel < 1 || hostCarAppApiLevel > C0459a.m821a()) {
            throw new IllegalArgumentException(C1357c.m2282a(hostCarAppApiLevel, "Invalid Car App API level received: "));
        }
        this.mHandshakeInfo = handshakeInfo;
    }

    public void onAutoDriveEnabled() {
    }
}
