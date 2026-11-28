package I3;

import C3.C1004w;
import J4.BinderC1495z1;
import J4.C1391e1;
import android.os.RemoteException;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C3774m;
import com.apple.android.music.library.fragments.LibraryShowsDetailFragment;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.profiles.ArtistEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements C1004w.a, C1391e1.c, Dh.e, PlayerTransitionImageView.a, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6988b;

    public /* synthetic */ J(Object obj, int i10) {
        this.f6987a = i10;
        this.f6988b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Object obj2 = this.f6988b;
        switch (this.f6987a) {
            case 2:
                com.apple.android.medialibrary.results.l svQueryResults = (com.apple.android.medialibrary.results.l) obj;
                kotlin.jvm.internal.l.g(svQueryResults, "svQueryResults");
                svQueryResults.getItemCount();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                ((AppleMusicApplication.d) obj2).a(svQueryResults);
                break;
            default:
                SwipeRefreshLayout swipeRefreshLayout = ((LibraryShowsDetailFragment.a) obj2).f43947a.f43940Q;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                break;
        }
    }

    @Override // J4.C1391e1.c
    public void e(J4.r rVar, int i10) throws RemoteException {
        C1391e1 c1391e1 = (C1391e1) this.f6988b;
        int iX0 = c1391e1.x0();
        BinderC1495z1 binderC1495z1 = c1391e1.f8499c;
        if (iX0 >= 6) {
            rVar.s3(binderC1495z1, i10);
        } else {
            rVar.y2(binderC1495z1, i10, 0.0f);
        }
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        ArtistEpoxyController.addAboutSection$lambda$22$lambda$21((ArtistEpoxyController) this.f6988b, (C3774m) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onPlayerError(((s0) this.f6988b).f7145f);
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.a
    public void run() {
        String str = PlayerLyricsViewFragment.f46527o1;
        ((PlayerLyricsViewFragment) this.f6988b).g1();
    }
}
