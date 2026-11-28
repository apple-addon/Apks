package p212K;

import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p822q0.C21820p0;
import p984z0.C25551T;

/* JADX INFO: renamed from: K.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2946C0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9546a;

    public /* synthetic */ C2946C0(int i10) {
        this.f9546a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f9546a) {
            case 0:
                C25551T c25551t = C2950E0.f9550a;
                return C3002d0.f9754a;
            case 1:
                return Unit.f64582a;
            case 2:
                return ListenNowEpoxyController.mRecommendationsToRefresh_delegate$lambda$7();
            case 3:
                return SearchLandingEpoxyController.mImpressionRecyclerViews_delegate$lambda$0();
            default:
                return new C21820p0();
        }
    }
}
