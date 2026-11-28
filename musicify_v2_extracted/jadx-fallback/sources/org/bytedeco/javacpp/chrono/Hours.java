package org.bytedeco.javacpp.chrono;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Name({"std::chrono::hours"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.chrono.class})
public class Hours extends org.bytedeco.javacpp.Pointer {
    public Hours() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public Hours(long r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    private native void allocate();

    private native void allocate(long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.Hours max();

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.Hours min();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"zero"})
    public static native org.bytedeco.javacpp.chrono.Hours zero_();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator+="})
    public native org.bytedeco.javacpp.chrono.Hours addPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Hours r1);

    public native int count();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator--"})
    public native org.bytedeco.javacpp.chrono.Hours decrement();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator++"})
    public native org.bytedeco.javacpp.chrono.Hours increment();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator%="})
    public native org.bytedeco.javacpp.chrono.Hours modPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator%="})
    public native org.bytedeco.javacpp.chrono.Hours modPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Hours r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator*="})
    public native org.bytedeco.javacpp.chrono.Hours multiplyPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"operator-"})
    public native org.bytedeco.javacpp.chrono.Hours negate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator="})
    public native org.bytedeco.javacpp.chrono.Hours put(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Hours r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator-="})
    public native org.bytedeco.javacpp.chrono.Hours subtractPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Hours r1);
}
