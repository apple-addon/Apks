package org.bytedeco.javacpp.chrono;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Name({"std::chrono::minutes"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.chrono.class})
public class Minutes extends org.bytedeco.javacpp.Pointer {
    public Minutes() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public Minutes(long r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public Minutes(org.bytedeco.javacpp.chrono.Hours r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    private native void allocate();

    private native void allocate(long r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Hours r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.Minutes max();

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.Minutes min();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"zero"})
    public static native org.bytedeco.javacpp.chrono.Minutes zero_();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator+="})
    public native org.bytedeco.javacpp.chrono.Minutes addPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Minutes r1);

    public native int count();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator--"})
    public native org.bytedeco.javacpp.chrono.Minutes decrement();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator++"})
    public native org.bytedeco.javacpp.chrono.Minutes increment();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator%="})
    public native org.bytedeco.javacpp.chrono.Minutes modPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator%="})
    public native org.bytedeco.javacpp.chrono.Minutes modPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Minutes r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator*="})
    public native org.bytedeco.javacpp.chrono.Minutes multiplyPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"operator-"})
    public native org.bytedeco.javacpp.chrono.Minutes negate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator="})
    public native org.bytedeco.javacpp.chrono.Minutes put(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Minutes r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator-="})
    public native org.bytedeco.javacpp.chrono.Minutes subtractPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Minutes r1);
}
