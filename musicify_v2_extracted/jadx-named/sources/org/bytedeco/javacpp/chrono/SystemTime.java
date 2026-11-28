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
@Name({"std::chrono::time_point<std::chrono::system_clock>"})
@Properties(inherit = {chrono.class})
public class SystemTime extends Pointer {
    public SystemTime() {
        allocate();
    }

    private native void allocate();

    private native void allocate(@ByRef @Const SystemDuration systemDuration);

    @ByVal
    public static native SystemTime max();

    @ByVal
    public static native SystemTime min();

    @ByRef
    @Name({"operator +="})
    public native SystemTime addPut(@ByRef @Const SystemDuration systemDuration);

    @ByRef
    @Name({"operator -="})
    public native SystemTime subtractPut(@ByRef @Const SystemDuration systemDuration);

    @ByVal
    public native SystemDuration time_since_epoch();

    public SystemTime(SystemDuration systemDuration) {
        allocate(systemDuration);
    }
}
