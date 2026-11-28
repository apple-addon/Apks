package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/Feature.hpp"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Name({"Feature"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class Feature extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<seamlesscomposer::Feature>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class FeatureNativePtr extends org.bytedeco.javacpp.Pointer {
        public FeatureNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.renderer.javanative.Feature get();
    }

    public Feature(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.FeatureParams.FeatureParamsNativePtr r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.FeatureParams.FeatureParamsNativePtr r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"std::make_shared<seamlesscomposer::Feature>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native com.apple.android.music.renderer.javanative.Feature.FeatureNativePtr createSRef(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.FeatureParams.FeatureParamsNativePtr r0);

    public native long duration();
}
