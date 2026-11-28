package p792o7;

import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import p828q7.AbstractC21862f;
import p828q7.C21863g;

/* JADX INFO: renamed from: o7.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C21066I implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NewPlaylistPageController f68569a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f68570b;

    public /* synthetic */ C21066I(NewPlaylistPageController newPlaylistPageController, int i10) {
        this.f68569a = newPlaylistPageController;
        this.f68570b = i10;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        NewPlaylistPageController.buildModelsNewPlaylist$lambda$22$lambda$21(this.f68569a, this.f68570b, (C21863g) abstractC10469w, (AbstractC21862f.a) obj, i10);
    }
}
