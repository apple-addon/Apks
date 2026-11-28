package p177I6;

import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistUpdateResult;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10523j;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Iterator;
import java.util.List;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;
import p342Q6.C4741c;

/* JADX INFO: renamed from: I6.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2285T extends AbstractC2287V<C10523j> {

    /* JADX INFO: renamed from: f */
    public Context f7341f;

    /* JADX INFO: renamed from: g */
    public SVMediaLibrary.SVMediaLibraryPtr f7342g;

    /* JADX INFO: renamed from: h */
    public List<C3651d> f7343h;

    /* JADX INFO: renamed from: i */
    public MediaLibrary.EnumC10502g f7344i;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C10523j> interfaceC25929o) {
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        Iterator<C3651d> it = this.f7343h.iterator();
        while (it.hasNext()) {
            itemInfoVectorNative.pushBack(it.next().f12459a);
        }
        SVPlaylistUpdateResult sVPlaylistUpdateResultUpdateSubscribedPlaylist = this.f7342g.get().updateSubscribedPlaylist(itemInfoVectorNative, this.f7344i.m15111a());
        C10523j c10523j = new C10523j(new SVMediaError(sVPlaylistUpdateResultUpdateSubscribedPlaylist.error().errorCode()), sVPlaylistUpdateResultUpdateSubscribedPlaylist.wasPlaylistUpdated());
        sVPlaylistUpdateResultUpdateSubscribedPlaylist.deallocate();
        C4741c.a.m7030a(this.f7341f);
        m1455r(interfaceC25929o, c10523j, null);
    }
}
