package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

import com.apple.android.mediaservices.javanative.common.CFTypes;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Index;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"LookupItem.h"}, link = {"mlcore"})
@Namespace("mlcore")
public class LookupItem {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"LookupItem"})
    public static class LookupItemNative extends Pointer {
        public native void setCFValueForKey(@StdString String str, CFTypes.CFType cFType);

        @Name({"setValueForKey<double>"})
        public native void setValueForKeyDouble(@StdString String str, double d10);

        @Name({"setValueForKey<int>"})
        public native void setValueForKeyInt(@StdString String str, int i10);

        @Name({"setValueForKey<long>"})
        public native void setValueForKeyLong(@StdString String str, long j10);

        @Name({"setValueForKey<long long>"})
        public native void setValueForKeyLongLong(@StdString String str, long j10);

        @Name({"setValueForKey<std::string>"})
        public native void setValueForKeyString(@StdString String str, @StdString String str2);

        @Const
        @Name({"valueForKey<double>"})
        public native double valueForKeyDouble(@StdString String str);

        @Const
        @Name({"valueForKey<int>"})
        public native int valueForKeyInt(@StdString String str);

        @Const
        @Name({"valueForKey<long>"})
        public native long valueForKeyLong(@StdString String str);

        @Const
        @Name({"valueForKey<long long>"})
        public native long valueForKeyLongLong(@StdString String str);

        @Name({"valueForKey<std::string>"})
        @StdString
        public native String valueForKeyString(@StdString String str);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mlcore::LookupItem>"})
    @Namespace("")
    public static class LookupItemPtr extends Pointer {
        @ByVal
        @Name({"std::make_shared<mlcore::LookupItem>"})
        @Namespace("")
        public static native LookupItemPtr create();

        @ByVal
        @Name({"std::make_shared<mlcore::LookupItem>"})
        @Namespace("")
        public static native LookupItemPtr createWithCFDictionary(@ByVal CFTypes.CFDictionaryRPtr cFDictionaryRPtr);

        @ByVal
        @Name({"std::make_shared<mlcore::LookupItem>"})
        @Namespace("")
        public static native LookupItemPtr createWithJSONByteArray(@Cast({"const uint8_t*"}) byte[] bArr, @Cast({"uint32_t"}) int i10);

        @ByVal
        @Name({"std::make_shared<mlcore::LookupItem>"})
        @Namespace("")
        public static native LookupItemPtr createWithJSONString(@StdString String str);

        public native LookupItemNative get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::vector<std::shared_ptr<mlcore::LookupItem>>"})
    @Namespace("")
    public static class LookupItemPtrVector extends Pointer {
        public LookupItemPtrVector(LookupItemPtr... lookupItemPtrArr) {
            this(lookupItemPtrArr.length);
            put(lookupItemPtrArr);
        }

        private native void allocate();

        private native void allocate(@Cast({"size_t"}) long j10);

        @ByVal
        @Index
        public native LookupItemPtr get(@Cast({"size_t"}) long j10);

        public native LookupItemPtrVector put(@Cast({"size_t"}) long j10, LookupItemPtr lookupItemPtr);

        public LookupItemPtrVector put(LookupItemPtr... lookupItemPtrArr) {
            if (size() < lookupItemPtrArr.length) {
                resize(lookupItemPtrArr.length);
            }
            for (int i10 = 0; i10 < lookupItemPtrArr.length; i10++) {
                put(i10, lookupItemPtrArr[i10]);
            }
            return this;
        }

        public native void resize(@Cast({"size_t"}) long j10);

        public native long size();

        public LookupItemPtrVector() {
            allocate();
        }

        public LookupItemPtrVector(long j10) {
            allocate(j10);
        }

        public LookupItemPtrVector(Pointer pointer) {
            super(pointer);
        }
    }

    static {
        Loader.load();
    }
}
