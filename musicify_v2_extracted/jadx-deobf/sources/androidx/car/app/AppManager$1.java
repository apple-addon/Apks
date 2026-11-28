package androidx.car.app;

import android.content.pm.PackageManager;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;
import p000A.C0005f;
import p195J3.C2499g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class AppManager$1 extends IAppManager.Stub {
    final /* synthetic */ C8681d this$0;
    final /* synthetic */ C8789p val$carContext;

    public AppManager$1(C8681d c8681d, C8789p c8789p) {
        this.this$0 = c8681d;
        this.val$carContext = c8789p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$onBackPressed$0(C8789p c8789p) throws C0005f {
        c8789p.getClass();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$startLocationUpdates$1(C8789p c8789p) throws C0005f {
        ((C8681d) c8789p.m11422a(C8681d.class)).getClass();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$stopLocationUpdates$2(C8789p c8789p) throws C0005f {
        ((C8681d) c8789p.m11422a(C8681d.class)).getClass();
        throw null;
    }

    @Override // androidx.car.app.IAppManager
    public void getTemplate(IOnDoneCallback iOnDoneCallback) {
        this.this$0.getClass();
        C8795u c8795u = (C8795u) this.val$carContext.m11422a(C8795u.class);
        Objects.requireNonNull(c8795u);
        RemoteUtils.m11428c(null, iOnDoneCallback, "getTemplate", new C2499g(c8795u, 3));
    }

    @Override // androidx.car.app.IAppManager
    public void onBackPressed(IOnDoneCallback iOnDoneCallback) {
        this.this$0.getClass();
        RemoteUtils.m11428c(null, iOnDoneCallback, "onBackPressed", new C8678a());
    }

    @Override // androidx.car.app.IAppManager
    public void startLocationUpdates(IOnDoneCallback iOnDoneCallback) {
        PackageManager packageManager = this.val$carContext.getPackageManager();
        boolean z10 = packageManager.checkPermission("android.permission.ACCESS_FINE_LOCATION", this.val$carContext.getPackageName()) == -1;
        boolean z11 = packageManager.checkPermission("android.permission.ACCESS_COARSE_LOCATION", this.val$carContext.getPackageName()) == -1;
        if (z10 && z11) {
            RemoteUtils.m11430e(iOnDoneCallback, new SecurityException("Location permission(s) not granted."), "startLocationUpdates");
        }
        this.this$0.getClass();
        RemoteUtils.m11428c(null, iOnDoneCallback, "startLocationUpdates", new C8680c());
    }

    @Override // androidx.car.app.IAppManager
    public void stopLocationUpdates(IOnDoneCallback iOnDoneCallback) {
        this.this$0.getClass();
        RemoteUtils.m11428c(null, iOnDoneCallback, "stopLocationUpdates", new C8679b());
    }
}
