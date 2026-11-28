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
@Name({"std::chrono::system_clock::duration"})
@Properties(inherit = {chrono.class})
public class SystemDuration extends Pointer {
    public SystemDuration() {
        allocate();
    }

    private native void allocate();

    private native void allocate(long j10);

    @ByVal
    public static native SystemDuration max();

    @ByVal
    public static native SystemDuration min();

    @ByVal
    @Name({"zero"})
    public static native SystemDuration zero_();

    @ByRef
    @Name({"operator+="})
    public native SystemDuration addPut(@ByRef @Const SystemDuration systemDuration);

    public native long count();

    @ByRef
    @Name({"operator--"})
    public native SystemDuration decrement();

    @ByRef
    @Name({"operator++"})
    public native SystemDuration increment();

    @ByRef
    @Name({"operator%="})
    public native SystemDuration modPut(@ByRef @Const long j10);

    @ByRef
    @Name({"operator%="})
    public native SystemDuration modPut(@ByRef @Const SystemDuration systemDuration);

    @ByRef
    @Name({"operator*="})
    public native SystemDuration multiplyPut(@ByRef @Const long j10);

    @ByVal
    @Name({"operator-"})
    public native SystemDuration negate();

    @ByRef
    @Name({"operator="})
    public native SystemDuration put(@ByRef @Const SystemDuration systemDuration);

    @ByRef
    @Name({"operator-="})
    public native SystemDuration subtractPut(@ByRef @Const SystemDuration systemDuration);

    public SystemDuration(long j10) {
        allocate(j10);
    }
}
