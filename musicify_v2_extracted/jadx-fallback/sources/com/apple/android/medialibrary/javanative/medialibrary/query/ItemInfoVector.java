package com.apple.android.medialibrary.javanative.medialibrary.query;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"ItemInfo.h"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class ItemInfoVector {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::vector<std::shared_ptr<ItemInfo>>"})
    public static class ItemInfoVectorNative extends org.bytedeco.javacpp.Pointer {
        public ItemInfoVectorNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public ItemInfoVectorNative(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public ItemInfoVectorNative(com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr... r1) {
                r0 = this;
                r0.<init>()
                r0.put(r1)
                return
        }

        private native void allocate();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator[]"})
        public native com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        @org.bytedeco.javacpp.annotation.Name({"empty"})
        public native boolean isEmpty();

        @org.bytedeco.javacpp.annotation.Name({"push_back"})
        public native void pushBack(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1);

        public com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative put(com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr... r4) {
                r3 = this;
                int r0 = r4.length
                r1 = 0
            L2:
                if (r1 >= r0) goto Lc
                r2 = r4[r1]
                r3.pushBack(r2)
                int r1 = r1 + 1
                goto L2
            Lc:
                return r3
        }

        public native long size();
    }

    public ItemInfoVector() {
            r0 = this;
            r0.<init>()
            return
    }
}
