package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Name({"std::chrono::duration<double>"})
@Properties(inherit = {chrono.class})
public class SecondsDouble extends Pointer {
    public SecondsDouble() {
        allocate();
    }

    private native void allocate();

    private native void allocate(double d10);

    private native void allocate(@ByRef @Const Nanoseconds nanoseconds);

    private native void allocate(@ByRef @Const Seconds seconds);

    @ByVal
    public static native SecondsDouble max();

    @ByVal
    public static native SecondsDouble min();

    @ByVal
    @Name({"zero"})
    public static native SecondsDouble zero_();

    @ByRef
    @Name({"operator+="})
    public native SecondsDouble addPut(@ByRef @Const SecondsDouble secondsDouble);

    public native double count();

    @ByRef
    @Name({"operator--"})
    public native SecondsDouble decrement();

    @ByRef
    @Name({"operator++"})
    public native SecondsDouble increment();

    @ByRef
    @Name({"operator*="})
    public native SecondsDouble multiplyPut(@ByRef @Const double d10);

    @ByVal
    @Name({"operator-"})
    public native SecondsDouble negate();

    @ByRef
    @Name({"operator="})
    public native SecondsDouble put(@ByRef @Const SecondsDouble secondsDouble);

    @ByRef
    @Name({"operator-="})
    public native SecondsDouble subtractPut(@ByRef @Const SecondsDouble secondsDouble);

    public SecondsDouble(double d10) {
        allocate(d10);
    }

    public SecondsDouble(Nanoseconds nanoseconds) {
        allocate(nanoseconds);
    }

    public SecondsDouble(Seconds seconds) {
        allocate(seconds);
    }
}
