package org.bytedeco.javacpp.chrono;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Name({"std::chrono::time_point<std::chrono::steady_clock>"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.chrono.class})
public class SteadyTime extends org.bytedeco.javacpp.Pointer {
    public SteadyTime() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public SteadyTime(org.bytedeco.javacpp.chrono.SteadyDuration r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    private native void allocate();

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.SteadyDuration r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.SteadyTime max();

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.SteadyTime min();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator +="})
    public native org.bytedeco.javacpp.chrono.SteadyTime addPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.SteadyDuration r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator -="})
    public native org.bytedeco.javacpp.chrono.SteadyTime subtractPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.SteadyDuration r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native org.bytedeco.javacpp.chrono.SteadyDuration time_since_epoch();
}
