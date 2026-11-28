package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SVQueryResultsNativeVector f37832b;

    public final l a(int i10) {
        SVQueryResultsNativeVector sVQueryResultsNativeVector = this.f37832b;
        if (sVQueryResultsNativeVector != null) {
            long j10 = i10;
            if (j10 < sVQueryResultsNativeVector.size()) {
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr = this.f37832b.get(j10);
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == l.a.ITEMS.a() || sVMediaLibraryQueryResultsPtr.get().resultsType() == l.a.PLAYLIST_ITEMS.a()) {
                    return i.o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == l.a.ALBUMS.a()) {
                    return a.o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == l.a.ARTISTS.a()) {
                    return b.o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == l.a.PLAYLISTS.a()) {
                    return k.o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == l.a.GENRES.a()) {
                    return g.o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == l.a.COMPOSERS.a()) {
                    return e.o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == l.a.COLLECTION.a() || sVMediaLibraryQueryResultsPtr.get().resultsType() == l.a.ENTITIES.a()) {
                    return f.o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                sVMediaLibraryQueryResultsPtr.get().resultsType();
                return null;
            }
        }
        return null;
    }
}
