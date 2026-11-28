package Gf;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.common.actionsheet.T;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.Citation;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5427b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f5426a = i10;
        this.f5427b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Citation[] citationArr;
        Object obj = this.f5427b;
        switch (this.f5426a) {
            case 0:
                ((q) obj).u();
                break;
            case 1:
                ((MusicContentFragment) obj).p1();
                break;
            case 2:
                int i10 = FullScreenVideoActivity.f47214n0;
                FullScreenVideoActivity fullScreenVideoActivity = (FullScreenVideoActivity) obj;
                fullScreenVideoActivity.U().setArePlayerControlsVisible(true ^ fullScreenVideoActivity.U().getArePlayerControlsVisible());
                break;
            default:
                int i11 = Search2ResultsPagerFragment.f48920u0;
                Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) obj;
                SearchViewModel<Object> searchViewModel = search2ResultsPagerFragment.f2844c0;
                if (searchViewModel != null && (citationArr = searchViewModel.citations) != null) {
                    if (citationArr.length > 1) {
                        ActivityC2871t activity = search2ResultsPagerFragment.getActivity();
                        if (activity != null) {
                            T t9 = new T();
                            t9.setArguments(new Bundle());
                            t9.show(activity.M(), T.class.getSimpleName());
                        }
                        break;
                    } else if (!search2ResultsPagerFragment.isFragmentFinishing() && search2ResultsPagerFragment.getContext() != null) {
                        Context contextRequireContext = search2ResultsPagerFragment.requireContext();
                        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.link;
                        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
                        Citation citation = (Citation) p042bi.n.S(citationArr);
                        com.apple.android.music.metrics.b.u(contextRequireContext, clickTargetType, clickActionType, "Source", citation != null ? citation.getUrl() : null, null, null, null, "searchQueryContext");
                        p409u.a aVarA = new u.a.d().a();
                        Context contextRequireContext2 = search2ResultsPagerFragment.requireContext();
                        Citation citation2 = (Citation) p042bi.n.S(citationArr);
                        aVarA.a(contextRequireContext2, Uri.parse(citation2 != null ? citation2.getUrl() : null));
                        break;
                    }
                }
                break;
        }
    }
}
