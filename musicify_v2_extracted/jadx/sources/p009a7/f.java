package p009a7;

import E.a;
import E1.M;
import M9.p;
import Nj.C1699g;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.commerce.activities.SonosAppleFragment;
import com.apple.android.music.commerce.activities.c;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f28832b;

    public /* synthetic */ f(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f28831a = i10;
        this.f28832b = componentCallbacksC2867o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f28832b;
        switch (this.f28831a) {
            case 0:
                int i10 = AmplifyRedeemCodeFragment.f38311k;
                ((AmplifyRedeemCodeFragment) componentCallbacksC2867o).finish();
                break;
            case 1:
                SonosAppleFragment sonosAppleFragment = (SonosAppleFragment) componentCallbacksC2867o;
                sonosAppleFragment.getClass();
                C1699g.c(a.g(sonosAppleFragment), null, null, new c(sonosAppleFragment, null), 3);
                break;
            default:
                d dVar = SearchLandingFragment.l;
                SearchLandingFragment searchLandingFragment = (SearchLandingFragment) componentCallbacksC2867o;
                ((SearchViewModel) searchLandingFragment.f48839b.getValue()).setShowSearchKeyboardAutomatically(Boolean.TRUE);
                p.p(M.g(searchLandingFragment), R.id.recently_search_fragment, null, null, null, 14);
                break;
        }
    }
}
