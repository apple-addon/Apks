package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/Recipe.h"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Name({"Recipe"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class Recipe extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<seamlesscomposer::Recipe>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class RecipeNativePtr extends org.bytedeco.javacpp.Pointer {
        public RecipeNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.renderer.javanative.Recipe get();
    }

    public Recipe() {
            r0 = this;
            r0.<init>()
            return
    }

    public native float secondTrackOffset();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr transitionRange();
}
