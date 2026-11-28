package com.apple.android.medialibrary.javanative.medialibrary.svqueryresults;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVMediaLibraryPlaylistItemsQueryResults.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVPlaylistItemsQueryResults {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVMediaLibraryPlaylistItemsQueryResults"})
    public static class SVPlaylistItemsQueryResultsNative extends org.bytedeco.javacpp.Pointer {
        public SVPlaylistItemsQueryResultsNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorPtr getPlaylistItemPersistentIDs();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVMediaLibraryPlaylistItemsQueryResults>"})
    public static class SVPlaylistItemsQueryResultsSRef extends org.bytedeco.javacpp.Pointer {
        public SVPlaylistItemsQueryResultsSRef() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::dynamic_pointer_cast<SVMediaLibraryPlaylistItemsQueryResults>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef castToPlaylistItemsQueryResults(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr r0);

        public static com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef create(com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr r0) {
                com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsSRef r0 = castToPlaylistItemsQueryResults(r0)
                return r0
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsNative get();
    }

    public SVPlaylistItemsQueryResults() {
            r0 = this;
            r0.<init>()
            return
    }
}
