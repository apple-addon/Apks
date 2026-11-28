package G4;

import C3.C1004w;
import I3.s0;
import J4.C1441o1;
import Z3.C2798f;
import android.view.MenuItem;
import android.view.View;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.e0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C3774m;
import com.apple.android.music.library.fragments.LibraryShowsDetailFragment;
import com.apple.android.music.profiles.ArtistEpoxyController;
import com.google.android.material.search.SearchView;
import p468x2.InterfaceC6773q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements D3.j.b, C1004w.a, Dh.e, uf.j.a, e0, InterfaceC6773q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4659b;

    public /* synthetic */ E(Object obj, int i10) {
        this.f4658a = i10;
        this.f4659b = obj;
    }

    @Override // uf.j.a
    public void a(MenuItem it) {
        kotlin.jvm.internal.l.g(it, "it");
        ((F7.p) this.f4659b).invoke();
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Object obj2 = this.f4659b;
        switch (this.f4658a) {
            case 3:
                com.apple.android.medialibrary.results.l svQueryResults = (com.apple.android.medialibrary.results.l) obj;
                kotlin.jvm.internal.l.g(svQueryResults, "svQueryResults");
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                svQueryResults.getItemCount();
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

    @Override // D3.j.b
    public void b(long j10, C3.K k10) {
        C2798f.a(j10, k10, ((F) this.f4659b).f4661b);
    }

    @Override // p468x2.InterfaceC6773q
    public V f(View view, V v9) {
        SearchView.e((SearchView) this.f4659b, v9);
        return v9;
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        ArtistEpoxyController.addAboutSection$lambda$22$lambda$20((ArtistEpoxyController) this.f4659b, (C3774m) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        z3.F.c cVar = (z3.F.c) obj;
        switch (this.f4658a) {
            case 1:
                cVar.onPlayerErrorChanged(((s0) this.f4659b).f7145f);
                break;
            default:
                cVar.onPlaylistMetadataChanged(((C1441o1.c) this.f4659b).f8863a.f8808m);
                break;
        }
    }
}
