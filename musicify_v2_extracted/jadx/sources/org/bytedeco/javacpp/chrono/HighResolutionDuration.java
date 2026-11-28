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
@Name({"std::chrono::high_resolution_clock::duration"})
@Properties(inherit = {chrono.class})
public class HighResolutionDuration extends Pointer {
    public HighResolutionDuration() {
        allocate();
    }

    private native void allocate();

    private native void allocate(long j10);

    @ByVal
    public static native HighResolutionDuration max();

    @ByVal
    public static native HighResolutionDuration min();

    @ByVal
    @Name({"zero"})
    public static native HighResolutionDuration zero_();

    @ByRef
    @Name({"operator+="})
    public native HighResolutionDuration addPut(@ByRef @Const HighResolutionDuration highResolutionDuration);

    public native long count();

    @ByRef
    @Name({"operator--"})
    public native HighResolutionDuration decrement();

    @ByRef
    @Name({"operator++"})
    public native HighResolutionDuration increment();

    @ByRef
    @Name({"operator%="})
    public native HighResolutionDuration modPut(@ByRef @Const long j10);

    @ByRef
    @Name({"operator%="})
    public native HighResolutionDuration modPut(@ByRef @Const HighResolutionDuration highResolutionDuration);

    @ByRef
    @Name({"operator*="})
    public native HighResolutionDuration multiplyPut(@ByRef @Const long j10);

    @ByVal
    @Name({"operator-"})
    public native HighResolutionDuration negate();

    @ByRef
    @Name({"operator="})
    public native HighResolutionDuration put(@ByRef @Const HighResolutionDuration highResolutionDuration);

    @ByRef
    @Name({"operator-="})
    public native HighResolutionDuration subtractPut(@ByRef @Const HighResolutionDuration highResolutionDuration);

    public HighResolutionDuration(long j10) {
        allocate(j10);
    }
}
