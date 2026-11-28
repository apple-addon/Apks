package org.bytedeco.javacpp.chrono;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Name({"std::chrono::time_point<std::chrono::system_clock>"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.chrono.class})
public class SystemTime extends org.bytedeco.javacpp.Pointer {
    public SystemTime() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public SystemTime(org.bytedeco.javacpp.chrono.SystemDuration r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    private native void allocate();

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.SystemDuration r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.SystemTime max();

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.SystemTime min();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator +="})
    public native org.bytedeco.javacpp.chrono.SystemTime addPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.SystemDuration r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator -="})
    public native org.bytedeco.javacpp.chrono.SystemTime subtractPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.SystemDuration r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native org.bytedeco.javacpp.chrono.SystemDuration time_since_epoch();
}
