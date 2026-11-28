package p485X8;

import android.view.View;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.groupings.EditorialGroupingViewFragment;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.utils.C15588t0;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p047C3.C0532k;
import p389Sb.RunnableC6065h5;

/* JADX INFO: renamed from: X8.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7745u implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26432a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f26433b;

    public /* synthetic */ C7745u(BaseActivityFragment baseActivityFragment, int i10) {
        this.f26432a = i10;
        this.f26433b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        int i10 = 1;
        BaseActivityFragment baseActivityFragment = this.f26433b;
        switch (this.f26432a) {
            case 0:
                C11590T0 groupingsResult = (C11590T0) obj;
                int i11 = EditorialGroupingViewFragment.f44472j;
                C19981l.m26525g(groupingsResult, "groupingsResult");
                EditorialGroupingViewFragment editorialGroupingViewFragment = (EditorialGroupingViewFragment) baseActivityFragment;
                editorialGroupingViewFragment.showLoader(false);
                EnumC11592U0 enumC11592U0 = groupingsResult.f41890a;
                int i12 = enumC11592U0 == null ? -1 : EditorialGroupingViewFragment.C12428a.f44481a[enumC11592U0.ordinal()];
                if (i12 == 1) {
                    C7739o0 value = editorialGroupingViewFragment.m16362r1().getExtrasLiveResult().getValue();
                    List list = (List) groupingsResult.f41892c;
                    C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>> value2 = ((SocialBadgingViewModel) editorialGroupingViewFragment.f44477e.getValue()).getSocialBadgingLiveResult().getValue();
                    Map<String, List<C15588t0<String, SocialProfile>>> map = value2 != null ? value2.f41892c : null;
                    editorialGroupingViewFragment.removeErrorPage();
                    EditorialGroupingEpoxyController editorialGroupingEpoxyController = editorialGroupingViewFragment.f44475c;
                    if (editorialGroupingEpoxyController != null) {
                        editorialGroupingEpoxyController.setData(null, list, value, map);
                    }
                    editorialGroupingViewFragment.onPageContentReady(editorialGroupingViewFragment.pageUrl);
                } else {
                    if (i12 == 2) {
                        if (!editorialGroupingViewFragment.m16363s1()) {
                            editorialGroupingViewFragment.showNetworkErrorPage();
                        }
                        break;
                    } else if (i12 == 3) {
                        if (!editorialGroupingViewFragment.m16363s1()) {
                            editorialGroupingViewFragment.showResponseErrorPage(false);
                        }
                        break;
                    } else if (i12 == 4) {
                        if (!editorialGroupingViewFragment.m16363s1()) {
                            editorialGroupingViewFragment.showResponseErrorPage(true);
                        }
                        break;
                    }
                    C0532k.m1028e();
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                int i13 = AmplifyRedeemCodeFragment.f39475k;
                C19981l.m26522d(bool);
                ((AmplifyRedeemCodeFragment) baseActivityFragment).showLoader(bool.booleanValue());
                break;
            case 2:
                AddMusicPickerSheetFragment.onCreate$lambda$8((AddMusicPickerSheetFragment) baseActivityFragment, (List) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                PlaylistFragment playlistFragment = (PlaylistFragment) baseActivityFragment;
                View view = playlistFragment.getView();
                if (view != null) {
                    view.postDelayed(new RunnableC6065h5(playlistFragment, i10), 700L);
                }
                break;
        }
    }
}
