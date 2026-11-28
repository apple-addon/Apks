package org.bytedeco.javacpp.chrono;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Name({"std::chrono::seconds"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.chrono.class})
public class Seconds extends org.bytedeco.javacpp.Pointer {
    public Seconds() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public Seconds(long r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public Seconds(org.bytedeco.javacpp.chrono.Hours r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public Seconds(org.bytedeco.javacpp.chrono.Minutes r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    private native void allocate();

    private native void allocate(long r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Hours r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Minutes r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.Seconds max();

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.Seconds min();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"zero"})
    public static native org.bytedeco.javacpp.chrono.Seconds zero_();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator+="})
    public native org.bytedeco.javacpp.chrono.Seconds addPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Seconds r1);

    public native long count();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator--"})
    public native org.bytedeco.javacpp.chrono.Seconds decrement();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator++"})
    public native org.bytedeco.javacpp.chrono.Seconds increment();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator%="})
    public native org.bytedeco.javacpp.chrono.Seconds modPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator%="})
    public native org.bytedeco.javacpp.chrono.Seconds modPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Seconds r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator*="})
    public native org.bytedeco.javacpp.chrono.Seconds multiplyPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"operator-"})
    public native org.bytedeco.javacpp.chrono.Seconds negate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator="})
    public native org.bytedeco.javacpp.chrono.Seconds put(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Seconds r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator-="})
    public native org.bytedeco.javacpp.chrono.Seconds subtractPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Seconds r1);
}
