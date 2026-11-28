package androidx.car.app.navigation;

import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.C8808j;
import androidx.car.app.utils.RemoteUtils;
import androidx.lifecycle.AbstractC9187u;
import p000A.C0005f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class NavigationManager$1 extends INavigationManager.Stub {
    final /* synthetic */ C8773b this$0;
    final /* synthetic */ AbstractC9187u val$lifecycle;

    public NavigationManager$1(C8773b c8773b, AbstractC9187u abstractC9187u) {
        this.this$0 = c8773b;
        this.val$lifecycle = abstractC9187u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object lambda$onStopNavigation$0() throws C0005f {
        this.this$0.getClass();
        C8808j.m11440a();
        return null;
    }

    @Override // androidx.car.app.navigation.INavigationManager
    public void onStopNavigation(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.m11428c(this.val$lifecycle, iOnDoneCallback, "onStopNavigation", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.navigation.a
            @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
            /* JADX INFO: renamed from: a */
            public final Object mo3986a() {
                return this.f30365a.lambda$onStopNavigation$0();
            }
        });
    }
}
