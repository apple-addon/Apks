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
@Name({"std::chrono::time_point<std::chrono::steady_clock>"})
@Properties(inherit = {chrono.class})
public class SteadyTime extends Pointer {
    public SteadyTime() {
        allocate();
    }

    private native void allocate();

    private native void allocate(@ByRef @Const SteadyDuration steadyDuration);

    @ByVal
    public static native SteadyTime max();

    @ByVal
    public static native SteadyTime min();

    @ByRef
    @Name({"operator +="})
    public native SteadyTime addPut(@ByRef @Const SteadyDuration steadyDuration);

    @ByRef
    @Name({"operator -="})
    public native SteadyTime subtractPut(@ByRef @Const SteadyDuration steadyDuration);

    @ByVal
    public native SteadyDuration time_since_epoch();

    public SteadyTime(SteadyDuration steadyDuration) {
        allocate(steadyDuration);
    }
}
