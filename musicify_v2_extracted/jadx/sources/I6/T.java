package I6;

import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistUpdateResult;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends V<com.apple.android.medialibrary.results.j> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f7266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<M6.d> f7268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaLibrary.g f7269i;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.j> oVar) {
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        Iterator<M6.d> it = this.f7268h.iterator();
        while (it.hasNext()) {
            itemInfoVectorNative.pushBack(it.next().f12307a);
        }
        SVPlaylistUpdateResult sVPlaylistUpdateResultUpdateSubscribedPlaylist = this.f7267g.get().updateSubscribedPlaylist(itemInfoVectorNative, this.f7269i.a());
        com.apple.android.medialibrary.results.j jVar = new com.apple.android.medialibrary.results.j(new SVMediaError(sVPlaylistUpdateResultUpdateSubscribedPlaylist.error().errorCode()), sVPlaylistUpdateResultUpdateSubscribedPlaylist.wasPlaylistUpdated());
        sVPlaylistUpdateResultUpdateSubscribedPlaylist.deallocate();
        Q6.c.a.a(this.f7266f);
        r(oVar, jVar, null);
    }
}
