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
@Platform(include = {"composer/RenderingSpecs.hpp"}, link = {"seamless-composer"})
@Name({"RenderingSpecs"})
@Namespace("seamlesscomposer")
public class RenderingSpecs extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<seamlesscomposer::RenderingSpecs>"})
    @Namespace("")
    public static class RenderingSpecsNativePtr extends Pointer {
        public native RenderingSpecs get();
    }

    public RenderingSpecs(@ByRef @Const BaseRecipe.BaseRecipeNativePtr baseRecipeNativePtr, @ByRef @Const AutomationPtrVector.AutomationPtrVectorNative automationPtrVectorNative) {
        allocate(baseRecipeNativePtr, automationPtrVectorNative);
    }

    private native void allocate(@ByRef @Const BaseRecipe.BaseRecipeNativePtr baseRecipeNativePtr, @ByRef @Const AutomationPtrVector.AutomationPtrVectorNative automationPtrVectorNative);

    @ByVal
    @Const
    public native AutomationPtrVector.AutomationPtrVectorNative automations();

    @ByVal
    @Const
    public native Recipe.RecipeNativePtr recipe();
}
