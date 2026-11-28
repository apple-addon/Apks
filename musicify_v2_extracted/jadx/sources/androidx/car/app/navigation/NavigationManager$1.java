package androidx.car.app.navigation;

import A.f;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import androidx.car.app.utils.j;
import androidx.lifecycle.AbstractC2922u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class NavigationManager$1 extends INavigationManager.Stub {
    final /* synthetic */ b this$0;
    final /* synthetic */ AbstractC2922u val$lifecycle;

    public NavigationManager$1(b bVar, AbstractC2922u abstractC2922u) {
        this.this$0 = bVar;
        this.val$lifecycle = abstractC2922u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object lambda$onStopNavigation$0() throws f {
        this.this$0.getClass();
        j.a();
        return null;
    }

    @Override // androidx.car.app.navigation.INavigationManager
    public void onStopNavigation(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.c(this.val$lifecycle, iOnDoneCallback, "onStopNavigation", new RemoteUtils.a() { // from class: androidx.car.app.navigation.a
            @Override // androidx.car.app.utils.RemoteUtils.a
            public final Object a() {
                return this.f29928a.lambda$onStopNavigation$0();
            }
        });
    }
}
