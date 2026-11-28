package Nd;

import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.e0;
import com.apple.android.music.C3830n;
import com.apple.android.music.C3842o0;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Pd.b.a, e0, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f13403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13404b;

    public /* synthetic */ j(Object obj, Object obj2) {
        this.f13403a = obj;
        this.f13404b = obj2;
    }

    @Override // Pd.b.a
    public Object d() {
        ((l) this.f13403a).f13410c.E((Iterable) this.f13404b);
        return null;
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildBannerModel$lambda$36$lambda$34((LibraryMainContentEpoxyController) this.f13403a, (Q7.e) this.f13404b, (C3830n) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        SelectPlaylistPageController.buildModels$lambda$5$lambda$4((SelectPlaylistPageController) this.f13403a, (C3842o0) this.f13404b, (C3842o0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
