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
@Name({"std::chrono::steady_clock::duration"})
@Properties(inherit = {chrono.class})
public class SteadyDuration extends Pointer {
    public SteadyDuration() {
        allocate();
    }

    private native void allocate();

    private native void allocate(long j10);

    @ByVal
    public static native SteadyDuration max();

    @ByVal
    public static native SteadyDuration min();

    @ByVal
    @Name({"zero"})
    public static native SteadyDuration zero_();

    @ByRef
    @Name({"operator+="})
    public native SteadyDuration addPut(@ByRef @Const SteadyDuration steadyDuration);

    public native long count();

    @ByRef
    @Name({"operator--"})
    public native SteadyDuration decrement();

    @ByRef
    @Name({"operator++"})
    public native SteadyDuration increment();

    @ByRef
    @Name({"operator%="})
    public native SteadyDuration modPut(@ByRef @Const long j10);

    @ByRef
    @Name({"operator%="})
    public native SteadyDuration modPut(@ByRef @Const SteadyDuration steadyDuration);

    @ByRef
    @Name({"operator*="})
    public native SteadyDuration multiplyPut(@ByRef @Const long j10);

    @ByVal
    @Name({"operator-"})
    public native SteadyDuration negate();

    @ByRef
    @Name({"operator="})
    public native SteadyDuration put(@ByRef @Const SteadyDuration steadyDuration);

    @ByRef
    @Name({"operator-="})
    public native SteadyDuration subtractPut(@ByRef @Const SteadyDuration steadyDuration);

    public SteadyDuration(long j10) {
        allocate(j10);
    }
}
