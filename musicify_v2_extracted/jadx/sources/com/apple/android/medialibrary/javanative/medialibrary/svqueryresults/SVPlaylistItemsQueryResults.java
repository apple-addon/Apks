package com.apple.android.medialibrary.javanative.medialibrary.svqueryresults;

import com.apple.android.mediaservices.javanative.common.Int64Vector;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVMediaLibraryPlaylistItemsQueryResults.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class SVPlaylistItemsQueryResults {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVMediaLibraryPlaylistItemsQueryResults"})
    public static class SVPlaylistItemsQueryResultsNative extends Pointer {
        @ByVal
        public native Int64Vector.Int64VectorPtr getPlaylistItemPersistentIDs();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVMediaLibraryPlaylistItemsQueryResults>"})
    public static class SVPlaylistItemsQueryResultsSRef extends Pointer {
        @ByVal
        @Name({"std::dynamic_pointer_cast<SVMediaLibraryPlaylistItemsQueryResults>"})
        @Namespace("")
        private static native SVPlaylistItemsQueryResultsSRef castToPlaylistItemsQueryResults(@ByVal SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr);

        public static SVPlaylistItemsQueryResultsSRef create(SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr) {
            return castToPlaylistItemsQueryResults(sVMediaLibraryQueryResultsPtr);
        }

        public native SVPlaylistItemsQueryResultsNative get();
    }
}
