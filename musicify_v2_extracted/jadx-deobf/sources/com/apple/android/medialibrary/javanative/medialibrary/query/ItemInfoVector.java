package com.apple.android.medialibrary.javanative.medialibrary.query;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"ItemInfo.h"}, link = {"androidappmusic"})
@Namespace("")
public class ItemInfoVector {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::vector<std::shared_ptr<ItemInfo>>"})
    public static class ItemInfoVectorNative extends Pointer {
        public ItemInfoVectorNative(SVItemInfo.SVItemInfoNativePtr... sVItemInfoNativePtrArr) {
            this();
            put(sVItemInfoNativePtrArr);
        }

        private native void allocate();

        @ByRef
        @Name({"operator[]"})
        public native SVItemInfo.SVItemInfoNativePtr get(@Cast({"size_t"}) long j10);

        @Name({"empty"})
        public native boolean isEmpty();

        @Name({"push_back"})
        public native void pushBack(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr);

        public ItemInfoVectorNative put(SVItemInfo.SVItemInfoNativePtr... sVItemInfoNativePtrArr) {
            for (SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr : sVItemInfoNativePtrArr) {
                pushBack(sVItemInfoNativePtr);
            }
            return this;
        }

        public native long size();

        public ItemInfoVectorNative() {
            allocate();
        }

        public ItemInfoVectorNative(Pointer pointer) {
            super(pointer);
        }
    }
}
