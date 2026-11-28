package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import P6.a;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.results.b;
import com.apple.android.medialibrary.results.e;
import com.apple.android.medialibrary.results.g;
import com.apple.android.medialibrary.results.i;
import com.apple.android.medialibrary.results.l;
import java.lang.ref.WeakReference;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class SearchSessionCallback extends FunctionPointer {
    private static final String TAG = "SearchSessionCallback";
    private WeakReference<k<? super a>> weakSubscriber;

    public SearchSessionCallback(k<? super a> kVar) {
        allocate();
        this.weakSubscriber = new WeakReference<>(kVar);
    }

    private native void allocate();

    public void call(@ByRef @Const int i10, @ByVal SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, boolean z10) {
        l lVarO;
        String str = TAG;
        k<? super a> kVar = this.weakSubscriber.get();
        if (kVar != null) {
            int iResultsType = sVMediaLibraryQueryResultsPtr.get().resultsType();
            if (iResultsType == l.a.ITEMS.a()) {
                lVarO = i.o(sVMediaLibraryQueryResultsPtr, false, str);
            } else if (iResultsType == l.a.ALBUMS.a()) {
                lVarO = com.apple.android.medialibrary.results.a.o(sVMediaLibraryQueryResultsPtr, false, str);
            } else if (iResultsType == l.a.ARTISTS.a() || iResultsType == l.a.ITEM_ARTIST.a()) {
                lVarO = b.o(sVMediaLibraryQueryResultsPtr, false, str);
            } else if (iResultsType == l.a.PLAYLISTS.a()) {
                lVarO = com.apple.android.medialibrary.results.k.o(sVMediaLibraryQueryResultsPtr, false, str);
            } else if (iResultsType == l.a.GENRES.a()) {
                lVarO = g.o(sVMediaLibraryQueryResultsPtr, false, str);
            } else {
                lVarO = iResultsType == l.a.COMPOSERS.a() ? e.o(sVMediaLibraryQueryResultsPtr, false, str) : null;
            }
            a aVar = new a();
            aVar.f15311a = lVarO;
            kVar.c(aVar);
        }
    }
}
