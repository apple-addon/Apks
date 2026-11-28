package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"c++_shared"})
public class StdValArray {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::valarray<float>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class StdValArrayNative extends org.bytedeco.javacpp.Pointer {
        public StdValArrayNative(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public StdValArrayNative(float[] r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1, r2)
                return
        }

        private native void allocate(float[] r1, @org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r2);

        public native long size();

        public native float sum();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<std::valarray<float>>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class StdValArrayNativePtr extends org.bytedeco.javacpp.Pointer {
        public StdValArrayNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.mediaservices.javanative.common.StdValArray.StdValArrayNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public StdValArray() {
            r0 = this;
            r0.<init>()
            return
    }
}
