package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/TimeRange.hpp"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class TimeRange {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"TimeRange"})
    public static class TimeRangeNative extends com.apple.android.music.renderer.javanative.RangeFloat.RangeNative {
        public TimeRangeNative(float r1, float r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        @Override // com.apple.android.music.renderer.javanative.RangeFloat.RangeNative
        public native float begin();

        @Override // com.apple.android.music.renderer.javanative.RangeFloat.RangeNative
        public native float end();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<seamlesscomposer::TimeRange>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class TimeRangeNativePtr extends com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr {
        public TimeRangeNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr
        public /* bridge */ /* synthetic */ com.apple.android.music.renderer.javanative.RangeFloat.RangeNative get() {
                r0 = this;
                com.apple.android.music.renderer.javanative.TimeRange$TimeRangeNative r0 = r0.get()
                return r0
        }

        @Override // com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr
        public native com.apple.android.music.renderer.javanative.TimeRange.TimeRangeNative get();
    }

    public TimeRange() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"std::make_shared<seamlesscomposer::TimeRange>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native com.apple.android.music.renderer.javanative.TimeRange.TimeRangeNativePtr createSRef(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const float r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const float r1);
}
