package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/BaseRecipe.hpp"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Name({"BaseRecipe"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class BaseRecipe extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<seamlesscomposer::BaseRecipe>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class BaseRecipeNativePtr extends com.apple.android.music.renderer.javanative.Recipe {
        public BaseRecipeNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.renderer.javanative.BaseRecipe get();
    }

    public BaseRecipe(float r1, com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr r2) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1, r2)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const float r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"std::make_shared<seamlesscomposer::BaseRecipe>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native com.apple.android.music.renderer.javanative.BaseRecipe.BaseRecipeNativePtr createSRef(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const float r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr r1);

    public native float secondTrackOffset();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr transitionRange();
}
