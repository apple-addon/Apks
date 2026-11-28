package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.PublishPlaylistCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y extends V<p434v6.e> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M6.d f7366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PublishPlaylistCallback f7367h;

    @Override // I6.V
    public final void u(p522zh.o<? super p434v6.e> oVar) {
        this.f7367h = new PublishPlaylistCallback(oVar, this.f7272d, this.f7271c);
        this.f7365f.get().publishPlaylist(this.f7366g.f12307a, this.f7367h);
        this.f7367h.deallocate();
        this.f7367h = null;
    }
}
