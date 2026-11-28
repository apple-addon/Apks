package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/LevelComposer.hpp"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Name({"LevelComposerParams"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class LevelComposerParams extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<seamlesscomposer::LevelComposerParams>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class LevelComposerParamsNativePtr extends org.bytedeco.javacpp.Pointer {
        public LevelComposerParamsNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.renderer.javanative.LevelComposerParams get();
    }

    public LevelComposerParams() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"std::make_shared<seamlesscomposer::LevelComposerParams>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native com.apple.android.music.renderer.javanative.LevelComposerParams.LevelComposerParamsNativePtr createSRef();

    public native float fallbackTransitionDuration();

    public native void setFallbackTransitionDuration(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const float r1);
}
