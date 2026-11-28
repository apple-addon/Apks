package com.apple.android.medialibrary.javanative.medialibrary.query;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"ItemInfo.h"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVItemInfo {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"ItemInfo"})
    public static class SVItemInfoNative extends org.bytedeco.javacpp.Pointer implements java.io.Serializable {
        public SVItemInfoNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public static native com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr create(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"mlcore::EntityType"}) @org.bytedeco.javacpp.annotation.Const int r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"ItemInfo::ItemInfoIDType"}) @org.bytedeco.javacpp.annotation.Const int r1, long r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public static native com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr create(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"mlcore::EntityType"}) @org.bytedeco.javacpp.annotation.Const int r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"ItemInfo::ItemInfoIDType"}) @org.bytedeco.javacpp.annotation.Const int r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

        public native int entityType();

        public native int idType();

        public native long itemID();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String itemStoreCloudID();

        public native void seItemPositionInSourceContainer(int r1);

        public native void setContainerContentType(int r1);

        public native void setFilterByEntities(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r1);

        public native void setFromCollectionLibrary(boolean r1);

        public native void setFromHiddenEntity(boolean r1);

        public native void setFromRemoveAll(boolean r1);

        public native void setLikeState(int r1);

        public native void setLikeStateDateModified(long r1);

        public native void setPinAction(int r1);

        public native void setPinEditMode(boolean r1);

        public native void setPinNewPosition(int r1);

        public native void setPinOperation(int r1);

        public native void setSourceContainerID(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native void setStoreID(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native void setTrackCount(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<ItemInfo>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVItemInfoNativePtr extends org.bytedeco.javacpp.Pointer implements java.io.Serializable {
        public SVItemInfoNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNative get();
    }

    public SVItemInfo() {
            r0 = this;
            r0.<init>()
            return
    }
}
