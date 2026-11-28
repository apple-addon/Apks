package p298O4;

import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.concerts.ArtistConcertRoomFragment;
import com.apple.android.music.concerts.ArtistConcertRoomViewModel;
import com.apple.android.music.data.emoji.p584db.EmojiDatabase_Impl;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import kotlin.Unit;
import la.C20292v0;
import p282N8.InterfaceC3945q;
import p418U.C6509L;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;
import p807p0.C21353p0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: O4.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4388u implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14917a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14918b;

    public /* synthetic */ C4388u(Object obj, int i10) {
        this.f14917a = i10;
        this.f14918b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        DrawerLayout drawerLayoutM15794f1;
        Object obj = this.f14918b;
        switch (this.f14917a) {
            case 0:
                C4390w c4390w = (C4390w) obj;
                c4390w.getClass();
                return new C4354K(c4390w.f14922a, c4390w.f14923b.f17121s);
            case 1:
                ((InterfaceC25623t0) obj).setValue(Boolean.FALSE);
                return Unit.f64582a;
            case 2:
                ActivityC9033t activity = ((MusicContentFragment) obj).getActivity();
                MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
                if (mainActivity != null && (drawerLayoutM15794f1 = mainActivity.m15794f1()) != null) {
                    drawerLayoutM15794f1.m12103n();
                }
                return Unit.f64582a;
            case 3:
                return EmojiDatabase_Impl._emojiSubGroupDao$lambda$1((EmojiDatabase_Impl) obj);
            case 4:
                return Boolean.valueOf(LibraryTabbedContentFragment.m16633s1((LibraryTabbedContentFragment) obj));
            case 5:
                int i10 = SocialProfileFragment.f51437g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                AbstractC7972f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                socialProfileFragment.m19143u1();
                return Unit.f64582a;
            case 6:
                return SocialProfileRoomViewModel.toRoomPerson$lambda$4((String) obj);
            case 7:
                return new ArtistConcertRoomViewModel.C12187b(((ArtistConcertRoomFragment) obj).f43909c);
            case 8:
                C13332c.m16937h((InterfaceC3945q) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DISMISS, "Close", null, null, null, null, null, null, 1008);
                return Unit.f64582a;
            case 9:
                InterfaceC21222a<Unit> interfaceC21222a = ((C20292v0) obj).f65838i;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            case 10:
                return Boolean.valueOf(!((C21353p0) obj).f69338C);
            case 11:
                int i11 = MilestoneFullScreenFragment.f49743c;
                MilestoneFullScreenFragment milestoneFullScreenFragment = (MilestoneFullScreenFragment) obj;
                milestoneFullScreenFragment.dismissAlertDialog();
                ((ReplayShareViewModel) milestoneFullScreenFragment.f49745b.getValue()).cancelDownloading();
                return Unit.f64582a;
            default:
                return Integer.valueOf(((C6509L) obj).m8759j().mo8801k());
        }
    }
}
