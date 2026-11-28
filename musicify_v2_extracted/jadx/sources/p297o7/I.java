package p297o7;

import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import p337q7.f;
import p337q7.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class I implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NewPlaylistPageController f66895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f66896b;

    public /* synthetic */ I(NewPlaylistPageController newPlaylistPageController, int i10) {
        this.f66895a = newPlaylistPageController;
        this.f66896b = i10;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        NewPlaylistPageController.buildModelsNewPlaylist$lambda$22$lambda$21(this.f66895a, this.f66896b, (g) abstractC3245w, (f.a) obj, i10);
    }
}
