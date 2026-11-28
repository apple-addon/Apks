package com.apple.android.medialibrary.javanative.medialibrary.playlist;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVPlaylistSession.hpp", "SVPlaylistEditSession.hpp", "SVPlaylistCreateSession.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class SVPlaylistSessionNative {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVPlaylistCreateSession"})
    public static class SVPlaylistCreateSession extends SVPlaylistSessionNativeInstance {
        @ByVal
        public static native SVPlaylistSessionSRef create(@ByVal SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, @ByRef @Cast({"PersistentID"}) @Const long j10, @ByRef @Const boolean z10);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVPlaylistEditSession"})
    public static class SVPlaylistEditSession extends SVPlaylistSessionNativeInstance {
        @ByVal
        public static native SVPlaylistSessionSRef create(@ByVal SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, @ByRef @Cast({"PersistentID"}) @Const long j10);

        @ByVal
        public static native SVPlaylistSessionSRef create(@ByVal SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, @ByRef @Cast({"PersistentID"}) @Const long j10, @ByVal SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef sVPlaylistItemsQueryResultsSRef);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVPlaylistSession"})
    public static class SVPlaylistSessionNativeInstance extends Pointer {
        @ByVal
        public native MediaErr.MediaError addEntity(@ByVal SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const LookupItem.LookupItemPtr lookupItemPtr);

        public native void cancel();

        @ByVal
        public native SVEntityNative.SVEntitySRef getItemAtIdx(@ByRef @Const int i10);

        @ByVal
        public native Int64Vector.Int64VectorPtr getItemsPersistentIDs();

        @ByVal
        public native Data.DataPtr getPlaylistProperty(@ByRef @Cast({"SVPlaylistSession::SVPlaylistPropertyType"}) @Const int i10);

        @ByVal
        public native StringIntUnorderedMap.StringIntUnorderedMapPtr importItems(@ByRef @Const LookupItem.LookupItemPtrVector lookupItemPtrVector);

        public native void init();

        public native boolean isPlaylistVisible();

        public native boolean isSaved();

        public native void makePlaylistVisible(boolean z10);

        public native long persistentID();

        @ByVal
        public native MediaChangeRequestResult.ChangeRequestResult save();

        public native int sessionType();

        public native void setChangedPids(@ByVal @Const Int64Vector.Int64VectorNative int64VectorNative, @ByVal @Const Int64Vector.Int64VectorNative int64VectorNative2);

        public native void setIdsToAdd(@ByVal @Const Int64Vector.Int64VectorNative int64VectorNative, @ByVal @Const boolean z10);

        public native void setItemsToSave(@ByRef @Const LookupItem.LookupItemPtrVector lookupItemPtrVector);

        @ByVal
        public native MediaErr.MediaError setPlaylistProperty(@ByRef @Cast({"SVPlaylistSession::SVPlaylistPropertyType"}) @Const int i10, @ByRef @Const Data.DataPtr dataPtr);

        public native void setSocialProfileID(@Const @StdString String str);

        public native boolean wasChanged();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVPlaylistSession>"})
    public static class SVPlaylistSessionSRef extends Pointer {
        public native SVPlaylistSessionNativeInstance get();
    }
}
