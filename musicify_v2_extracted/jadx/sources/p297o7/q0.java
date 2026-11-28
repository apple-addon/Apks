package p297o7;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.Q0;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q0 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistPageController f67016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f67017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f67018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Playlist f67019d;

    public /* synthetic */ q0(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, Playlist playlist) {
        this.f67016a = playlistPageController;
        this.f67017b = mediaEntity;
        this.f67018c = i10;
        this.f67019d = playlist;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        PlaylistPageController playlistPageController = this.f67016a;
        MediaEntity mediaEntity = this.f67017b;
        Playlist playlist = this.f67019d;
        PlaylistPageController.addFooterModel$lambda$118$lambda$117$lambda$116(playlistPageController, mediaEntity, this.f67018c, playlist, (Q0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
