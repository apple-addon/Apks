package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: renamed from: I6.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1306b extends V<SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M6.d f7278g;

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        MediaErr.MediaError mediaErrorAddItemToHistoryPlaylist = this.f7277f.get().addItemToHistoryPlaylist(this.f7278g.f12307a);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddItemToHistoryPlaylist.errorCode());
        mediaErrorAddItemToHistoryPlaylist.deallocate();
        r(oVar, sVMediaError, null);
    }
}
