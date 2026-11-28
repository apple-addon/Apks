package F7;

import E1.L;
import E1.M;
import Nj.C1727u0;
import O.C1738a1;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.concerts.ConcertDetailsFragment;
import com.apple.android.music.concerts.ConcertDetailsViewModel;
import com.apple.android.music.data.emoji.db.EmojiDatabase_Impl;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.ui.modal.C4086a;
import java.util.HashMap;
import kotlin.Unit;
import p024b0.U0;
import p242la.C5382v0;
import p311p0.p0;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC6996r0;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4006b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f4005a = i10;
        this.f4006b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f4006b;
        switch (this.f4005a) {
            case 0:
                return BaseCollectionViewModel.footerData_delegate$lambda$7((BaseCollectionViewModel) obj);
            case 1:
                return Boolean.valueOf(((C1738a1) obj).f14366H);
            case 2:
                return (U0.d) obj;
            case 3:
                return ((U0) obj).d();
            case 4:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                return ((PlaylistEditCoverFragment) obj).x1().getFirstTrackArtwork().getValue();
            case 5:
                HashMap<String, String> map2 = PlaylistEditFragment.f38861e;
                return Integer.valueOf(((InterfaceC6996r0) obj).p());
            case 6:
                return EmojiDatabase_Impl._emojiDao$lambda$2((EmojiDatabase_Impl) obj);
            case 7:
                return ListenNowViewModel.mUserProfileResult_delegate$lambda$3((ListenNowViewModel) obj);
            case 8:
                int i10 = AccountSettingsSubscriptionFragment.f49278h;
                ((AccountSettingsSubscriptionFragment) obj).dismissAlertDialog();
                return Unit.f62964a;
            case 9:
                int i11 = SDKLinkedAppsSettingsFragment.f49481b;
                ((SDKLinkedAppsSettingsFragment) obj).s1().setEditMode(true);
                return Unit.f62964a;
            case 10:
                M.g((SocialProfileFragment) obj).f();
                return Unit.f62964a;
            case 11:
                ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) obj;
                return new ConcertDetailsViewModel.b(concertDetailsFragment.f42724c, concertDetailsFragment.f42725d);
            case 12:
                p308oi.a<Unit> aVar = ((C5382v0) obj).f64201j;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
            case 13:
                p0 p0Var = (p0) obj;
                L lE = p0.e(p0Var.n().f3071a, C1727u0.d(0, p0Var.n().f3071a.f86347b.length()));
                p0Var.f67660c.invoke(lE);
                long j10 = lE.f3072b;
                p0Var.f67679x = new W(j10);
                p0Var.f67678v = L.a(p0Var.f67678v, null, j10, 5);
                p0Var.h(true);
                return Unit.f62964a;
            case 14:
                int i12 = MilestoneFullScreenFragment.f48385c;
                MilestoneFullScreenFragment milestoneFullScreenFragment = (MilestoneFullScreenFragment) obj;
                Context context = milestoneFullScreenFragment.getContext();
                milestoneFullScreenFragment.showAlertDialog(new C4086a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new p(milestoneFullScreenFragment, 7)));
                return Unit.f62964a;
            default:
                return Float.valueOf(((InterfaceC6995q0) obj).a());
        }
    }
}
