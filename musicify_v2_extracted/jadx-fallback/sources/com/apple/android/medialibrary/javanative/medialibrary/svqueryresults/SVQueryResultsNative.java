package com.apple.android.medialibrary.javanative.medialibrary.svqueryresults;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVMediaLibraryQueryResults.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVQueryResultsNative {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVMediaLibraryQueryResults"})
    public static class SVMediaLibraryQueryResults extends org.bytedeco.javacpp.Pointer {
        public SVMediaLibraryQueryResults() {
                r0 = this;
                r0.<init>()
                return
        }

        public native int cloudRevision();

        public native int downloadRevision();

        public native long get64BitNumericProperty(int r1);

        public native boolean getBooleanProperty(int r1);

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef getItemAtIdx(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorPtr getItemsPersistentIDs();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorPtr getItemsSubscriptionStoreIDs();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorPtr getItemsWeights();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.medialibrary.javanative.medialibrary.query.SectionVector.SectionVectorNative getSections();

        public native int getWeightAtIdx(int r1);

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        public native int indexAtPersistentID(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r1);

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        public native int indexAtPlaylistItemPersistentID(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r1);

        public native int numOfItems();

        public native int resultsType();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVMediaLibraryQueryResults>"})
    public static class SVMediaLibraryQueryResultsPtr extends org.bytedeco.javacpp.Pointer {
        public SVMediaLibraryQueryResultsPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResults get();
    }

    public SVQueryResultsNative() {
            r0 = this;
            r0.<init>()
            return
    }
}
