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
@Name({"std::chrono::microseconds"})
@Properties(inherit = {chrono.class})
public class Microseconds extends Pointer {
    public Microseconds() {
        allocate();
    }

    private native void allocate();

    private native void allocate(long j10);

    private native void allocate(@ByRef @Const Hours hours);

    private native void allocate(@ByRef @Const Milliseconds milliseconds);

    private native void allocate(@ByRef @Const Minutes minutes);

    private native void allocate(@ByRef @Const Seconds seconds);

    @ByVal
    public static native Microseconds max();

    @ByVal
    public static native Microseconds min();

    @ByVal
    @Name({"zero"})
    public static native Microseconds zero_();

    @ByRef
    @Name({"operator+="})
    public native Microseconds addPut(@ByRef @Const Microseconds microseconds);

    public native long count();

    @ByRef
    @Name({"operator--"})
    public native Microseconds decrement();

    @ByRef
    @Name({"operator++"})
    public native Microseconds increment();

    @ByRef
    @Name({"operator%="})
    public native Microseconds modPut(@ByRef @Const long j10);

    @ByRef
    @Name({"operator%="})
    public native Microseconds modPut(@ByRef @Const Microseconds microseconds);

    @ByRef
    @Name({"operator*="})
    public native Microseconds multiplyPut(@ByRef @Const long j10);

    @ByVal
    @Name({"operator-"})
    public native Microseconds negate();

    @ByRef
    @Name({"operator="})
    public native Microseconds put(@ByRef @Const Microseconds microseconds);

    @ByRef
    @Name({"operator-="})
    public native Microseconds subtractPut(@ByRef @Const Microseconds microseconds);

    public Microseconds(long j10) {
        allocate(j10);
    }

    public Microseconds(Milliseconds milliseconds) {
        allocate(milliseconds);
    }

    public Microseconds(Seconds seconds) {
        allocate(seconds);
    }

    public Microseconds(Minutes minutes) {
        allocate(minutes);
    }

    public Microseconds(Hours hours) {
        allocate(hours);
    }
}
