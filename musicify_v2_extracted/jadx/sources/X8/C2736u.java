package X8;

import C3.C0993k;
import Sb.RunnableC2207h5;
import android.view.View;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.groupings.EditorialGroupingViewFragment;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.utils.C4175t0;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: X8.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2736u implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f26084b;

    public /* synthetic */ C2736u(BaseActivityFragment baseActivityFragment, int i10) {
        this.f26083a = i10;
        this.f26084b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        int i10 = 1;
        BaseActivityFragment baseActivityFragment = this.f26084b;
        switch (this.f26083a) {
            case 0:
                T0 groupingsResult = (T0) obj;
                int i11 = EditorialGroupingViewFragment.f43256j;
                kotlin.jvm.internal.l.g(groupingsResult, "groupingsResult");
                EditorialGroupingViewFragment editorialGroupingViewFragment = (EditorialGroupingViewFragment) baseActivityFragment;
                editorialGroupingViewFragment.showLoader(false);
                U0 u9 = groupingsResult.f40702a;
                int i12 = u9 == null ? -1 : EditorialGroupingViewFragment.a.f43265a[u9.ordinal()];
                if (i12 == 1) {
                    o0 value = editorialGroupingViewFragment.r1().getExtrasLiveResult().getValue();
                    List list = (List) groupingsResult.f40704c;
                    T0<Map<String, List<C4175t0<String, SocialProfile>>>> value2 = ((SocialBadgingViewModel) editorialGroupingViewFragment.f43261e.getValue()).getSocialBadgingLiveResult().getValue();
                    Map<String, List<C4175t0<String, SocialProfile>>> map = value2 != null ? value2.f40704c : null;
                    editorialGroupingViewFragment.removeErrorPage();
                    EditorialGroupingEpoxyController editorialGroupingEpoxyController = editorialGroupingViewFragment.f43259c;
                    if (editorialGroupingEpoxyController != null) {
                        editorialGroupingEpoxyController.setData(null, list, value, map);
                    }
                    editorialGroupingViewFragment.onPageContentReady(editorialGroupingViewFragment.pageUrl);
                } else {
                    if (i12 == 2) {
                        if (!editorialGroupingViewFragment.s1()) {
                            editorialGroupingViewFragment.showNetworkErrorPage();
                        }
                        break;
                    } else if (i12 == 3) {
                        if (!editorialGroupingViewFragment.s1()) {
                            editorialGroupingViewFragment.showResponseErrorPage(false);
                        }
                        break;
                    } else if (i12 == 4) {
                        if (!editorialGroupingViewFragment.s1()) {
                            editorialGroupingViewFragment.showResponseErrorPage(true);
                        }
                        break;
                    }
                    C0993k.e();
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                int i13 = AmplifyRedeemCodeFragment.f38311k;
                kotlin.jvm.internal.l.d(bool);
                ((AmplifyRedeemCodeFragment) baseActivityFragment).showLoader(bool.booleanValue());
                break;
            case 2:
                AddMusicPickerSheetFragment.onCreate$lambda$8((AddMusicPickerSheetFragment) baseActivityFragment, (List) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                PlaylistFragment playlistFragment = (PlaylistFragment) baseActivityFragment;
                View view = playlistFragment.getView();
                if (view != null) {
                    view.postDelayed(new RunnableC2207h5(playlistFragment, i10), 700L);
                }
                break;
        }
    }
}
