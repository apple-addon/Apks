package androidx.car.app;

import J3.C1338g;
import android.content.pm.PackageManager;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class AppManager$1 extends IAppManager.Stub {
    final /* synthetic */ d this$0;
    final /* synthetic */ p val$carContext;

    public AppManager$1(d dVar, p pVar) {
        this.this$0 = dVar;
        this.val$carContext = pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$onBackPressed$0(p pVar) throws A.f {
        pVar.getClass();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$startLocationUpdates$1(p pVar) throws A.f {
        ((d) pVar.a(d.class)).getClass();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$stopLocationUpdates$2(p pVar) throws A.f {
        ((d) pVar.a(d.class)).getClass();
        throw null;
    }

    @Override // androidx.car.app.IAppManager
    public void getTemplate(IOnDoneCallback iOnDoneCallback) {
        this.this$0.getClass();
        u uVar = (u) this.val$carContext.a(u.class);
        Objects.requireNonNull(uVar);
        RemoteUtils.c(null, iOnDoneCallback, "getTemplate", new C1338g(uVar, 3));
    }

    @Override // androidx.car.app.IAppManager
    public void onBackPressed(IOnDoneCallback iOnDoneCallback) {
        this.this$0.getClass();
        RemoteUtils.c(null, iOnDoneCallback, "onBackPressed", new a());
    }

    @Override // androidx.car.app.IAppManager
    public void startLocationUpdates(IOnDoneCallback iOnDoneCallback) {
        PackageManager packageManager = this.val$carContext.getPackageManager();
        boolean z10 = packageManager.checkPermission("android.permission.ACCESS_FINE_LOCATION", this.val$carContext.getPackageName()) == -1;
        boolean z11 = packageManager.checkPermission("android.permission.ACCESS_COARSE_LOCATION", this.val$carContext.getPackageName()) == -1;
        if (z10 && z11) {
            RemoteUtils.e(iOnDoneCallback, new SecurityException("Location permission(s) not granted."), "startLocationUpdates");
        }
        this.this$0.getClass();
        RemoteUtils.c(null, iOnDoneCallback, "startLocationUpdates", new c());
    }

    @Override // androidx.car.app.IAppManager
    public void stopLocationUpdates(IOnDoneCallback iOnDoneCallback) {
        this.this$0.getClass();
        RemoteUtils.c(null, iOnDoneCallback, "stopLocationUpdates", new b());
    }
}
