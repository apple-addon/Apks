package O4;

import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.concerts.ArtistConcertRoomFragment;
import com.apple.android.music.concerts.ArtistConcertRoomViewModel;
import com.apple.android.music.data.emoji.db.EmojiDatabase_Impl;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import kotlin.Unit;
import p242la.C5382v0;
import p311p0.p0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: O4.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1810u implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14730b;

    public /* synthetic */ C1810u(Object obj, int i10) {
        this.f14729a = i10;
        this.f14730b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        DrawerLayout drawerLayoutF1;
        Object obj = this.f14730b;
        switch (this.f14729a) {
            case 0:
                C1812w c1812w = (C1812w) obj;
                c1812w.getClass();
                return new K(c1812w.f14734a, c1812w.f14735b.f16906s);
            case 1:
                ((InterfaceC7000t0) obj).setValue(Boolean.FALSE);
                return Unit.f62964a;
            case 2:
                ActivityC2871t activity = ((MusicContentFragment) obj).getActivity();
                MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
                if (mainActivity != null && (drawerLayoutF1 = mainActivity.f1()) != null) {
                    drawerLayoutF1.n();
                }
                return Unit.f62964a;
            case 3:
                return EmojiDatabase_Impl._emojiSubGroupDao$lambda$1((EmojiDatabase_Impl) obj);
            case 4:
                return Boolean.valueOf(LibraryTabbedContentFragment.s1((LibraryTabbedContentFragment) obj));
            case 5:
                int i10 = SocialProfileFragment.f50066g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                Yb.f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                socialProfileFragment.u1();
                return Unit.f62964a;
            case 6:
                return SocialProfileRoomViewModel.toRoomPerson$lambda$4((String) obj);
            case 7:
                return new ArtistConcertRoomViewModel.b(((ArtistConcertRoomFragment) obj).f42702c);
            case 8:
                com.apple.android.music.metrics.c.h((N8.q) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DISMISS, "Close", null, null, null, null, null, null, 1008);
                return Unit.f62964a;
            case 9:
                p308oi.a<Unit> aVar = ((C5382v0) obj).f64200i;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
            case 10:
                return Boolean.valueOf(!((p0) obj).f67657C);
            case 11:
                int i11 = MilestoneFullScreenFragment.f48385c;
                MilestoneFullScreenFragment milestoneFullScreenFragment = (MilestoneFullScreenFragment) obj;
                milestoneFullScreenFragment.dismissAlertDialog();
                ((ReplayShareViewModel) milestoneFullScreenFragment.f48387b.getValue()).cancelDownloading();
                return Unit.f62964a;
            default:
                return Integer.valueOf(((U.L) obj).j().k());
        }
    }
}
