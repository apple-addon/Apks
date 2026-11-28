package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector;

/* JADX INFO: renamed from: com.apple.android.medialibrary.results.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10527n {

    /* JADX INFO: renamed from: a */
    public String f38426a;

    /* JADX INFO: renamed from: b */
    public SVQueryResultsNativeVector f38427b;

    /* JADX INFO: renamed from: a */
    public final AbstractC10525l m15171a(int i10) {
        SVQueryResultsNativeVector sVQueryResultsNativeVector = this.f38427b;
        if (sVQueryResultsNativeVector != null) {
            long j10 = i10;
            if (j10 < sVQueryResultsNativeVector.size()) {
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr = this.f38427b.get(j10);
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == AbstractC10525l.a.ITEMS.m15168a() || sVMediaLibraryQueryResultsPtr.get().resultsType() == AbstractC10525l.a.PLAYLIST_ITEMS.m15168a()) {
                    return C10522i.m15158o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == AbstractC10525l.a.ALBUMS.m15168a()) {
                    return C10514a.m15148o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == AbstractC10525l.a.ARTISTS.m15168a()) {
                    return C10515b.m15150o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == AbstractC10525l.a.PLAYLISTS.m15168a()) {
                    return C10524k.m15159o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == AbstractC10525l.a.GENRES.m15168a()) {
                    return C10520g.m15156o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == AbstractC10525l.a.COMPOSERS.m15168a()) {
                    return C10518e.m15154o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                if (sVMediaLibraryQueryResultsPtr.get().resultsType() == AbstractC10525l.a.COLLECTION.m15168a() || sVMediaLibraryQueryResultsPtr.get().resultsType() == AbstractC10525l.a.ENTITIES.m15168a()) {
                    return C10519f.m15155o(sVMediaLibraryQueryResultsPtr, false, "n");
                }
                sVMediaLibraryQueryResultsPtr.get().resultsType();
                return null;
            }
        }
        return null;
    }
}
