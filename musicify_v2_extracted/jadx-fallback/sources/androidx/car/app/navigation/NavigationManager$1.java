package androidx.car.app.navigation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class NavigationManager$1 extends androidx.car.app.navigation.INavigationManager.Stub {
    final /* synthetic */ androidx.car.app.navigation.b this$0;
    final /* synthetic */ androidx.lifecycle.AbstractC2922u val$lifecycle;

    public NavigationManager$1(androidx.car.app.navigation.b r1, androidx.lifecycle.AbstractC2922u r2) {
            r0 = this;
            r0.this$0 = r1
            r0.val$lifecycle = r2
            r0.<init>()
            return
    }

    private java.lang.Object lambda$onStopNavigation$0() throws A.f {
            r0 = this;
            androidx.car.app.navigation.b r0 = r0.this$0
            r0.getClass()
            androidx.car.app.utils.j.a()
            r0 = 0
            return r0
    }

    public static /* synthetic */ java.lang.Object s(androidx.car.app.navigation.NavigationManager$1 r0) {
            java.lang.Object r0 = r0.lambda$onStopNavigation$0()
            return r0
    }

    @Override // androidx.car.app.navigation.INavigationManager
    public void onStopNavigation(androidx.car.app.IOnDoneCallback r3) {
            r2 = this;
            androidx.lifecycle.u r0 = r2.val$lifecycle
            androidx.car.app.navigation.a r1 = new androidx.car.app.navigation.a
            r1.<init>(r2)
            java.lang.String r2 = "onStopNavigation"
            androidx.car.app.utils.RemoteUtils.c(r0, r3, r2, r1)
            return
    }
}
