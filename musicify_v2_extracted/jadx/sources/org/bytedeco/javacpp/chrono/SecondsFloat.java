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
@Name({"std::chrono::duration<float>"})
@Properties(inherit = {chrono.class})
public class SecondsFloat extends Pointer {
    public SecondsFloat() {
        allocate();
    }

    private native void allocate();

    private native void allocate(float f10);

    private native void allocate(@ByRef @Const Nanoseconds nanoseconds);

    private native void allocate(@ByRef @Const Seconds seconds);

    @ByVal
    public static native SecondsFloat max();

    @ByVal
    public static native SecondsFloat min();

    @ByVal
    @Name({"zero"})
    public static native SecondsFloat zero_();

    @ByRef
    @Name({"operator+="})
    public native SecondsFloat addPut(@ByRef @Const SecondsFloat secondsFloat);

    public native float count();

    @ByRef
    @Name({"operator--"})
    public native SecondsFloat decrement();

    @ByRef
    @Name({"operator++"})
    public native SecondsFloat increment();

    @ByRef
    @Name({"operator*="})
    public native SecondsFloat multiplyPut(@ByRef @Const float f10);

    @ByVal
    @Name({"operator-"})
    public native SecondsFloat negate();

    @ByRef
    @Name({"operator="})
    public native SecondsFloat put(@ByRef @Const SecondsFloat secondsFloat);

    @ByRef
    @Name({"operator-="})
    public native SecondsFloat subtractPut(@ByRef @Const SecondsFloat secondsFloat);

    public SecondsFloat(float f10) {
        allocate(f10);
    }

    public SecondsFloat(Nanoseconds nanoseconds) {
        allocate(nanoseconds);
    }

    public SecondsFloat(Seconds seconds) {
        allocate(seconds);
    }
}
