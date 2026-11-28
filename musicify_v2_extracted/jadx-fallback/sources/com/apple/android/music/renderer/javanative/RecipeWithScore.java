package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/RecipeWithScore.hpp"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Name({"RecipeWithScore"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class RecipeWithScore extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<seamlesscomposer::RecipeWithScore>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class RecipeWithScoreNativePtr extends org.bytedeco.javacpp.Pointer {
        public RecipeWithScoreNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.renderer.javanative.RecipeWithScore get();
    }

    public RecipeWithScore(com.apple.android.music.renderer.javanative.BaseRecipe.BaseRecipeNativePtr r1, float r2, float r3) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1, r2, r3)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.BaseRecipe.BaseRecipeNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const float r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const float r3);

    @org.bytedeco.javacpp.annotation.Name({"crossingTime"})
    public native float crossingTime();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.music.renderer.javanative.Recipe.RecipeNativePtr recipe();

    @org.bytedeco.javacpp.annotation.Name({"score"})
    public native float score();
}
