package p116F7;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.concerts.ConcertDetailsFragment;
import com.apple.android.music.concerts.ConcertDetailsViewModel;
import com.apple.android.music.data.emoji.p584db.EmojiDatabase_Impl;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.p586ui.modal.C15412a;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import java.util.HashMap;
import kotlin.Unit;
import la.C20292v0;
import p089E1.C0952L;
import p089E1.C0953M;
import p292Nj.C4130u0;
import p293O.C4196a1;
import p419U0.C6544d;
import p558b0.C9641U0;
import p803oi.InterfaceC21222a;
import p807p0.C21353p0;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25617r0;
import p985z1.C25664W;

/* JADX INFO: renamed from: F7.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1329l implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4018a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4019b;

    public /* synthetic */ C1329l(Object obj, int i10) {
        this.f4018a = i10;
        this.f4019b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f4019b;
        switch (this.f4018a) {
            case 0:
                return BaseCollectionViewModel.footerData_delegate$lambda$7((BaseCollectionViewModel) obj);
            case 1:
                return Boolean.valueOf(((C4196a1) obj).f14548H);
            case 2:
                return (C6544d) obj;
            case 3:
                return ((C9641U0) obj).m14004d();
            case 4:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                return ((PlaylistEditCoverFragment) obj).m15511x1().getFirstTrackArtwork().getValue();
            case 5:
                HashMap<String, String> map2 = PlaylistEditFragment.f40032e;
                return Integer.valueOf(((InterfaceC25617r0) obj).mo31950p());
            case 6:
                return EmojiDatabase_Impl._emojiDao$lambda$2((EmojiDatabase_Impl) obj);
            case 7:
                return ListenNowViewModel.mUserProfileResult_delegate$lambda$3((ListenNowViewModel) obj);
            case 8:
                int i10 = AccountSettingsSubscriptionFragment.f50647h;
                ((AccountSettingsSubscriptionFragment) obj).dismissAlertDialog();
                return Unit.f64582a;
            case 9:
                int i11 = SDKLinkedAppsSettingsFragment.f50851b;
                ((SDKLinkedAppsSettingsFragment) obj).m19004s1().setEditMode(true);
                return Unit.f64582a;
            case 10:
                C0953M.m1666g((SocialProfileFragment) obj).m6721f();
                return Unit.f64582a;
            case 11:
                ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) obj;
                return new ConcertDetailsViewModel.C12198b(concertDetailsFragment.f43931c, concertDetailsFragment.f43932d);
            case 12:
                InterfaceC21222a<Unit> interfaceC21222a = ((C20292v0) obj).f65839j;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            case 13:
                C21353p0 c21353p0 = (C21353p0) obj;
                C0952L c0952lM28111e = C21353p0.m28111e(c21353p0.m28121n().f3074a, C4130u0.m6260d(0, c21353p0.m28121n().f3074a.f88265b.length()));
                c21353p0.f69341c.invoke(c0952lM28111e);
                long j10 = c0952lM28111e.f3075b;
                c21353p0.f69362x = new C25664W(j10);
                c21353p0.f69360v = C0952L.m1660a(c21353p0.f69360v, null, j10, 5);
                c21353p0.m28115h(true);
                return Unit.f64582a;
            case 14:
                int i12 = MilestoneFullScreenFragment.f49743c;
                MilestoneFullScreenFragment milestoneFullScreenFragment = (MilestoneFullScreenFragment) obj;
                Context context = milestoneFullScreenFragment.getContext();
                milestoneFullScreenFragment.showAlertDialog(new C15412a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new C1333p(milestoneFullScreenFragment, 7)));
                return Unit.f64582a;
            default:
                return Float.valueOf(((InterfaceC25614q0) obj).mo31756a());
        }
    }
}
