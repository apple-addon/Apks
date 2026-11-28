package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"c++_shared"})
public class StringIntUnorderedMap {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::unordered_map<std::string, int64_t>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class StringIntUnorderedMapNative extends org.bytedeco.javacpp.Pointer {
        public StringIntUnorderedMapNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public StringIntUnorderedMapNative(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"int64_t"})
        @org.bytedeco.javacpp.annotation.Name({"at"})
        public native long at(java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Cast({"int64_t"})
        @org.bytedeco.javacpp.annotation.Name({"operator[]"})
        public native long get(java.lang.String r1);

        public native long size();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<std::unordered_map<std::string, int64_t>>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class StringIntUnorderedMapPtr extends org.bytedeco.javacpp.Pointer {
        public StringIntUnorderedMapPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap.StringIntUnorderedMapNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public StringIntUnorderedMap() {
            r0 = this;
            r0.<init>()
            return
    }
}
