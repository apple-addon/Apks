package com.apple.android.medialibrary.javanative.medialibrary.svqueryresults;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"ArtworkTokenQueryResults.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class ArtworkTokenQueryResultsNative {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"ArtworkTokenQueryResults"})
    public static class ArtworkTokenQueryResultsInstance extends org.bytedeco.javacpp.Pointer {
        public ArtworkTokenQueryResultsInstance() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorPtr getAlbumPids();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.utils.SVArtworkInfoVector.SVArtworkInfoVectorPtr getAllArtworkInfo();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.utils.SVArtworkInfoVector.SVArtworkInfoVectorPtr getArtworkInfoForPersistentID(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"int64_t"}) @org.bytedeco.javacpp.annotation.Const long r1);

        public native int numOfTokens();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<ArtworkTokenQueryResults>"})
    public static class ArtworkTokenQueryResultsPtr extends org.bytedeco.javacpp.Pointer {
        public ArtworkTokenQueryResultsPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.ArtworkTokenQueryResultsNative.ArtworkTokenQueryResultsInstance get();
    }

    public ArtworkTokenQueryResultsNative() {
            r0 = this;
            r0.<init>()
            return
    }
}
