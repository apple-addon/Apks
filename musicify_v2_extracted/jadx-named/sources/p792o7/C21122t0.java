package p792o7;

import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10606Z0;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: o7.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C21122t0 implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f68712a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SelectPlaylistPageController f68713b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MutableLiveData f68714c;

    public /* synthetic */ C21122t0(MediaEntity mediaEntity, SelectPlaylistPageController selectPlaylistPageController, MutableLiveData mutableLiveData) {
        this.f68712a = mediaEntity;
        this.f68713b = selectPlaylistPageController;
        this.f68714c = mutableLiveData;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        SelectPlaylistPageController.buildPlaylist$lambda$14$lambda$13(this.f68712a, this.f68713b, this.f68714c, (C10606Z0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
