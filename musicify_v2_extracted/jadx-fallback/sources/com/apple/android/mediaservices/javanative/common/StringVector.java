package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"c++_shared"})
public class StringVector {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::vector<std::string>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class StringVectorNative extends org.bytedeco.javacpp.Pointer {
        public StringVectorNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public StringVectorNative(long r1) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1)
                return
        }

        public StringVectorNative(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public StringVectorNative(java.lang.String... r3) {
                r2 = this;
                int r0 = r3.length
                long r0 = (long) r0
                r2.<init>(r0)
                r2.put(r3)
                return
        }

        private native void allocate();

        private native void allocate(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Index
        public native java.lang.String get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative put(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1, java.lang.String r3);

        public com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative put(java.lang.String... r5) {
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

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<std::vector<std::string>>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class StringVectorPtr extends org.bytedeco.javacpp.Pointer {
        public StringVectorPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public StringVector() {
            r0 = this;
            r0.<init>()
            return
    }
}
