package com.apple.android.mediaservices.javanative.common;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"c++_shared"})
public class StdValArray {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<std::valarray<float>>"})
    @Namespace("")
    public static class StdValArrayNativePtr extends Pointer {
        public native StdValArrayNative get();
    }

    static {
        Loader.load();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::valarray<float>"})
    @Namespace("")
    public static class StdValArrayNative extends Pointer {
        public StdValArrayNative(float[] fArr, long j10) {
            allocate(fArr, j10);
        }

        private native void allocate(float[] fArr, @Cast({"size_t"}) long j10);

        public native long size();

        public native float sum();

        public StdValArrayNative(Pointer pointer) {
            super(pointer);
        }
    }
}
