package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/RenderingSpecs.hpp"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Name({"RenderingSpecs"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class RenderingSpecs extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<seamlesscomposer::RenderingSpecs>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class RenderingSpecsNativePtr extends org.bytedeco.javacpp.Pointer {
        public RenderingSpecsNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.renderer.javanative.RenderingSpecs get();
    }

    public RenderingSpecs(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.BaseRecipe.BaseRecipeNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.AutomationPtrVector.AutomationPtrVectorNative r2) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1, r2)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.BaseRecipe.BaseRecipeNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.AutomationPtrVector.AutomationPtrVectorNative r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.music.renderer.javanative.AutomationPtrVector.AutomationPtrVectorNative automations();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.music.renderer.javanative.Recipe.RecipeNativePtr recipe();
}
