package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2289b extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7352f;

    /* JADX INFO: renamed from: g */
    public C3651d f7353g;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        MediaErr.MediaError mediaErrorAddItemToHistoryPlaylist = this.f7352f.get().addItemToHistoryPlaylist(this.f7353g.f12459a);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddItemToHistoryPlaylist.errorCode());
        mediaErrorAddItemToHistoryPlaylist.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
