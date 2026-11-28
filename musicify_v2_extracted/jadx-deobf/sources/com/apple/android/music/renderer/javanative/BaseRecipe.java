package com.apple.android.music.renderer.javanative;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"composer/BaseRecipe.hpp"}, link = {"seamless-composer"})
@Name({"BaseRecipe"})
@Namespace("seamlesscomposer")
public class BaseRecipe extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<seamlesscomposer::BaseRecipe>"})
    @Namespace("")
    public static class BaseRecipeNativePtr extends Recipe {
        public native BaseRecipe get();
    }

    public BaseRecipe(float f10, RangeFloat.RangeNativePtr rangeNativePtr) {
        allocate(f10, rangeNativePtr);
    }

    private native void allocate(@ByRef @Const float f10, @ByRef @Const RangeFloat.RangeNativePtr rangeNativePtr);

    @ByVal
    @Name({"std::make_shared<seamlesscomposer::BaseRecipe>"})
    @Namespace("")
    public static native BaseRecipeNativePtr createSRef(@ByRef @Const float f10, @ByRef @Const RangeFloat.RangeNativePtr rangeNativePtr);

    public native float secondTrackOffset();

    @ByVal
    @Const
    public native RangeFloat.RangeNativePtr transitionRange();
}
