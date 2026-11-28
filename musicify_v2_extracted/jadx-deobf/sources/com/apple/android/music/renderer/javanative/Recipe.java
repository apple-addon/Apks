package com.apple.android.music.renderer.javanative;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"composer/Recipe.h"}, link = {"seamless-composer"})
@Name({"Recipe"})
@Namespace("seamlesscomposer")
public class Recipe extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<seamlesscomposer::Recipe>"})
    @Namespace("")
    public static class RecipeNativePtr extends Pointer {
        public native Recipe get();
    }

    public native float secondTrackOffset();

    @ByVal
    @Const
    public native RangeFloat.RangeNativePtr transitionRange();
}
