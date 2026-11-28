package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/RenderingSpecsFactory.hpp"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Name({"RenderingSpecsFactory"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class RenderingSpecsFactory extends org.bytedeco.javacpp.Pointer {
    public RenderingSpecsFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.android.music.renderer.javanative.RenderingSpecs.RenderingSpecsNativePtr create(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.Recipe.RecipeNativePtr r0);
}
