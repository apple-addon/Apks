package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/LevelComposer.hpp"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Name({"LevelComposer"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class LevelComposer extends org.bytedeco.javacpp.Pointer {
    public LevelComposer() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public LevelComposer(com.apple.android.music.renderer.javanative.LevelComposerParams.LevelComposerParamsNativePtr r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    private native void allocate();

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.LevelComposerParams.LevelComposerParamsNativePtr r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.music.renderer.javanative.RecipeWithScore.RecipeWithScoreNativePtr compose(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.Feature.FeatureNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.Feature.FeatureNativePtr r2);
}
