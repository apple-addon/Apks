package com.apple.android.music.renderer.javanative;

import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"composer/TimeRange.hpp"}, link = {"seamless-composer"})
@Namespace("seamlesscomposer")
public class TimeRange {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"TimeRange"})
    public static class TimeRangeNative extends RangeFloat.RangeNative {
        public TimeRangeNative(float f10, float f11) {
            super(f10, f11);
        }

        @Override // com.apple.android.music.renderer.javanative.RangeFloat.RangeNative
        public native float begin();

        @Override // com.apple.android.music.renderer.javanative.RangeFloat.RangeNative
        public native float end();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<seamlesscomposer::TimeRange>"})
    @Namespace("")
    public static class TimeRangeNativePtr extends RangeFloat.RangeNativePtr {
        @Override // com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr
        public native TimeRangeNative get();
    }

    @ByVal
    @Name({"std::make_shared<seamlesscomposer::TimeRange>"})
    @Namespace("")
    public static native TimeRangeNativePtr createSRef(@ByRef @Const float f10, @ByRef @Const float f11);
}
