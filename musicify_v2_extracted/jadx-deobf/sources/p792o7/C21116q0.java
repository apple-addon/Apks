package p792o7;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10589Q0;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;

/* JADX INFO: renamed from: o7.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C21116q0 implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistPageController f68690a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f68691b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f68692c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Playlist f68693d;

    public /* synthetic */ C21116q0(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, Playlist playlist) {
        this.f68690a = playlistPageController;
        this.f68691b = mediaEntity;
        this.f68692c = i10;
        this.f68693d = playlist;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        PlaylistPageController playlistPageController = this.f68690a;
        MediaEntity mediaEntity = this.f68691b;
        Playlist playlist = this.f68693d;
        PlaylistPageController.addFooterModel$lambda$118$lambda$117$lambda$116(playlistPageController, mediaEntity, this.f68692c, playlist, (C10589Q0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
