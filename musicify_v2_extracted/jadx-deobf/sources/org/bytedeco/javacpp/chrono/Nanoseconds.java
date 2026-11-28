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
@Name({"std::chrono::nanoseconds"})
@Properties(inherit = {chrono.class})
public class Nanoseconds extends Pointer {
    public Nanoseconds() {
        allocate();
    }

    private native void allocate();

    private native void allocate(long j10);

    private native void allocate(@ByRef @Const HighResolutionDuration highResolutionDuration);

    private native void allocate(@ByRef @Const Hours hours);

    private native void allocate(@ByRef @Const Microseconds microseconds);

    private native void allocate(@ByRef @Const Milliseconds milliseconds);

    private native void allocate(@ByRef @Const Minutes minutes);

    private native void allocate(@ByRef @Const Seconds seconds);

    private native void allocate(@ByRef @Const SteadyDuration steadyDuration);

    private native void allocate(@ByRef @Const SystemDuration systemDuration);

    @ByVal
    public static native Nanoseconds max();

    @ByVal
    public static native Nanoseconds min();

    @ByVal
    @Name({"zero"})
    public static native Nanoseconds zero_();

    @ByRef
    @Name({"operator+="})
    public native Nanoseconds addPut(@ByRef @Const Nanoseconds nanoseconds);

    public native long count();

    @ByRef
    @Name({"operator--"})
    public native Nanoseconds decrement();

    @ByRef
    @Name({"operator++"})
    public native Nanoseconds increment();

    @ByRef
    @Name({"operator%="})
    public native Nanoseconds modPut(@ByRef @Const long j10);

    @ByRef
    @Name({"operator%="})
    public native Nanoseconds modPut(@ByRef @Const Nanoseconds nanoseconds);

    @ByRef
    @Name({"operator*="})
    public native Nanoseconds multiplyPut(@ByRef @Const long j10);

    @ByVal
    @Name({"operator-"})
    public native Nanoseconds negate();

    @ByRef
    @Name({"operator="})
    public native Nanoseconds put(@ByRef @Const Nanoseconds nanoseconds);

    @ByRef
    @Name({"operator-="})
    public native Nanoseconds subtractPut(@ByRef @Const Nanoseconds nanoseconds);

    public Nanoseconds(long j10) {
        allocate(j10);
    }

    public Nanoseconds(Microseconds microseconds) {
        allocate(microseconds);
    }

    public Nanoseconds(Milliseconds milliseconds) {
        allocate(milliseconds);
    }

    public Nanoseconds(Seconds seconds) {
        allocate(seconds);
    }

    public Nanoseconds(Minutes minutes) {
        allocate(minutes);
    }

    public Nanoseconds(Hours hours) {
        allocate(hours);
    }

    public Nanoseconds(SystemDuration systemDuration) {
        super((Pointer) null);
        allocate(systemDuration);
    }

    public Nanoseconds(HighResolutionDuration highResolutionDuration) {
        super((Pointer) null);
        allocate(highResolutionDuration);
    }

    public Nanoseconds(SteadyDuration steadyDuration) {
        super((Pointer) null);
        allocate(steadyDuration);
    }
}
