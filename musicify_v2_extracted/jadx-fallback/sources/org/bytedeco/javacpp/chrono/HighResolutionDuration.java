package org.bytedeco.javacpp.chrono;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Name({"std::chrono::high_resolution_clock::duration"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.chrono.class})
public class HighResolutionDuration extends org.bytedeco.javacpp.Pointer {
    public HighResolutionDuration() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public HighResolutionDuration(long r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    private native void allocate();

    private native void allocate(long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.HighResolutionDuration max();

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.HighResolutionDuration min();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"zero"})
    public static native org.bytedeco.javacpp.chrono.HighResolutionDuration zero_();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator+="})
    public native org.bytedeco.javacpp.chrono.HighResolutionDuration addPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.HighResolutionDuration r1);

    public native long count();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator--"})
    public native org.bytedeco.javacpp.chrono.HighResolutionDuration decrement();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator++"})
    public native org.bytedeco.javacpp.chrono.HighResolutionDuration increment();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator%="})
    public native org.bytedeco.javacpp.chrono.HighResolutionDuration modPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator%="})
    public native org.bytedeco.javacpp.chrono.HighResolutionDuration modPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.HighResolutionDuration r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator*="})
    public native org.bytedeco.javacpp.chrono.HighResolutionDuration multiplyPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"operator-"})
    public native org.bytedeco.javacpp.chrono.HighResolutionDuration negate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator="})
    public native org.bytedeco.javacpp.chrono.HighResolutionDuration put(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.HighResolutionDuration r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator-="})
    public native org.bytedeco.javacpp.chrono.HighResolutionDuration subtractPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.HighResolutionDuration r1);
}
