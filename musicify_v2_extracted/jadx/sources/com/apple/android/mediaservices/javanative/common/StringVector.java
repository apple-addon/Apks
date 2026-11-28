package com.apple.android.mediaservices.javanative.common;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Index;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"c++_shared"})
public class StringVector {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<std::vector<std::string>>"})
    @Namespace("")
    public static class StringVectorPtr extends Pointer {
        public native StringVectorNative get();
    }

    static {
        Loader.load();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::vector<std::string>"})
    @Namespace("")
    public static class StringVectorNative extends Pointer {
        public StringVectorNative(String... strArr) {
            this(strArr.length);
            put(strArr);
        }

        private native void allocate();

        private native void allocate(@Cast({"size_t"}) long j10);

        @ByRef
        @Index
        public native String get(@Cast({"size_t"}) long j10);

        public native StringVectorNative put(@Cast({"size_t"}) long j10, String str);

        public StringVectorNative put(String... strArr) {
            if (size() < strArr.length) {
                resize(strArr.length);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                put(i10, strArr[i10]);
            }
            return this;
        }

        public native void resize(@Cast({"size_t"}) long j10);

        public native long size();

        public StringVectorNative() {
            allocate();
        }

        public StringVectorNative(long j10) {
            allocate(j10);
        }

        public StringVectorNative(Pointer pointer) {
            super(pointer);
        }
    }
}
