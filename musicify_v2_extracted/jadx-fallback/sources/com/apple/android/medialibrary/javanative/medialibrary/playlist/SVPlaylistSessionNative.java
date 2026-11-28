package com.apple.android.medialibrary.javanative.medialibrary.playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVPlaylistSession.hpp", "SVPlaylistEditSession.hpp", "SVPlaylistCreateSession.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVPlaylistSessionNative {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVPlaylistCreateSession"})
    public static class SVPlaylistCreateSession extends com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionNativeInstance {
        public SVPlaylistCreateSession() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public static native com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionSRef create(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"PersistentID"}) @org.bytedeco.javacpp.annotation.Const long r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVPlaylistEditSession"})
    public static class SVPlaylistEditSession extends com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionNativeInstance {
        public SVPlaylistEditSession() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public static native com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionSRef create(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"PersistentID"}) @org.bytedeco.javacpp.annotation.Const long r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public static native com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionSRef create(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"PersistentID"}) @org.bytedeco.javacpp.annotation.Const long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVPlaylistSession"})
    public static class SVPlaylistSessionNativeInstance extends org.bytedeco.javacpp.Pointer {
        public SVPlaylistSessionNativeInstance() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError addEntity(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr r2);

        public native void cancel();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef getItemAtIdx(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorPtr getItemsPersistentIDs();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.Data.DataPtr getPlaylistProperty(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVPlaylistSession::SVPlaylistPropertyType"}) @org.bytedeco.javacpp.annotation.Const int r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap.StringIntUnorderedMapPtr importItems(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtrVector r1);

        public native void init();

        public native boolean isPlaylistVisible();

        public native boolean isSaved();

        public native void makePlaylistVisible(boolean r1);

        public native long persistentID();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult.ChangeRequestResult save();

        public native int sessionType();

        public native void setChangedPids(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative r2);

        public native void setIdsToAdd(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const boolean r2);

        public native void setItemsToSave(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtrVector r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError setPlaylistProperty(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVPlaylistSession::SVPlaylistPropertyType"}) @org.bytedeco.javacpp.annotation.Const int r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.Data.DataPtr r2);

        public native void setSocialProfileID(@org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native boolean wasChanged();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVPlaylistSession>"})
    public static class SVPlaylistSessionSRef extends org.bytedeco.javacpp.Pointer {
        public SVPlaylistSessionSRef() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionNativeInstance get();
    }

    public SVPlaylistSessionNative() {
            r0 = this;
            r0.<init>()
            return
    }
}
