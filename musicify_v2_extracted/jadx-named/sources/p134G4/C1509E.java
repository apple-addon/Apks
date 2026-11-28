package p134G4;

import android.view.MenuItem;
import android.view.View;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C13212m;
import com.apple.android.music.library.fragments.LibraryShowsDetailFragment;
import com.apple.android.music.profiles.ArtistEpoxyController;
import com.google.android.material.search.SearchView;
import kotlin.jvm.internal.C19981l;
import p047C3.C0497K;
import p047C3.C0549w;
import p069D3.C0782j;
import p083Dh.InterfaceC0873e;
import p116F7.C1333p;
import p174I3.C2243s0;
import p196J4.C2754o1;
import p521Z3.C8192f;
import p900uf.AbstractC23524j;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: G4.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1509E implements C0782j.b, C0549w.a, InterfaceC0873e, AbstractC23524j.a, InterfaceC10419e0, InterfaceC24895q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4679a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4680b;

    public /* synthetic */ C1509E(Object obj, int i10) {
        this.f4679a = i10;
        this.f4680b = obj;
    }

    @Override // p900uf.AbstractC23524j.a
    /* JADX INFO: renamed from: a */
    public void mo2604a(MenuItem it) {
        C19981l.m26525g(it, "it");
        ((C1333p) this.f4680b).invoke();
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Object obj2 = this.f4680b;
        switch (this.f4679a) {
            case 3:
                AbstractC10525l svQueryResults = (AbstractC10525l) obj;
                C19981l.m26525g(svQueryResults, "svQueryResults");
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                svQueryResults.getItemCount();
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

    @Override // p069D3.C0782j.b
    /* JADX INFO: renamed from: b */
    public void mo828b(long j10, C0497K c0497k) {
        C8192f.m10721a(j10, c0497k, ((C1510F) this.f4680b).f4682b);
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public C24877V mo223f(View view, C24877V c24877v) {
        SearchView.m22453e((SearchView) this.f4680b, c24877v);
        return c24877v;
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        ArtistEpoxyController.addAboutSection$lambda$22$lambda$20((ArtistEpoxyController) this.f4680b, (C13212m) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f4679a) {
            case 1:
                cVar.onPlayerErrorChanged(((C2243s0) this.f4680b).f7217f);
                break;
            default:
                cVar.onPlaylistMetadataChanged(((C2754o1.c) this.f4680b).f8969a.f8911m);
                break;
        }
    }
}
