package com.apple.android.medialibrary.javanative.medialibrary.query;

import java.io.Serializable;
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
@Platform(include = {"ItemInfo.h"}, link = {"androidappmusic"})
@Namespace("")
public class SVItemInfo {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"ItemInfo"})
    public static class SVItemInfoNative extends Pointer implements Serializable {
        @ByVal
        public static native SVItemInfoNativePtr create(@ByRef @Cast({"mlcore::EntityType"}) @Const int i10, @ByRef @Cast({"ItemInfo::ItemInfoIDType"}) @Const int i11, long j10);

        @ByVal
        public static native SVItemInfoNativePtr create(@ByRef @Cast({"mlcore::EntityType"}) @Const int i10, @ByRef @Cast({"ItemInfo::ItemInfoIDType"}) @Const int i11, @StdString String str);

        public native int entityType();

        public native int idType();

        public native long itemID();

        @StdString
        public native String itemStoreCloudID();

        public native void seItemPositionInSourceContainer(int i10);

        public native void setContainerContentType(int i10);

        public native void setFilterByEntities(@ByVal @Const ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative);

        public native void setFromCollectionLibrary(boolean z10);

        public native void setFromHiddenEntity(boolean z10);

        public native void setFromRemoveAll(boolean z10);

        public native void setLikeState(int i10);

        public native void setLikeStateDateModified(long j10);

        public native void setPinAction(int i10);

        public native void setPinEditMode(boolean z10);

        public native void setPinNewPosition(int i10);

        public native void setPinOperation(int i10);

        public native void setSourceContainerID(@StdString String str);

        public native void setStoreID(@StdString String str);

        public native void setTrackCount(int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<ItemInfo>"})
    @Namespace("")
    public static class SVItemInfoNativePtr extends Pointer implements Serializable {
        public native SVItemInfoNative get();
    }
}
