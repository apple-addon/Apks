package com.apple.android.medialibrary.javanative.medialibrary.svqueryresults;

import com.apple.android.medialibrary.javanative.medialibrary.query.SectionVector;
import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVMediaLibraryQueryResults.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class SVQueryResultsNative {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVMediaLibraryQueryResults"})
    public static class SVMediaLibraryQueryResults extends Pointer {
        public native int cloudRevision();

        public native int downloadRevision();

        public native long get64BitNumericProperty(int i10);

        public native boolean getBooleanProperty(int i10);

        @ByRef
        @Const
        public native SVEntityNative.SVEntitySRef getItemAtIdx(@ByRef @Const int i10);

        @ByVal
        public native Int64Vector.Int64VectorPtr getItemsPersistentIDs();

        @ByVal
        public native Int64Vector.Int64VectorPtr getItemsSubscriptionStoreIDs();

        @ByVal
        public native Int64Vector.Int64VectorPtr getItemsWeights();

        @ByRef
        @Const
        public native SectionVector.SectionVectorNative getSections();

        public native int getWeightAtIdx(int i10);

        @ByRef
        @Const
        public native int indexAtPersistentID(@ByRef @Const long j10);

        @ByRef
        @Const
        public native int indexAtPlaylistItemPersistentID(@ByRef @Const long j10);

        public native int numOfItems();

        public native int resultsType();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVMediaLibraryQueryResults>"})
    public static class SVMediaLibraryQueryResultsPtr extends Pointer {
        public native SVMediaLibraryQueryResults get();
    }
}
