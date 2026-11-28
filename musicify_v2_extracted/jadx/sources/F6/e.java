package F6;

import I6.C1306b;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends n<com.apple.android.medialibrary.results.l> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f3920g = C1306b.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f3921f;

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.results.l> oVar) {
        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromHistoryPlaylist = this.f3921f.get().queryItemsFromHistoryPlaylist();
        sVMediaLibraryQueryResultsPtrQueryItemsFromHistoryPlaylist.get().numOfItems();
        com.apple.android.medialibrary.results.i iVarO = com.apple.android.medialibrary.results.i.o(sVMediaLibraryQueryResultsPtrQueryItemsFromHistoryPlaylist, false, Thread.currentThread().getName());
        r(oVar, iVarO, new d(iVarO, 0));
    }
}
