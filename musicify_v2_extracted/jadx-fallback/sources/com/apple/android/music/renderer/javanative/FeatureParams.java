package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/Feature.hpp"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Name({"FeatureParams"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class FeatureParams extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<seamlesscomposer::FeatureParams>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class FeatureParamsNativePtr extends org.bytedeco.javacpp.Pointer {
        public FeatureParamsNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.renderer.javanative.FeatureParams get();
    }

    public FeatureParams() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"std::make_shared<seamlesscomposer::FeatureParams>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native com.apple.android.music.renderer.javanative.FeatureParams.FeatureParamsNativePtr createSRef();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.mediaservices.javanative.common.StdValArray.StdValArrayNative beats();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.mediaservices.javanative.common.StdValArray.StdValArrayNative downbeats();

    public native float duration();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.music.renderer.javanative.TimeRange.TimeRangeNativePtr fadeIn();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.music.renderer.javanative.TimeRange.TimeRangeNativePtr fadeOut();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.mediaservices.javanative.common.StdValArray.StdValArrayNative loudnessCurve();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.mediaservices.javanative.common.StdValArray.StdValArrayNative phraseBoundaries();

    public native void setBeats(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.StdValArray.StdValArrayNative r1);

    public native void setDownbeats(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.StdValArray.StdValArrayNative r1);

    public native void setDuration(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const float r1);

    public native void setFadeIn(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.TimeRange.TimeRangeNativePtr r1);

    public native void setFadeOut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.TimeRange.TimeRangeNativePtr r1);

    public native void setLoudnessCurve(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.StdValArray.StdValArrayNative r1);

    public native void setPhraseBoundaries(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.StdValArray.StdValArrayNative r1);
}
