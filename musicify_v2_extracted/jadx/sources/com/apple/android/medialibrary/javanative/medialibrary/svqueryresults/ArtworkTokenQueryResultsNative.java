package com.apple.android.medialibrary.javanative.medialibrary.svqueryresults;

import com.apple.android.medialibrary.javanative.medialibrary.utils.SVArtworkInfoVector;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"ArtworkTokenQueryResults.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class ArtworkTokenQueryResultsNative {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"ArtworkTokenQueryResults"})
    public static class ArtworkTokenQueryResultsInstance extends Pointer {
        @ByVal
        public native Int64Vector.Int64VectorPtr getAlbumPids();

        @ByVal
        public native SVArtworkInfoVector.SVArtworkInfoVectorPtr getAllArtworkInfo();

        @ByVal
        public native SVArtworkInfoVector.SVArtworkInfoVectorPtr getArtworkInfoForPersistentID(@ByRef @Cast({"int64_t"}) @Const long j10);

        public native int numOfTokens();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<ArtworkTokenQueryResults>"})
    public static class ArtworkTokenQueryResultsPtr extends Pointer {
        public native ArtworkTokenQueryResultsInstance get();
    }
}
