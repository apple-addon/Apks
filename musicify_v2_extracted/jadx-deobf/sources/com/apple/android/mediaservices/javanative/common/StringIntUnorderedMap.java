package com.apple.android.mediaservices.javanative.common;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"c++_shared"})
public class StringIntUnorderedMap {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<std::unordered_map<std::string, int64_t>>"})
    @Namespace("")
    public static class StringIntUnorderedMapPtr extends Pointer {
        public native StringIntUnorderedMapNative get();
    }

    static {
        Loader.load();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::unordered_map<std::string, int64_t>"})
    @Namespace("")
    public static class StringIntUnorderedMapNative extends Pointer {
        public StringIntUnorderedMapNative() {
            allocate();
        }

        private native void allocate();

        @ByRef
        @Cast({"int64_t"})
        @Name({"at"})
        /* JADX INFO: renamed from: at */
        public native long m15172at(String str);

        @ByRef
        @Cast({"int64_t"})
        @Name({"operator[]"})
        public native long get(String str);

        public native long size();

        public StringIntUnorderedMapNative(Pointer pointer) {
            super(pointer);
        }
    }
}
