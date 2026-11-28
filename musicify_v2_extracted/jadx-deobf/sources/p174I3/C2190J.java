package p174I3;

import android.os.RemoteException;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C13212m;
import com.apple.android.music.library.fragments.LibraryShowsDetailFragment;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.profiles.ArtistEpoxyController;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p196J4.BinderC2820z1;
import p196J4.C2694e1;
import p196J4.InterfaceC2770r;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2190J implements C0549w.a, C2694e1.c, InterfaceC0873e, PlayerTransitionImageView.InterfaceC13619a, InterfaceC10427i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7055a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7056b;

    public /* synthetic */ C2190J(Object obj, int i10) {
        this.f7055a = i10;
        this.f7056b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Object obj2 = this.f7056b;
        switch (this.f7055a) {
            case 2:
                AbstractC10525l svQueryResults = (AbstractC10525l) obj;
                C19981l.m26525g(svQueryResults, "svQueryResults");
                svQueryResults.getItemCount();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                ((AppleMusicApplication.C10544d) obj2).mo15198a(svQueryResults);
                break;
            default:
                SwipeRefreshLayout swipeRefreshLayout = ((LibraryShowsDetailFragment.C12722a) obj2).f45173a.f45166Q;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                break;
        }
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        C2694e1 c2694e1 = (C2694e1) this.f7056b;
        int iM4354x0 = c2694e1.m4354x0();
        BinderC2820z1 binderC2820z1 = c2694e1.f8594c;
        if (iM4354x0 >= 6) {
            interfaceC2770r.mo4444s3(binderC2820z1, i10);
        } else {
            interfaceC2770r.mo4450y2(binderC2820z1, i10, 0.0f);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        ArtistEpoxyController.addAboutSection$lambda$22$lambda$21((ArtistEpoxyController) this.f7056b, (C13212m) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onPlayerError(((C2243s0) this.f7056b).f7217f);
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.InterfaceC13619a
    public void run() {
        String str = PlayerLyricsViewFragment.f47798o1;
        ((PlayerLyricsViewFragment) this.f7056b).m17445g1();
    }
}
