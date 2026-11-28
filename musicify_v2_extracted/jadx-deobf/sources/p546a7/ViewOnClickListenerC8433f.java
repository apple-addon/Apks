package p546a7;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.commerce.activities.C11265c;
import com.apple.android.music.commerce.activities.SonosAppleFragment;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import p087E.C0911a;
import p089E1.C0953M;
import p262M9.C3671p;
import p292Nj.C4101g;

/* JADX INFO: renamed from: a7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC8433f implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29241a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f29242b;

    public /* synthetic */ ViewOnClickListenerC8433f(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f29241a = i10;
        this.f29242b = componentCallbacksC9028o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f29242b;
        switch (this.f29241a) {
            case 0:
                int i10 = AmplifyRedeemCodeFragment.f39475k;
                ((AmplifyRedeemCodeFragment) componentCallbacksC9028o).finish();
                break;
            case 1:
                SonosAppleFragment sonosAppleFragment = (SonosAppleFragment) componentCallbacksC9028o;
                sonosAppleFragment.getClass();
                C4101g.m6221c(C0911a.m1575g(sonosAppleFragment), null, null, new C11265c(sonosAppleFragment, null), 3);
                break;
            default:
                C14660d c14660d = SearchLandingFragment.f50202l;
                SearchLandingFragment searchLandingFragment = (SearchLandingFragment) componentCallbacksC9028o;
                ((SearchViewModel) searchLandingFragment.f50204b.getValue()).setShowSearchKeyboardAutomatically(Boolean.TRUE);
                C3671p.m5699p(C0953M.m1666g(searchLandingFragment), R.id.recently_search_fragment, null, null, null, 14);
                break;
        }
    }
}
