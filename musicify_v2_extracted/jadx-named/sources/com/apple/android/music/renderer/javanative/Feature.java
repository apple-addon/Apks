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
@Platform(include = {"composer/Feature.hpp"}, link = {"seamless-composer"})
@Name({"Feature"})
@Namespace("seamlesscomposer")
public class Feature extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<seamlesscomposer::Feature>"})
    @Namespace("")
    public static class FeatureNativePtr extends Pointer {
        public native Feature get();
    }

    public Feature(@ByRef @Const FeatureParams.FeatureParamsNativePtr featureParamsNativePtr) {
        allocate(featureParamsNativePtr);
    }

    private native void allocate(@ByRef @Const FeatureParams.FeatureParamsNativePtr featureParamsNativePtr);

    @ByVal
    @Name({"std::make_shared<seamlesscomposer::Feature>"})
    @Namespace("")
    public static native FeatureNativePtr createSRef(@ByRef @Const FeatureParams.FeatureParamsNativePtr featureParamsNativePtr);

    public native long duration();
}
