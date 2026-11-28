package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/Range.hpp"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class RangeFloat {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Range<float>"})
    public static class RangeNative extends org.bytedeco.javacpp.Pointer {
        public RangeNative(float r1, float r2) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1, r2)
                return
        }

        private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const float r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const float r2);

        public native float begin();

        public native float end();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<seamlesscomposer::Range<float>>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class RangeNativePtr extends org.bytedeco.javacpp.Pointer {
        public RangeNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.renderer.javanative.RangeFloat.RangeNative get();
    }

    public RangeFloat() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"std::make_shared<seamlesscomposer::Range<float>>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr createSRef(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const float r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const float r1);
}
