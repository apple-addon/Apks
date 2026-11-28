package Q9;

import Nj.G;
import Nj.H;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15776b;

    public /* synthetic */ p(n nVar, int i10) {
        this.f15775a = 0;
        this.f15776b = nVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f15776b;
        switch (this.f15775a) {
            case 0:
                ((Integer) obj2).getClass();
                q.a((n) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                if (iIntValue >= 0) {
                    M0.q qVar = (M0.q) obj3;
                    if (iIntValue < qVar.size() && iIntValue2 >= 0 && iIntValue2 < qVar.size()) {
                        qVar.add(iIntValue2, qVar.remove(iIntValue));
                    }
                }
                break;
            default:
                Throwable cause = (Throwable) obj;
                G lifecycleScope = (G) obj2;
                com.apple.android.music.search.d dVar = SearchLandingFragment.l;
                kotlin.jvm.internal.l.g(cause, "cause");
                kotlin.jvm.internal.l.g(lifecycleScope, "lifecycleScope");
                if (H.g(lifecycleScope)) {
                    SearchLandingFragment searchLandingFragment = (SearchLandingFragment) obj3;
                    searchLandingFragment.showLoader(false);
                    if (searchLandingFragment.canLoadContent()) {
                        searchLandingFragment.showResponseErrorPage(true);
                    } else {
                        searchLandingFragment.showNetworkErrorPage();
                    }
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ p(Object obj, int i10) {
        this.f15775a = i10;
        this.f15776b = obj;
    }
}
