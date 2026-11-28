package K;

import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import kotlin.Unit;
import p331q0.C5778p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9434a;

    public /* synthetic */ C0(int i10) {
        this.f9434a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f9434a) {
            case 0:
                p506z0.T t9 = E0.f9438a;
                return C1529d0.f9642a;
            case 1:
                return Unit.f62964a;
            case 2:
                return ListenNowEpoxyController.mRecommendationsToRefresh_delegate$lambda$7();
            case 3:
                return SearchLandingEpoxyController.mImpressionRecyclerViews_delegate$lambda$0();
            default:
                return new C5778p0();
        }
    }
}
