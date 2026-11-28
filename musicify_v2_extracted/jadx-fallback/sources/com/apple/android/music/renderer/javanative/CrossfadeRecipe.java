package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/CrossfadeRecipe.hpp"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class CrossfadeRecipe {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"CrossfadeRecipe"})
    public static class CrossfadeRecipeNative extends com.apple.android.music.renderer.javanative.BaseRecipe {
        public CrossfadeRecipeNative(float r3, com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr r4, com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr r5, com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr r6, com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr r7) {
                r2 = this;
                com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r0 = r4.get()
                float r0 = r0.begin()
                com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r1 = r5.get()
                float r1 = r1.end()
                com.apple.android.music.renderer.javanative.RangeFloat$RangeNativePtr r0 = com.apple.android.music.renderer.javanative.RangeFloat.createSRef(r0, r1)
                r2.<init>(r3, r0)
                r2.allocate(r3, r4, r5, r6, r7)
                return
        }

        private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const float r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr r3, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr r4, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr r5);

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"followLevel"})
        public native com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr followLevel();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"followTime"})
        public native com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr followTime();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"leadLevel"})
        public native com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr leadLevel();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"leadTime"})
        public native com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr leadTime();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<seamlesscomposer::CrossfadeRecipe>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class CrossfadeRecipeNativePtr extends org.bytedeco.javacpp.Pointer {
        public CrossfadeRecipeNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.renderer.javanative.CrossfadeRecipe.CrossfadeRecipeNative get();
    }

    public CrossfadeRecipe() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"std::static_pointer_cast<seamlesscomposer::CrossfadeRecipe>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native com.apple.android.music.renderer.javanative.CrossfadeRecipe.CrossfadeRecipeNativePtr castoCrossfadeRecipe(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.renderer.javanative.Recipe.RecipeNativePtr r0);
}
