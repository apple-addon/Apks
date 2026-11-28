package p345Q9;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p253M0.C3584q;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Q9.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4772p implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15971a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15972b;

    public /* synthetic */ C4772p(C4770n c4770n, int i10) {
        this.f15971a = 0;
        this.f15972b = c4770n;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f15972b;
        switch (this.f15971a) {
            case 0:
                ((Integer) obj2).getClass();
                C4773q.m7045a((C4770n) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                if (iIntValue >= 0) {
                    C3584q c3584q = (C3584q) obj3;
                    if (iIntValue < c3584q.size() && iIntValue2 >= 0 && iIntValue2 < c3584q.size()) {
                        c3584q.add(iIntValue2, c3584q.remove(iIntValue));
                    }
                }
                break;
            default:
                Throwable cause = (Throwable) obj;
                InterfaceC4052G lifecycleScope = (InterfaceC4052G) obj2;
                C14660d c14660d = SearchLandingFragment.f50202l;
                C19981l.m26525g(cause, "cause");
                C19981l.m26525g(lifecycleScope, "lifecycleScope");
                if (C4054H.m6148g(lifecycleScope)) {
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
        return Unit.f64582a;
    }

    public /* synthetic */ C4772p(Object obj, int i10) {
        this.f15971a = i10;
        this.f15972b = obj;
    }
}
