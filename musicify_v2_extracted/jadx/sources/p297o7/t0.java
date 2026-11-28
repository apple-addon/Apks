package p297o7;

import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.Z0;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t0 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f67038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectPlaylistPageController f67039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MutableLiveData f67040c;

    public /* synthetic */ t0(MediaEntity mediaEntity, SelectPlaylistPageController selectPlaylistPageController, MutableLiveData mutableLiveData) {
        this.f67038a = mediaEntity;
        this.f67039b = selectPlaylistPageController;
        this.f67040c = mutableLiveData;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        SelectPlaylistPageController.buildPlaylist$lambda$14$lambda$13(this.f67038a, this.f67039b, this.f67040c, (Z0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
