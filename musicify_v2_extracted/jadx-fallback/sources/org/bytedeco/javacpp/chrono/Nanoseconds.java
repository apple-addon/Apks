package org.bytedeco.javacpp.chrono;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Name({"std::chrono::nanoseconds"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.chrono.class})
public class Nanoseconds extends org.bytedeco.javacpp.Pointer {
    public Nanoseconds() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public Nanoseconds(long r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public Nanoseconds(org.bytedeco.javacpp.chrono.HighResolutionDuration r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public Nanoseconds(org.bytedeco.javacpp.chrono.Hours r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public Nanoseconds(org.bytedeco.javacpp.chrono.Microseconds r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public Nanoseconds(org.bytedeco.javacpp.chrono.Milliseconds r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public Nanoseconds(org.bytedeco.javacpp.chrono.Minutes r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public Nanoseconds(org.bytedeco.javacpp.chrono.Seconds r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public Nanoseconds(org.bytedeco.javacpp.chrono.SteadyDuration r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public Nanoseconds(org.bytedeco.javacpp.chrono.SystemDuration r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    private native void allocate();

    private native void allocate(long r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.HighResolutionDuration r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Hours r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Microseconds r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Milliseconds r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Minutes r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Seconds r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.SteadyDuration r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.SystemDuration r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.Nanoseconds max();

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.Nanoseconds min();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"zero"})
    public static native org.bytedeco.javacpp.chrono.Nanoseconds zero_();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator+="})
    public native org.bytedeco.javacpp.chrono.Nanoseconds addPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Nanoseconds r1);

    public native long count();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator--"})
    public native org.bytedeco.javacpp.chrono.Nanoseconds decrement();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator++"})
    public native org.bytedeco.javacpp.chrono.Nanoseconds increment();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator%="})
    public native org.bytedeco.javacpp.chrono.Nanoseconds modPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator%="})
    public native org.bytedeco.javacpp.chrono.Nanoseconds modPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Nanoseconds r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator*="})
    public native org.bytedeco.javacpp.chrono.Nanoseconds multiplyPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"operator-"})
    public native org.bytedeco.javacpp.chrono.Nanoseconds negate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator="})
    public native org.bytedeco.javacpp.chrono.Nanoseconds put(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Nanoseconds r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator-="})
    public native org.bytedeco.javacpp.chrono.Nanoseconds subtractPut(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.Nanoseconds r1);
}
