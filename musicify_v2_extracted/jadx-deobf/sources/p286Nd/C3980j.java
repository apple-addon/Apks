package p286Nd;

import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.music.C13379n;
import com.apple.android.music.C13438o0;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import p328Pd.InterfaceC4612b;
import p343Q7.C4746e;

/* JADX INFO: renamed from: Nd.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3980j implements InterfaceC4612b.a, InterfaceC10419e0, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f13573a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13574b;

    public /* synthetic */ C3980j(Object obj, Object obj2) {
        this.f13573a = obj;
        this.f13574b = obj2;
    }

    @Override // p328Pd.InterfaceC4612b.a
    /* JADX INFO: renamed from: d */
    public Object mo4207d() {
        ((C3982l) this.f13573a).f13580c.mo6807E((Iterable) this.f13574b);
        return null;
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildBannerModel$lambda$36$lambda$34((LibraryMainContentEpoxyController) this.f13573a, (C4746e) this.f13574b, (C13379n) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        SelectPlaylistPageController.buildModels$lambda$5$lambda$4((SelectPlaylistPageController) this.f13573a, (C13438o0) this.f13574b, (C13438o0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
