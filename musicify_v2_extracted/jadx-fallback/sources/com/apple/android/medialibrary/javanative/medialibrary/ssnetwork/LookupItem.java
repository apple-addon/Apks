package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"LookupItem.h"}, link = {"mlcore"})
@org.bytedeco.javacpp.annotation.Namespace("mlcore")
public class LookupItem {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"LookupItem"})
    public static class LookupItemNative extends org.bytedeco.javacpp.Pointer {
        public LookupItemNative() {
                r0 = this;
                r0.<init>()
                return
        }

        public native void setCFValueForKey(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, com.apple.android.mediaservices.javanative.common.CFTypes.CFType r2);

        @org.bytedeco.javacpp.annotation.Name({"setValueForKey<double>"})
        public native void setValueForKeyDouble(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, double r2);

        @org.bytedeco.javacpp.annotation.Name({"setValueForKey<int>"})
        public native void setValueForKeyInt(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, int r2);

        @org.bytedeco.javacpp.annotation.Name({"setValueForKey<long>"})
        public native void setValueForKeyLong(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, long r2);

        @org.bytedeco.javacpp.annotation.Name({"setValueForKey<long long>"})
        public native void setValueForKeyLongLong(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, long r2);

        @org.bytedeco.javacpp.annotation.Name({"setValueForKey<std::string>"})
        public native void setValueForKeyString(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"valueForKey<double>"})
        public native double valueForKeyDouble(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"valueForKey<int>"})
        public native int valueForKeyInt(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"valueForKey<long>"})
        public native long valueForKeyLong(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"valueForKey<long long>"})
        public native long valueForKeyLongLong(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.Name({"valueForKey<std::string>"})
        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String valueForKeyString(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mlcore::LookupItem>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class LookupItemPtr extends org.bytedeco.javacpp.Pointer {
        public LookupItemPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<mlcore::LookupItem>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr create();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<mlcore::LookupItem>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr createWithCFDictionary(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryRPtr r0);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<mlcore::LookupItem>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr createWithJSONByteArray(@org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) byte[] r0, @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) int r1);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<mlcore::LookupItem>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr createWithJSONString(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0);

        public native com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemNative get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::vector<std::shared_ptr<mlcore::LookupItem>>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class LookupItemPtrVector extends org.bytedeco.javacpp.Pointer {
        public LookupItemPtrVector() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public LookupItemPtrVector(long r1) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1)
                return
        }

        public LookupItemPtrVector(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public LookupItemPtrVector(com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr... r3) {
                r2 = this;
                int r0 = r3.length
                long r0 = (long) r0
                r2.<init>(r0)
                r2.put(r3)
                return
        }

        private native void allocate();

        private native void allocate(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Index
        public native com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        public native com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtrVector put(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1, com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr r3);

        public com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtrVector put(com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr... r5) {
                r4 = this;
                long r0 = r4.size()
                int r2 = r5.length
                long r2 = (long) r2
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 >= 0) goto Lf
                int r0 = r5.length
                long r0 = (long) r0
                r4.resize(r0)
            Lf:
                r0 = 0
            L10:
                int r1 = r5.length
                if (r0 >= r1) goto L1c
                long r1 = (long) r0
                r3 = r5[r0]
                r4.put(r1, r3)
                int r0 = r0 + 1
                goto L10
            L1c:
                return r4
        }

        public native void resize(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        public native long size();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public LookupItem() {
            r0 = this;
            r0.<init>()
            return
    }
}
