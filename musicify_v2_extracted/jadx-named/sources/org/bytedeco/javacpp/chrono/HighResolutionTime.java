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
@Name({"std::chrono::time_point<std::chrono::high_resolution_clock>"})
@Properties(inherit = {chrono.class})
public class HighResolutionTime extends Pointer {
    public HighResolutionTime() {
        allocate();
    }

    private native void allocate();

    private native void allocate(@ByRef @Const HighResolutionDuration highResolutionDuration);

    @ByVal
    public static native HighResolutionTime max();

    @ByVal
    public static native HighResolutionTime min();

    @ByRef
    @Name({"operator +="})
    public native HighResolutionTime addPut(@ByRef @Const HighResolutionDuration highResolutionDuration);

    @ByRef
    @Name({"operator -="})
    public native HighResolutionTime subtractPut(@ByRef @Const HighResolutionDuration highResolutionDuration);

    @ByVal
    public native HighResolutionTime time_since_epoch();

    public HighResolutionTime(HighResolutionDuration highResolutionDuration) {
        allocate(highResolutionDuration);
    }
}
