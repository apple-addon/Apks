package p145Gf;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import bi.C10075n;
import com.apple.android.music.common.actionsheet.C11648T;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.Citation;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import p886u.C23380a;

/* JADX INFO: renamed from: Gf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ViewOnClickListenerC1685m implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5468a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5469b;

    public /* synthetic */ ViewOnClickListenerC1685m(Object obj, int i10) {
        this.f5468a = i10;
        this.f5469b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Citation[] citationArr;
        Object obj = this.f5469b;
        switch (this.f5468a) {
            case 0:
                ((C1689q) obj).m2820u();
                break;
            case 1:
                ((MusicContentFragment) obj).m16028p1();
                break;
            case 2:
                int i10 = FullScreenVideoActivity.f48494n0;
                FullScreenVideoActivity fullScreenVideoActivity = (FullScreenVideoActivity) obj;
                fullScreenVideoActivity.m17534U().setArePlayerControlsVisible(true ^ fullScreenVideoActivity.m17534U().getArePlayerControlsVisible());
                break;
            default:
                int i11 = Search2ResultsPagerFragment.f50285u0;
                Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) obj;
                SearchViewModel<Object> searchViewModel = search2ResultsPagerFragment.f2846c0;
                if (searchViewModel != null && (citationArr = searchViewModel.citations) != null) {
                    if (citationArr.length > 1) {
                        ActivityC9033t activity = search2ResultsPagerFragment.getActivity();
                        if (activity != null) {
                            C11648T c11648t = new C11648T();
                            c11648t.setArguments(new Bundle());
                            c11648t.show(activity.m12337M(), C11648T.class.getSimpleName());
                        }
                        break;
                    } else if (!search2ResultsPagerFragment.isFragmentFinishing() && search2ResultsPagerFragment.getContext() != null) {
                        Context contextRequireContext = search2ResultsPagerFragment.requireContext();
                        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.link;
                        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
                        Citation citation = (Citation) C10075n.m14359S(citationArr);
                        EnumC13331b.m16922u(contextRequireContext, clickTargetType, clickActionType, "Source", citation != null ? citation.getUrl() : null, null, null, null, "searchQueryContext");
                        C23380a c23380aM29684a = new C23380a.d().m29684a();
                        Context contextRequireContext2 = search2ResultsPagerFragment.requireContext();
                        Citation citation2 = (Citation) C10075n.m14359S(citationArr);
                        c23380aM29684a.m29680a(contextRequireContext2, Uri.parse(citation2 != null ? citation2.getUrl() : null));
                        break;
                    }
                }
                break;
        }
    }
}
